package com.ss.android.ugc.aweme.im.incentive_chat.impl.settings;

import X.C2384051IEe;
import X.C2396861IlV;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.AbImIncentiveUseContentInfoSetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_group_chat_incentive_msg_card_config")
/* loaded from: classes50.dex */
public final class IMIncentiveCardSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C2396861IlV LIZ;
    public static final Lazy LIZIZ;

    public static C2396861IlV LJIILLIIL() {
        return (C2396861IlV) LIZIZ.getValue();
    }

    static {
        C2384051IEe c2384051IEe = new C2384051IEe("邀请聊天开红包", "聊 7 天最高得 10 元", "接受");
        C2384051IEe c2384051IEe2 = new C2384051IEe("邀请聊天开红包", "聊 7 天最高得 10 元", "待接受");
        C2384051IEe c2384051IEe3 = new C2384051IEe("邀请聊天开红包", "聊 7 天最高得 10 元", "已接受");
        C2384051IEe c2384051IEe4 = new C2384051IEe("邀请聊天开红包", "聊 7 天最高得 10 元", "%s 人已接受");
        C2384051IEe c2384051IEe5 = new C2384051IEe("邀请聊天开红包", "聊 7 天最高得 10 元", "已满员");
        C2384051IEe c2384051IEe6 = new C2384051IEe("邀请已失效", "邀请已超时过期", "已失效");
        C2384051IEe c2384051IEe7 = new C2384051IEe("邀请已失效", "暂无法加入该群聊天开红包", "已失效");
        C2384051IEe c2384051IEe8 = new C2384051IEe("接受已失效", "暂无法加入该群聊天开红包", "已失效");
        LIZ = new C2396861IlV(c2384051IEe, c2384051IEe2, c2384051IEe3, c2384051IEe4, c2384051IEe5, c2384051IEe6, new C2384051IEe("邀请已失效", "你暂无聊天开红包名额", "已失效"), new C2384051IEe("邀请已失效", "活动已失效", "已失效"), new C2384051IEe("%s 接受了邀请", "聊 7 天最高得 10 元", "我也接受"), new C2384051IEe("%s 接受了邀请", "聊 7 天最高得 10 元", "%s 人已接受"), new C2384051IEe("我接受了邀请", "聊 7 天最高得 10 元", "已接受"), new C2384051IEe("%s 接受了邀请", "聊 7 天最高得 10 元", "查看规则"), new C2384051IEe("接受已失效", "超过 24 小时未开启", "已失效"), new C2384051IEe("%s 接受了邀请", "你暂无聊天开红包名额", "已失效"), new C2384051IEe("接受已失效", "活动已失效", "已失效"), new C2384051IEe("接受已失效", "连续 7 天未获得聊天奖励", "已失效"), new C2384051IEe("邀请已失效", "连续 7 天未获得聊天奖励", "已失效"), c2384051IEe7, c2384051IEe8);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(365));
    }

    public static C2384051IEe LIZ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLIZ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLIZ2 = LJIILLIIL().LIZ();
            C2384051IEe c2384051IEeLIZ3 = LIZ.LIZ();
            Intrinsics.checkNotNull(c2384051IEeLIZ3);
            if (c2396861IlV != null) {
                c2384051IEeLIZ = c2396861IlV.LIZ();
            } else {
                c2384051IEeLIZ = null;
            }
            return LJIJJ(c2384051IEeLIZ2, c2384051IEeLIZ3, c2384051IEeLIZ);
        }
        C2384051IEe c2384051IEeLIZ4 = LJIILLIIL().LIZ();
        if (c2384051IEeLIZ4 != null) {
            return c2384051IEeLIZ4;
        }
        C2384051IEe c2384051IEeLIZ5 = LIZ.LIZ();
        Intrinsics.checkNotNull(c2384051IEeLIZ5);
        return c2384051IEeLIZ5;
    }

    public static C2384051IEe LIZIZ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLIZIZ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLIZIZ2 = LJIILLIIL().LIZIZ();
            C2384051IEe c2384051IEeLIZIZ3 = LIZ.LIZIZ();
            Intrinsics.checkNotNull(c2384051IEeLIZIZ3);
            if (c2396861IlV != null) {
                c2384051IEeLIZIZ = c2396861IlV.LIZIZ();
            } else {
                c2384051IEeLIZIZ = null;
            }
            return LJIJJ(c2384051IEeLIZIZ2, c2384051IEeLIZIZ3, c2384051IEeLIZIZ);
        }
        C2384051IEe c2384051IEeLIZIZ4 = LJIILLIIL().LIZIZ();
        if (c2384051IEeLIZIZ4 != null) {
            return c2384051IEeLIZIZ4;
        }
        C2384051IEe c2384051IEeLIZIZ5 = LIZ.LIZIZ();
        Intrinsics.checkNotNull(c2384051IEeLIZIZ5);
        return c2384051IEeLIZIZ5;
    }

    public static C2384051IEe LIZJ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLIZLLL;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLIZLLL2 = LJIILLIIL().LIZLLL();
            C2384051IEe c2384051IEeLIZLLL3 = LIZ.LIZLLL();
            Intrinsics.checkNotNull(c2384051IEeLIZLLL3);
            if (c2396861IlV != null) {
                c2384051IEeLIZLLL = c2396861IlV.LIZLLL();
            } else {
                c2384051IEeLIZLLL = null;
            }
            return LJIJJ(c2384051IEeLIZLLL2, c2384051IEeLIZLLL3, c2384051IEeLIZLLL);
        }
        C2384051IEe c2384051IEeLIZLLL4 = LJIILLIIL().LIZLLL();
        if (c2384051IEeLIZLLL4 != null) {
            return c2384051IEeLIZLLL4;
        }
        C2384051IEe c2384051IEeLIZLLL5 = LIZ.LIZLLL();
        Intrinsics.checkNotNull(c2384051IEeLIZLLL5);
        return c2384051IEeLIZLLL5;
    }

    public static C2384051IEe LIZLLL(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJ2 = LJIILLIIL().LJ();
            C2384051IEe c2384051IEeLJ3 = LIZ.LJ();
            Intrinsics.checkNotNull(c2384051IEeLJ3);
            if (c2396861IlV != null) {
                c2384051IEeLJ = c2396861IlV.LJ();
            } else {
                c2384051IEeLJ = null;
            }
            return LJIJJ(c2384051IEeLJ2, c2384051IEeLJ3, c2384051IEeLJ);
        }
        C2384051IEe c2384051IEeLJ4 = LJIILLIIL().LJ();
        if (c2384051IEeLJ4 != null) {
            return c2384051IEeLJ4;
        }
        C2384051IEe c2384051IEeLJ5 = LIZ.LJ();
        Intrinsics.checkNotNull(c2384051IEeLJ5);
        return c2384051IEeLJ5;
    }

    public static C2384051IEe LJ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJFF;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJFF2 = LJIILLIIL().LJFF();
            C2384051IEe c2384051IEeLJFF3 = LIZ.LJFF();
            Intrinsics.checkNotNull(c2384051IEeLJFF3);
            if (c2396861IlV != null) {
                c2384051IEeLJFF = c2396861IlV.LJFF();
            } else {
                c2384051IEeLJFF = null;
            }
            return LJIJJ(c2384051IEeLJFF2, c2384051IEeLJFF3, c2384051IEeLJFF);
        }
        C2384051IEe c2384051IEeLJFF4 = LJIILLIIL().LJFF();
        if (c2384051IEeLJFF4 != null) {
            return c2384051IEeLJFF4;
        }
        C2384051IEe c2384051IEeLJFF5 = LIZ.LJFF();
        Intrinsics.checkNotNull(c2384051IEeLJFF5);
        return c2384051IEeLJFF5;
    }

    public static C2384051IEe LJFF(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJI;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJI2 = LJIILLIIL().LJI();
            C2384051IEe c2384051IEeLJI3 = LIZ.LJI();
            Intrinsics.checkNotNull(c2384051IEeLJI3);
            if (c2396861IlV != null) {
                c2384051IEeLJI = c2396861IlV.LJI();
            } else {
                c2384051IEeLJI = null;
            }
            return LJIJJ(c2384051IEeLJI2, c2384051IEeLJI3, c2384051IEeLJI);
        }
        C2384051IEe c2384051IEeLJI4 = LJIILLIIL().LJI();
        if (c2384051IEeLJI4 != null) {
            return c2384051IEeLJI4;
        }
        C2384051IEe c2384051IEeLJI5 = LIZ.LJI();
        Intrinsics.checkNotNull(c2384051IEeLJI5);
        return c2384051IEeLJI5;
    }

    public static C2384051IEe LJI(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJII;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJII2 = LJIILLIIL().LJII();
            C2384051IEe c2384051IEeLJII3 = LIZ.LJII();
            Intrinsics.checkNotNull(c2384051IEeLJII3);
            if (c2396861IlV != null) {
                c2384051IEeLJII = c2396861IlV.LJII();
            } else {
                c2384051IEeLJII = null;
            }
            return LJIJJ(c2384051IEeLJII2, c2384051IEeLJII3, c2384051IEeLJII);
        }
        C2384051IEe c2384051IEeLJII4 = LJIILLIIL().LJII();
        if (c2384051IEeLJII4 != null) {
            return c2384051IEeLJII4;
        }
        C2384051IEe c2384051IEeLJII5 = LIZ.LJII();
        Intrinsics.checkNotNull(c2384051IEeLJII5);
        return c2384051IEeLJII5;
    }

    public static C2384051IEe LJII(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIIIIZZ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIIIIZZ2 = LJIILLIIL().LJIIIIZZ();
            C2384051IEe c2384051IEeLJIIIIZZ3 = LIZ.LJIIIIZZ();
            Intrinsics.checkNotNull(c2384051IEeLJIIIIZZ3);
            if (c2396861IlV != null) {
                c2384051IEeLJIIIIZZ = c2396861IlV.LJIIIIZZ();
            } else {
                c2384051IEeLJIIIIZZ = null;
            }
            return LJIJJ(c2384051IEeLJIIIIZZ2, c2384051IEeLJIIIIZZ3, c2384051IEeLJIIIIZZ);
        }
        C2384051IEe c2384051IEeLJIIIIZZ4 = LJIILLIIL().LJIIIIZZ();
        if (c2384051IEeLJIIIIZZ4 != null) {
            return c2384051IEeLJIIIIZZ4;
        }
        C2384051IEe c2384051IEeLJIIIIZZ5 = LIZ.LJIIIIZZ();
        Intrinsics.checkNotNull(c2384051IEeLJIIIIZZ5);
        return c2384051IEeLJIIIIZZ5;
    }

    public static C2384051IEe LJIIIIZZ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIIIZ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIIIZ2 = LJIILLIIL().LJIIIZ();
            C2384051IEe c2384051IEeLJIIIZ3 = LIZ.LJIIIZ();
            Intrinsics.checkNotNull(c2384051IEeLJIIIZ3);
            if (c2396861IlV != null) {
                c2384051IEeLJIIIZ = c2396861IlV.LJIIIZ();
            } else {
                c2384051IEeLJIIIZ = null;
            }
            return LJIJJ(c2384051IEeLJIIIZ2, c2384051IEeLJIIIZ3, c2384051IEeLJIIIZ);
        }
        C2384051IEe c2384051IEeLJIIIZ4 = LJIILLIIL().LJIIIZ();
        if (c2384051IEeLJIIIZ4 != null) {
            return c2384051IEeLJIIIZ4;
        }
        C2384051IEe c2384051IEeLJIIIZ5 = LIZ.LJIIIZ();
        Intrinsics.checkNotNull(c2384051IEeLJIIIZ5);
        return c2384051IEeLJIIIZ5;
    }

    public static C2384051IEe LJIIIZ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIIJ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIIJ2 = LJIILLIIL().LJIIJ();
            C2384051IEe c2384051IEeLJIIJ3 = LIZ.LJIIJ();
            Intrinsics.checkNotNull(c2384051IEeLJIIJ3);
            if (c2396861IlV != null) {
                c2384051IEeLJIIJ = c2396861IlV.LJIIJ();
            } else {
                c2384051IEeLJIIJ = null;
            }
            return LJIJJ(c2384051IEeLJIIJ2, c2384051IEeLJIIJ3, c2384051IEeLJIIJ);
        }
        C2384051IEe c2384051IEeLJIIJ4 = LJIILLIIL().LJIIJ();
        if (c2384051IEeLJIIJ4 != null) {
            return c2384051IEeLJIIJ4;
        }
        C2384051IEe c2384051IEeLJIIJ5 = LIZ.LJIIJ();
        Intrinsics.checkNotNull(c2384051IEeLJIIJ5);
        return c2384051IEeLJIIJ5;
    }

    public static C2384051IEe LJIIJ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLIZJ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLIZJ2 = LJIILLIIL().LIZJ();
            C2384051IEe c2384051IEeLIZJ3 = LIZ.LIZJ();
            Intrinsics.checkNotNull(c2384051IEeLIZJ3);
            if (c2396861IlV != null) {
                c2384051IEeLIZJ = c2396861IlV.LIZJ();
            } else {
                c2384051IEeLIZJ = null;
            }
            return LJIJJ(c2384051IEeLIZJ2, c2384051IEeLIZJ3, c2384051IEeLIZJ);
        }
        C2384051IEe c2384051IEeLIZJ4 = LJIILLIIL().LIZJ();
        if (c2384051IEeLIZJ4 != null) {
            return c2384051IEeLIZJ4;
        }
        C2384051IEe c2384051IEeLIZJ5 = LIZ.LIZJ();
        Intrinsics.checkNotNull(c2384051IEeLIZJ5);
        return c2384051IEeLIZJ5;
    }

    public static C2384051IEe LJIIJJI(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIIJJI;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIIJJI2 = LJIILLIIL().LJIIJJI();
            C2384051IEe c2384051IEeLJIIJJI3 = LIZ.LJIIJJI();
            Intrinsics.checkNotNull(c2384051IEeLJIIJJI3);
            if (c2396861IlV != null) {
                c2384051IEeLJIIJJI = c2396861IlV.LJIIJJI();
            } else {
                c2384051IEeLJIIJJI = null;
            }
            return LJIJJ(c2384051IEeLJIIJJI2, c2384051IEeLJIIJJI3, c2384051IEeLJIIJJI);
        }
        C2384051IEe c2384051IEeLJIIJJI4 = LJIILLIIL().LJIIJJI();
        if (c2384051IEeLJIIJJI4 != null) {
            return c2384051IEeLJIIJJI4;
        }
        C2384051IEe c2384051IEeLJIIJJI5 = LIZ.LJIIJJI();
        Intrinsics.checkNotNull(c2384051IEeLJIIJJI5);
        return c2384051IEeLJIIJJI5;
    }

    public static C2384051IEe LJIIL(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIIL;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIIL2 = LJIILLIIL().LJIIL();
            C2384051IEe c2384051IEeLJIIL3 = LIZ.LJIIL();
            Intrinsics.checkNotNull(c2384051IEeLJIIL3);
            if (c2396861IlV != null) {
                c2384051IEeLJIIL = c2396861IlV.LJIIL();
            } else {
                c2384051IEeLJIIL = null;
            }
            return LJIJJ(c2384051IEeLJIIL2, c2384051IEeLJIIL3, c2384051IEeLJIIL);
        }
        C2384051IEe c2384051IEeLJIIL4 = LJIILLIIL().LJIIL();
        if (c2384051IEeLJIIL4 != null) {
            return c2384051IEeLJIIL4;
        }
        C2384051IEe c2384051IEeLJIIL5 = LIZ.LJIIL();
        Intrinsics.checkNotNull(c2384051IEeLJIIL5);
        return c2384051IEeLJIIL5;
    }

    public static C2384051IEe LJIILIIL(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIILIIL;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIILIIL2 = LJIILLIIL().LJIILIIL();
            C2384051IEe c2384051IEeLJIILIIL3 = LIZ.LJIILIIL();
            Intrinsics.checkNotNull(c2384051IEeLJIILIIL3);
            if (c2396861IlV != null) {
                c2384051IEeLJIILIIL = c2396861IlV.LJIILIIL();
            } else {
                c2384051IEeLJIILIIL = null;
            }
            return LJIJJ(c2384051IEeLJIILIIL2, c2384051IEeLJIILIIL3, c2384051IEeLJIILIIL);
        }
        C2384051IEe c2384051IEeLJIILIIL4 = LJIILLIIL().LJIILIIL();
        if (c2384051IEeLJIILIIL4 != null) {
            return c2384051IEeLJIILIIL4;
        }
        C2384051IEe c2384051IEeLJIILIIL5 = LIZ.LJIILIIL();
        Intrinsics.checkNotNull(c2384051IEeLJIILIIL5);
        return c2384051IEeLJIILIIL5;
    }

    public static C2384051IEe LJIILJJIL(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIILL;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIILL2 = LJIILLIIL().LJIILL();
            C2384051IEe c2384051IEeLJIILL3 = LIZ.LJIILL();
            Intrinsics.checkNotNull(c2384051IEeLJIILL3);
            if (c2396861IlV != null) {
                c2384051IEeLJIILL = c2396861IlV.LJIILL();
            } else {
                c2384051IEeLJIILL = null;
            }
            return LJIJJ(c2384051IEeLJIILL2, c2384051IEeLJIILL3, c2384051IEeLJIILL);
        }
        C2384051IEe c2384051IEeLJIILL4 = LJIILLIIL().LJIILL();
        if (c2384051IEeLJIILL4 != null) {
            return c2384051IEeLJIILL4;
        }
        C2384051IEe c2384051IEeLJIILL5 = LIZ.LJIILL();
        Intrinsics.checkNotNull(c2384051IEeLJIILL5);
        return c2384051IEeLJIILL5;
    }

    public static C2384051IEe LJIILL(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIILJJIL;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIILJJIL2 = LJIILLIIL().LJIILJJIL();
            C2384051IEe c2384051IEeLJIILJJIL3 = LIZ.LJIILJJIL();
            Intrinsics.checkNotNull(c2384051IEeLJIILJJIL3);
            if (c2396861IlV != null) {
                c2384051IEeLJIILJJIL = c2396861IlV.LJIILJJIL();
            } else {
                c2384051IEeLJIILJJIL = null;
            }
            return LJIJJ(c2384051IEeLJIILJJIL2, c2384051IEeLJIILJJIL3, c2384051IEeLJIILJJIL);
        }
        C2384051IEe c2384051IEeLJIILJJIL4 = LJIILLIIL().LJIILJJIL();
        if (c2384051IEeLJIILJJIL4 != null) {
            return c2384051IEeLJIILJJIL4;
        }
        C2384051IEe c2384051IEeLJIILJJIL5 = LIZ.LJIILJJIL();
        Intrinsics.checkNotNull(c2384051IEeLJIILJJIL5);
        return c2384051IEeLJIILJJIL5;
    }

    public static C2384051IEe LJIIZILJ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIILLIIL;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIILLIIL2 = LJIILLIIL().LJIILLIIL();
            C2384051IEe c2384051IEeLJIILLIIL3 = LIZ.LJIILLIIL();
            Intrinsics.checkNotNull(c2384051IEeLJIILLIIL3);
            if (c2396861IlV != null) {
                c2384051IEeLJIILLIIL = c2396861IlV.LJIILLIIL();
            } else {
                c2384051IEeLJIILLIIL = null;
            }
            return LJIJJ(c2384051IEeLJIILLIIL2, c2384051IEeLJIILLIIL3, c2384051IEeLJIILLIIL);
        }
        C2384051IEe c2384051IEeLJIILLIIL4 = LJIILLIIL().LJIILLIIL();
        if (c2384051IEeLJIILLIIL4 != null) {
            return c2384051IEeLJIILLIIL4;
        }
        C2384051IEe c2384051IEeLJIILLIIL5 = LIZ.LJIILLIIL();
        Intrinsics.checkNotNull(c2384051IEeLJIILLIIL5);
        return c2384051IEeLJIILLIIL5;
    }

    public static C2384051IEe LJIJ(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIIZILJ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIIZILJ2 = LJIILLIIL().LJIIZILJ();
            C2384051IEe c2384051IEeLJIIZILJ3 = LIZ.LJIIZILJ();
            Intrinsics.checkNotNull(c2384051IEeLJIIZILJ3);
            if (c2396861IlV != null) {
                c2384051IEeLJIIZILJ = c2396861IlV.LJIIZILJ();
            } else {
                c2384051IEeLJIIZILJ = null;
            }
            return LJIJJ(c2384051IEeLJIIZILJ2, c2384051IEeLJIIZILJ3, c2384051IEeLJIIZILJ);
        }
        C2384051IEe c2384051IEeLJIIZILJ4 = LJIILLIIL().LJIIZILJ();
        if (c2384051IEeLJIIZILJ4 != null) {
            return c2384051IEeLJIIZILJ4;
        }
        C2384051IEe c2384051IEeLJIIZILJ5 = LIZ.LJIIZILJ();
        Intrinsics.checkNotNull(c2384051IEeLJIIZILJ5);
        return c2384051IEeLJIIZILJ5;
    }

    public static C2384051IEe LJIJI(C2396861IlV c2396861IlV) {
        C2384051IEe c2384051IEeLJIJ;
        if (AbImIncentiveUseContentInfoSetting.LIZ()) {
            C2384051IEe c2384051IEeLJIJ2 = LJIILLIIL().LJIJ();
            C2384051IEe c2384051IEeLJIJ3 = LIZ.LJIJ();
            Intrinsics.checkNotNull(c2384051IEeLJIJ3);
            if (c2396861IlV != null) {
                c2384051IEeLJIJ = c2396861IlV.LJIJ();
            } else {
                c2384051IEeLJIJ = null;
            }
            return LJIJJ(c2384051IEeLJIJ2, c2384051IEeLJIJ3, c2384051IEeLJIJ);
        }
        C2384051IEe c2384051IEeLJIJ4 = LJIILLIIL().LJIJ();
        if (c2384051IEeLJIJ4 != null) {
            return c2384051IEeLJIJ4;
        }
        C2384051IEe c2384051IEeLJIJ5 = LIZ.LJIJ();
        Intrinsics.checkNotNull(c2384051IEeLJIJ5);
        return c2384051IEeLJIJ5;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[PHI: r2
      0x0018: PHI (r2v7 java.lang.String) = (r2v1 java.lang.String), (r2v8 java.lang.String) binds: [B:10:0x0016, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001e A[PHI: r2
      0x001e: PHI (r2v6 java.lang.String) = (r2v1 java.lang.String), (r2v7 java.lang.String) binds: [B:10:0x0016, B:12:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[PHI: r1 r2
      0x002c: PHI (r1v0 java.lang.String) = (r1v4 java.lang.String), (r1v6 java.lang.String) binds: [B:17:0x002a, B:12:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r2v3 java.lang.String) = (r2v6 java.lang.String), (r2v7 java.lang.String) binds: [B:17:0x002a, B:12:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032 A[PHI: r1 r2
      0x0032: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:19:0x0030, B:17:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:19:0x0030, B:17:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2384051IEe LJIJJ(X.C2384051IEe r4, X.C2384051IEe r5, X.C2384051IEe r6) {
        /*
            X.1IEe r3 = new X.1IEe
            if (r6 == 0) goto La
            java.lang.String r2 = r6.LIZJ()
            if (r2 != 0) goto L18
        La:
            if (r4 == 0) goto L12
            java.lang.String r2 = r4.LIZJ()
            if (r2 != 0) goto L16
        L12:
            java.lang.String r2 = r5.LIZJ()
        L16:
            if (r6 == 0) goto L1e
        L18:
            java.lang.String r1 = r6.LIZIZ()
            if (r1 != 0) goto L2c
        L1e:
            if (r4 == 0) goto L26
            java.lang.String r1 = r4.LIZIZ()
            if (r1 != 0) goto L2a
        L26:
            java.lang.String r1 = r5.LIZIZ()
        L2a:
            if (r6 == 0) goto L32
        L2c:
            java.lang.String r0 = r6.LIZ()
            if (r0 != 0) goto L3e
        L32:
            if (r4 == 0) goto L3a
            java.lang.String r0 = r4.LIZ()
            if (r0 != 0) goto L3e
        L3a:
            java.lang.String r0 = r5.LIZ()
        L3e:
            r3.<init>(r2, r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveCardSettings.LJIJJ(X.1IEe, X.1IEe, X.1IEe):X.1IEe");
    }
}
