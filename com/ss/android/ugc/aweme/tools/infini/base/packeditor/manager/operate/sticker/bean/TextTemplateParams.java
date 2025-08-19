package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean;

import androidx.collection.RenamedArrayMap;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateParams extends BaseStickerParams {
    public final String a;
    public Map<Integer, String> b;
    public final RenamedArrayMap c;
    public Map<Integer, String> d;
    public final RenamedArrayMap e;
    public String f;
    public String g;
    public List<String> h;
    public List<String> i;
    public List<? extends NLEStyText> j;
    public Boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13185m;
    public final RenamedArrayMap n;
    public final RenamedArrayMap o;
    public final RenamedArrayMap p;
    public List<Pair<Integer, Integer>> q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f13186t;
    public String u;
    public String v;
    public Integer w;
    public Map<TextTemplateBizDataKey, String> z;

    public TextTemplateParams() {
        this(null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TextTemplateBizDataKey {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TextTemplateBizDataKey[] $VALUES;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_NLE_TRACK_AUDIO_FILE_PATH;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_SPEAKER_ID;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_TRACK_UUID;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_VOICE_EFFECT_ID;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_SLOT_ID;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TAB_ID;
        public static final TextTemplateBizDataKey TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TTS_BIND_ID;

        public static EnumEntries<TextTemplateBizDataKey> getEntries() {
            return $ENTRIES;
        }

        public static TextTemplateBizDataKey[] values() {
            return (TextTemplateBizDataKey[]) $VALUES.clone();
        }

        static {
            TextTemplateBizDataKey textTemplateBizDataKey = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO", 0);
            TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO = textTemplateBizDataKey;
            TextTemplateBizDataKey textTemplateBizDataKey2 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_TRACK_UUID", 1);
            TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_TRACK_UUID = textTemplateBizDataKey2;
            TextTemplateBizDataKey textTemplateBizDataKey3 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION", 2);
            TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION = textTemplateBizDataKey3;
            TextTemplateBizDataKey textTemplateBizDataKey4 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_SPEAKER_ID", 3);
            TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_SPEAKER_ID = textTemplateBizDataKey4;
            TextTemplateBizDataKey textTemplateBizDataKey5 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_VOICE_EFFECT_ID", 4);
            TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_VOICE_EFFECT_ID = textTemplateBizDataKey5;
            TextTemplateBizDataKey textTemplateBizDataKey6 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TAB_ID", 5);
            TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TAB_ID = textTemplateBizDataKey6;
            TextTemplateBizDataKey textTemplateBizDataKey7 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_NLE_TRACK_AUDIO_FILE_PATH", 6);
            TEXT_TEMPLATE_BIZ_KEY_NLE_TRACK_AUDIO_FILE_PATH = textTemplateBizDataKey7;
            TextTemplateBizDataKey textTemplateBizDataKey8 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TTS_BIND_ID", 7);
            TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TTS_BIND_ID = textTemplateBizDataKey8;
            TextTemplateBizDataKey textTemplateBizDataKey9 = new TextTemplateBizDataKey("TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_SLOT_ID", 8);
            TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_SLOT_ID = textTemplateBizDataKey9;
            TextTemplateBizDataKey[] textTemplateBizDataKeyArr = {textTemplateBizDataKey, textTemplateBizDataKey2, textTemplateBizDataKey3, textTemplateBizDataKey4, textTemplateBizDataKey5, textTemplateBizDataKey6, textTemplateBizDataKey7, textTemplateBizDataKey8, textTemplateBizDataKey9};
            $VALUES = textTemplateBizDataKeyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(textTemplateBizDataKeyArr);
        }

        public static TextTemplateBizDataKey valueOf(String str) {
            return (TextTemplateBizDataKey) Enum.valueOf(TextTemplateBizDataKey.class, str);
        }

        public TextTemplateBizDataKey(String str, int i) {
        }
    }

    public final void LIZ(Map<Integer, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.b = map;
    }

    public TextTemplateParams(String str) {
        super(BaseStickerParams.Type.TEXT_TEMPLATE);
        this.a = str;
        this.b = new RenamedArrayMap();
        this.c = new RenamedArrayMap();
        this.d = new RenamedArrayMap();
        this.e = new RenamedArrayMap();
        this.h = CollectionsKt__CollectionsKt.emptyList();
        this.i = CollectionsKt__CollectionsKt.emptyList();
        this.j = CollectionsKt__CollectionsKt.emptyList();
        this.n = new RenamedArrayMap();
        this.o = new RenamedArrayMap();
        this.p = new RenamedArrayMap();
        this.z = MapsKt__MapsKt.emptyMap();
    }
}
