package com.ss.android.ugc.aweme.services.binding;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* loaded from: classes32.dex */
public interface IMaterialBindingDataConsumer {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static void onBindingAllData(IMaterialBindingDataConsumer iMaterialBindingDataConsumer, MaterialBindingResponse materialBindingResponse) {
        }

        public static void onBindingEffectApply(IMaterialBindingDataConsumer iMaterialBindingDataConsumer, String str, String str2, Integer num, List<MaterialBindingDataSource> list, Effect effect) {
        }

        public static void onBindingMusicApply(IMaterialBindingDataConsumer iMaterialBindingDataConsumer, String str, String str2, Integer num, List<MaterialBindingDataSource> list, Music music) {
        }

        public static void onBindingMvApply(IMaterialBindingDataConsumer iMaterialBindingDataConsumer, String str, String str2, Integer num, List<MaterialBindingDataSource> list, MvModel mvModel) {
        }

        public static void onBindingQuickFlashApply(IMaterialBindingDataConsumer iMaterialBindingDataConsumer, String str, String str2, Integer num, List<MaterialBindingDataSource> list, InteractStickerStruct interactStickerStruct) {
        }
    }

    boolean checkCanApply();

    boolean checkCanFetch();

    void onBindingAllData(MaterialBindingResponse materialBindingResponse);

    void onBindingEffectApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, Effect effect);

    void onBindingMusicApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, Music music);

    void onBindingMvApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, MvModel mvModel);

    void onBindingQuickFlashApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, InteractStickerStruct interactStickerStruct);
}
