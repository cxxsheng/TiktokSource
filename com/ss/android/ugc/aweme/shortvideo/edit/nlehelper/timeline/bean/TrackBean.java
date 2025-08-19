package com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TrackBean {
    public final JSONObject LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final ArrayList<SlotBean> LJI;
    public final ArrayList<FilterBean> LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Audio;
        public static final Type Effect;
        public static final Type Filter;
        public static final Type NOTHING;
        public static final Type Sticker;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("NOTHING", 0);
            NOTHING = type;
            Type type2 = new Type("Audio", 1);
            Audio = type2;
            Type type3 = new Type("Filter", 2);
            Filter = type3;
            Type type4 = new Type("Sticker", 3);
            Sticker = type4;
            Type type5 = new Type("Effect", 4);
            Effect = type5;
            Type[] typeArr = {type, type2, type3, type4, type5};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public TrackBean(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
        this.LJFF = "";
        this.LJI = new ArrayList<>();
        this.LJII = new ArrayList<>();
        Type type = Type.NOTHING;
        this.LIZJ = json.optBoolean("MainTrack");
        this.LJ = json.optBoolean("Enable", true);
        String strOptString = json.optString("AudioTrackType");
        if (strOptString != null && strOptString.length() != 0) {
            this.LJFF = strOptString;
        }
        String strOptString2 = json.optString("FilterTrackType");
        if (strOptString2 != null && strOptString2.length() != 0) {
            this.LJFF = strOptString2;
        }
        String strOptString3 = json.optString("StickerTrackType");
        if (strOptString3 != null && strOptString3.length() != 0) {
            this.LJFF = strOptString3;
        }
        String strOptString4 = json.optString("EffectTrackType");
        if (strOptString4 != null && strOptString4.length() != 0) {
            this.LJFF = strOptString4;
        }
        String strOptString5 = json.optString("RewindTrackType");
        if (strOptString5 != null && strOptString5.length() != 0) {
            this.LIZLLL = true;
        }
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("Slot");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                ArrayList<SlotBean> arrayList = this.LJI;
                Intrinsics.checkNotNull(jSONObject);
                arrayList.add(new SlotBean(jSONObject));
            }
        }
        JSONArray jSONArrayOptJSONArray2 = this.LIZ.optJSONArray("Filter");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                this.LJII.add(new FilterBean(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i2)));
            }
        }
        JSONObject jSONObjectOptJSONObject = this.LIZ.optJSONObject("Filter");
        if (jSONObjectOptJSONObject != null) {
            this.LJII.add(new FilterBean(jSONObjectOptJSONObject));
        }
    }
}
