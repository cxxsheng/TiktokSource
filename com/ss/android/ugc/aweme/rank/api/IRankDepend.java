package com.ss.android.ugc.aweme.rank.api;

import X.InterfaceC890540Ypt;
import java.util.List;

/* loaded from: classes15.dex */
public interface IRankDepend<T, V> {

    public static final class DefaultImpls {
        public static <T, V> int getMultiColumnExp(IRankDepend<T, V> iRankDepend) {
            return -1;
        }
    }

    V LJJIJ();

    List<T> LJLLLL(int i);

    void LLLIIIL(List<? extends T> list, InterfaceC890540Ypt<T> interfaceC890540Ypt);

    int LLLLLLIL();
}
