package com.ss.android.ugc.campaign.coin.task.digg;

import X.C1102600egp;
import X.InterfaceC1102650egu;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinFriendDiggTaskServiceImpl implements ICoinFriendDiggTaskService {
    public static volatile CoinFriendDiggTaskServiceImpl LIZJ;
    public InterfaceC1102650egu LIZ;
    public Drawable LIZIZ;

    public static CoinFriendDiggTaskServiceImpl LJII() {
        if (LIZJ == null) {
            synchronized (CoinFriendDiggTaskServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CoinFriendDiggTaskServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static ICoinFriendDiggTaskService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICoinFriendDiggTaskService.class, false);
        if (serviceFromMap != null) {
            return (ICoinFriendDiggTaskService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService
    public final void LIZLLL(InterfaceC1102650egu interfaceC1102650egu) {
        this.LIZ = interfaceC1102650egu;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService
    public final void LIZ(String str) {
        InterfaceC1102650egu interfaceC1102650egu = this.LIZ;
        if (interfaceC1102650egu != null) {
            interfaceC1102650egu.LIZ(str);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService
    public final String LIZIZ(boolean z) {
        InterfaceC1102650egu interfaceC1102650egu = this.LIZ;
        if (interfaceC1102650egu != null) {
            return interfaceC1102650egu.LIZIZ(z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService
    public final void LJFF(String str) {
        InterfaceC1102650egu interfaceC1102650egu = this.LIZ;
        if (interfaceC1102650egu != null) {
            interfaceC1102650egu.LIZLLL(new C1102600egp("collect_friend_like", str), false);
        }
    }

    @Override // com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService
    public final void LIZJ(String url, Function1<? super Drawable, Unit> function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        Drawable drawable = this.LIZIZ;
        if (drawable == null) {
            InterfaceC1102650egu interfaceC1102650egu = this.LIZ;
            if (interfaceC1102650egu != null) {
                interfaceC1102650egu.LIZJ(url, new ALambdaS498S0200000_25(this, (CoinFriendDiggTaskServiceImpl) function1, (Function1<? super Drawable, Unit>) 66));
                return;
            }
            return;
        }
        function1.invoke(drawable);
    }

    @Override // com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService
    public final void LJ(String str, Function1 function1, Function2 function2) {
        InterfaceC1102650egu interfaceC1102650egu;
        if (str != null && (interfaceC1102650egu = this.LIZ) != null) {
            interfaceC1102650egu.LJ(str);
        }
        InterfaceC1102650egu interfaceC1102650egu2 = this.LIZ;
        if (interfaceC1102650egu2 != null) {
            interfaceC1102650egu2.LJFF(true, new C1102600egp("collect_friend_like", str), function2, function1, false);
        }
    }
}
