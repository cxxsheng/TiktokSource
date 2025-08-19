package com.bytedance.common.utility.persistent;

import android.content.SharedPreferences;

/* loaded from: classes48.dex */
public class SharedPrefsEditorCompat {
    public static final EditorImpl IMPL = new GingerbreadEditorImpl();

    public interface EditorImpl {
        void apply(SharedPreferences.Editor editor);
    }

    public static class BaseEditorImpl implements EditorImpl {
        @Override // com.bytedance.common.utility.persistent.SharedPrefsEditorCompat.EditorImpl
        public void apply(SharedPreferences.Editor editor) {
            editor.commit();
        }
    }

    public static class GingerbreadEditorImpl implements EditorImpl {
        @Override // com.bytedance.common.utility.persistent.SharedPrefsEditorCompat.EditorImpl
        public void apply(SharedPreferences.Editor editor) {
            editor.apply();
        }
    }

    public static void apply(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        IMPL.apply(editor);
    }
}
