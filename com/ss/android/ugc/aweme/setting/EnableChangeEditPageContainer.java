package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("enable_change_edit_page_container")
/* loaded from: classes17.dex */
public final class EnableChangeEditPageContainer {

    @Group("默认")
    public static final boolean DEFAULT = false;
    public static final EnableChangeEditPageContainer INSTANCE = new EnableChangeEditPageContainer();

    @Group(isDefault = true, value = "开启")
    public static final boolean OPEN = true;
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(830));

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
