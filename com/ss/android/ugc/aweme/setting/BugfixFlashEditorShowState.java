package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@SettingsKey("bugfix_flash_editor_show_state")
/* loaded from: classes10.dex */
public final class BugfixFlashEditorShowState {

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final BugfixFlashEditorShowState INSTANCE = new BugfixFlashEditorShowState();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(109));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
