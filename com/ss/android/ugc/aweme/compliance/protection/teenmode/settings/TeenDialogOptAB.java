package com.ss.android.ugc.aweme.compliance.protection.teenmode.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("teen_dialog_show_case_opt")
/* loaded from: classes22.dex */
public final class TeenDialogOptAB {
    public static final TeenDialogOptAB LIZ = new TeenDialogOptAB();

    @Group("实验组1，评论面板打开时不展示青模弹窗")
    public static final int LIZIZ = 1;

    @Group("实验组2，首页面板打开时不展示青模弹窗")
    public static final int LIZJ = 2;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(209));
}
