package com.bytedance.android.livesdk.vipim;

import X.C1673506aA;
import X.C1797306u8;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class VipIMManager {
    public static final Lazy<VipIMManager> LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS299S0000000_3.get$arr$(371));
    public boolean LIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public String LIZIZ = "";
    public boolean LJ = true;

    public final void LIZ(boolean z) {
        C1673506aA.LIZ().LIZLLL(ToolbarButton.MORE, new C1797306u8(z));
        this.LIZ = z;
    }
}
