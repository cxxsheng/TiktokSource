package com.ss.android.ugc.aweme.ability;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.util.SharedPreferenceEditorImpl;

/* loaded from: classes19.dex */
public interface ISharedPreferenceEditor {
    void LIZ(String str);

    String getString(String str);

    /* renamed from: com.ss.android.ugc.aweme.ability.ISharedPreferenceEditor$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ISharedPreferenceEditor get() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISharedPreferenceEditor.class, false);
            if (serviceFromMap != null) {
                return (ISharedPreferenceEditor) serviceFromMap;
            }
            return SharedPreferenceEditorImpl.LIZIZ();
        }
    }
}
