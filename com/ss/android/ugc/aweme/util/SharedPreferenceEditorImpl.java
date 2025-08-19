package com.ss.android.ugc.aweme.util;

import X.C0IJF;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ability.ISharedPreferenceEditor;

/* loaded from: classes21.dex */
public class SharedPreferenceEditorImpl implements ISharedPreferenceEditor {
    public static volatile SharedPreferenceEditorImpl LIZ;

    public static SharedPreferenceEditorImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SharedPreferenceEditorImpl.class) {
                if (LIZ == null) {
                    LIZ = new SharedPreferenceEditorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.ISharedPreferenceEditor
    public final void LIZ(String str) {
        C0IJF.LJIIL().LJIIJJI(AppContextManager.INSTANCE.getApplicationContext(), "log_release_build_version_v4", str);
    }

    @Override // com.ss.android.ugc.aweme.ability.ISharedPreferenceEditor
    public final String getString(String str) {
        return C0IJF.LJIIL().LJI(AppContextManager.INSTANCE.getApplicationContext(), "log_release_build_version_v4", str);
    }
}
