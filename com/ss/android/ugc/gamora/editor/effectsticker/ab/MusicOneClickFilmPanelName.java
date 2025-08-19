package com.ss.android.ugc.gamora.editor.effectsticker.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("music_one_click_film_panel_name")
/* loaded from: classes.dex */
public final class MusicOneClickFilmPanelName {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MusicOneClickFilmPanelName$value$2) new Function0<String>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.ab.MusicOneClickFilmPanelName$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "music_one_click_film_panel_name", 31744, "music_click_filming");
        }
    });
}
