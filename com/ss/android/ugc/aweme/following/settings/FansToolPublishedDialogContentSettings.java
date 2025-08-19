package com.ss.android.ugc.aweme.following.settings;

import X.C409390Fug;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("fans_tool_notice_view_content")
/* loaded from: classes2.dex */
public final class FansToolPublishedDialogContentSettings {

    @Group(isDefault = true)
    public static final C409390Fug LIZ = new C409390Fug("发布成功，去粉丝通领取流量", "流量待使用");
    public static final Lazy LIZIZ;
    public static final String LIZJ;
    public static long LIZLLL;
    public static final String LJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(243));
        LIZIZ = lazy;
        LIZJ = ((C409390Fug) lazy.getValue()).LIZIZ();
        LJ = ((C409390Fug) lazy.getValue()).LIZ();
    }
}
