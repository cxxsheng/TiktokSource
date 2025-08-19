package com.ss.android.ugc.gamora.editor.effectsticker.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("edit_page_generic_effect_default_recommend_words")
/* loaded from: classes.dex */
public final class EditGenericEffectPanelDefaultSearchWords {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EditGenericEffectPanelDefaultSearchWords$value$2) new Function0<String>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelDefaultSearchWords$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "edit_page_generic_effect_default_recommend_words", 31744, "白茶，学姐妆，港风女主，多重影分身，伪素颜，酷拽泰妆，爱心相册，摇摆灯光，暗调斜屏，咖啡边牧");
            if (stringValue == null) {
                return "白茶，学姐妆，港风女主，多重影分身，伪素颜，酷拽泰妆，爱心相册，摇摆灯光，暗调斜屏，咖啡边牧";
            }
            return stringValue;
        }
    });
}
