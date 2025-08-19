package com.ss.android.ugc.aweme.tools.infini.debugtool;

import X.C694510R5y;
import X.InterfaceC383470Ety;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes10.dex */
public interface InfiniSaveDraftApi extends InterfaceC383470Ety {
    C694510R5y CW();

    void H70(DraftSaveFrom draftSaveFrom, Function1<? super AwemeDraft, Unit> function1, Function2<? super AwemeDraft, ? super String, Unit> function2, String str);

    void ML0(String str, Function0<Unit> function0, Function0<Unit> function02, Map<String, String> map);

    void OH(DraftSaveFrom draftSaveFrom, Function1<? super AwemeDraft, Unit> function1, Function2<? super AwemeDraft, ? super String, Unit> function2, String str);

    boolean OX0();

    void Ub(boolean z);

    void tL(boolean z);

    void xi0(SaveDraftThrottleModule saveDraftThrottleModule, String str, Function0<Unit> function0, Function0<Unit> function02, Map<String, String> map);

    void yA0(Function0<Unit> function0);

    void zP();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SaveDraftThrottleModule {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SaveDraftThrottleModule[] $VALUES;
        public static final SaveDraftThrottleModule CROP;
        public static final SaveDraftThrottleModule EFFECT;
        public static final SaveDraftThrottleModule FILTER;
        public static final SaveDraftThrottleModule FLASH_MOB;
        public static final SaveDraftThrottleModule GENERIC_TEMPLATE;
        public static final SaveDraftThrottleModule IMAGE_TEMPLATE;
        public static final SaveDraftThrottleModule MUSIC;
        public static final SaveDraftThrottleModule NATIVE_TEXT;
        public static final SaveDraftThrottleModule NLE_DIFF;
        public static final SaveDraftThrottleModule SMART_BEAUTY;
        public static final SaveDraftThrottleModule STICKER;
        public static final SaveDraftThrottleModule SUBTITLE;
        public static final SaveDraftThrottleModule TAG;
        public static final SaveDraftThrottleModule TEMPLATE;
        public static final SaveDraftThrottleModule TEXT;
        public static final SaveDraftThrottleModule TEXT_TEMPLATE;
        public static final SaveDraftThrottleModule TRIM;
        public final String module;

        public static EnumEntries<SaveDraftThrottleModule> getEntries() {
            return $ENTRIES;
        }

        public final String getModule() {
            return this.module;
        }

        public static SaveDraftThrottleModule[] values() {
            return (SaveDraftThrottleModule[]) $VALUES.clone();
        }

        static {
            SaveDraftThrottleModule saveDraftThrottleModule = new SaveDraftThrottleModule("NLE_DIFF", 0, "nle_diff");
            NLE_DIFF = saveDraftThrottleModule;
            SaveDraftThrottleModule saveDraftThrottleModule2 = new SaveDraftThrottleModule("MUSIC", 1, "music");
            MUSIC = saveDraftThrottleModule2;
            SaveDraftThrottleModule saveDraftThrottleModule3 = new SaveDraftThrottleModule("TEXT", 2, "text");
            TEXT = saveDraftThrottleModule3;
            SaveDraftThrottleModule saveDraftThrottleModule4 = new SaveDraftThrottleModule("TEXT_TEMPLATE", 3, "text_template");
            TEXT_TEMPLATE = saveDraftThrottleModule4;
            SaveDraftThrottleModule saveDraftThrottleModule5 = new SaveDraftThrottleModule("STICKER", 4, "sticker");
            STICKER = saveDraftThrottleModule5;
            SaveDraftThrottleModule saveDraftThrottleModule6 = new SaveDraftThrottleModule("EFFECT", 5, "effect");
            EFFECT = saveDraftThrottleModule6;
            SaveDraftThrottleModule saveDraftThrottleModule7 = new SaveDraftThrottleModule("TEMPLATE", 6, "template");
            TEMPLATE = saveDraftThrottleModule7;
            SaveDraftThrottleModule saveDraftThrottleModule8 = new SaveDraftThrottleModule("FILTER", 7, "filter");
            FILTER = saveDraftThrottleModule8;
            SaveDraftThrottleModule saveDraftThrottleModule9 = new SaveDraftThrottleModule("SUBTITLE", 8, "subtitle");
            SUBTITLE = saveDraftThrottleModule9;
            SaveDraftThrottleModule saveDraftThrottleModule10 = new SaveDraftThrottleModule("SMART_BEAUTY", 9, "smart_beauty");
            SMART_BEAUTY = saveDraftThrottleModule10;
            SaveDraftThrottleModule saveDraftThrottleModule11 = new SaveDraftThrottleModule("FLASH_MOB", 10, "flash_mob");
            FLASH_MOB = saveDraftThrottleModule11;
            SaveDraftThrottleModule saveDraftThrottleModule12 = new SaveDraftThrottleModule("TAG", 11, "tag");
            TAG = saveDraftThrottleModule12;
            SaveDraftThrottleModule saveDraftThrottleModule13 = new SaveDraftThrottleModule("CROP", 12, "crop");
            CROP = saveDraftThrottleModule13;
            SaveDraftThrottleModule saveDraftThrottleModule14 = new SaveDraftThrottleModule("TRIM", 13, "trim");
            TRIM = saveDraftThrottleModule14;
            SaveDraftThrottleModule saveDraftThrottleModule15 = new SaveDraftThrottleModule("GENERIC_TEMPLATE", 14, "generic_template");
            GENERIC_TEMPLATE = saveDraftThrottleModule15;
            SaveDraftThrottleModule saveDraftThrottleModule16 = new SaveDraftThrottleModule("IMAGE_TEMPLATE", 15, "image_template");
            IMAGE_TEMPLATE = saveDraftThrottleModule16;
            SaveDraftThrottleModule saveDraftThrottleModule17 = new SaveDraftThrottleModule("NATIVE_TEXT", 16, "native_text");
            NATIVE_TEXT = saveDraftThrottleModule17;
            SaveDraftThrottleModule[] saveDraftThrottleModuleArr = {saveDraftThrottleModule, saveDraftThrottleModule2, saveDraftThrottleModule3, saveDraftThrottleModule4, saveDraftThrottleModule5, saveDraftThrottleModule6, saveDraftThrottleModule7, saveDraftThrottleModule8, saveDraftThrottleModule9, saveDraftThrottleModule10, saveDraftThrottleModule11, saveDraftThrottleModule12, saveDraftThrottleModule13, saveDraftThrottleModule14, saveDraftThrottleModule15, saveDraftThrottleModule16, saveDraftThrottleModule17};
            $VALUES = saveDraftThrottleModuleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(saveDraftThrottleModuleArr);
        }

        public static SaveDraftThrottleModule valueOf(String str) {
            return (SaveDraftThrottleModule) Enum.valueOf(SaveDraftThrottleModule.class, str);
        }

        public SaveDraftThrottleModule(String str, int i, String str2) {
            this.module = str2;
        }
    }
}
