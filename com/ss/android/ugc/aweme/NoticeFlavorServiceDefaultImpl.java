package com.ss.android.ugc.aweme;

import X.C157H;
import X.InterfaceC19439010uf;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes37.dex */
public final class NoticeFlavorServiceDefaultImpl implements INoticeFlavorService {
    public static volatile NoticeFlavorServiceDefaultImpl LIZ;

    public static NoticeFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (NoticeFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.INoticeFlavorService
    public final boolean LJFF(int i) {
        return i == 0 || i == 16 || i == 1 || i == 2 || i == 3 || i == 9 || i == 5 || i == 7 || i == 13 || i == 64 || i == 6 || i == 8 || i == 65 || i == 662 || i == 66;
    }

    @Override // com.ss.android.ugc.aweme.INoticeFlavorService
    public final int[] LJII() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return new int[]{platformAbility.getSocialNotice().LJJJLL(), platformAbility.getSocialNotice().LJJJJZ(), platformAbility.getSocialNotice().LJJJI(), platformAbility.getSocialNotice().LJJL(), platformAbility.getSocialNotice().LJIJJLI(), platformAbility.getSocialNotice().LJJJZ(), 99};
    }

    @Override // com.ss.android.ugc.aweme.INoticeFlavorService
    public final List<Integer> LJI() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getSocialNotice().LJL()) {
            copyOnWriteArrayList.add(Integer.valueOf(platformAbility.getSocialNotice().LJJIIJZLJL()));
            if (!platformAbility.getSocialNotice().LIZIZ()) {
                copyOnWriteArrayList.add(Integer.valueOf(platformAbility.getSocialNotice().LJJJLL()));
            }
        } else {
            platformAbility.getSocialNotice().LJJIIZI();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(platformAbility.getSocialNotice().LJJJLL()), Integer.valueOf(platformAbility.getSocialNotice().LJJJJZ()), Integer.valueOf(platformAbility.getSocialNotice().LJJL()), Integer.valueOf(platformAbility.getSocialNotice().LJIJJLI()), 520);
            listMutableListOf.addAll(platformAbility.getSocialNotice().LJJIZ());
            copyOnWriteArrayList.addAll(listMutableListOf);
        }
        if (((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJIIIIZZ() == 1) {
            copyOnWriteArrayList.add(99);
            copyOnWriteArrayList.add(104);
            copyOnWriteArrayList.add(105);
            copyOnWriteArrayList.add(106);
            copyOnWriteArrayList.add(9901);
            if (IMCSBBoxExp.isEnable()) {
                copyOnWriteArrayList.add(99201);
            }
        }
        return copyOnWriteArrayList;
    }
}
