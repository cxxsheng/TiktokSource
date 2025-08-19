package com.ss.android.ugc.aweme.im.service.service;

import X.C1414250mnU;
import X.C1831070xdm;
import X.C1831420xeL;
import X.C1835810xlQ;
import X.InterfaceC1745510vPm;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.SendEmojiRequest;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IImMessageService {
    void LIZIZ(int i, String str, String str2, String str3, int i2, String str4, Map<String, String> map, Function1<? super C1835810xlQ, Unit> function1);

    void LIZJ(SendEmojiRequest sendEmojiRequest, Function1<? super C1835810xlQ, Unit> function1);

    void LJ(int i, String str, String str2, String str3, int i2, String str4, Map<String, String> map, Map<String, String> map2, Function1<? super C1835810xlQ, Unit> function1);

    void LJFF(int i, String str, String str2, int i2, String str3, Map<String, String> map, Function1<? super C1835810xlQ, Unit> function1);

    void LJIIJ(Message message);

    void LJIIJJI(String str, String str2);

    void LJIIL(String str, String str2, String str3, C1414250mnU c1414250mnU);

    boolean LJIILIIL(String str, String str2, String str3, List list);

    void LJIILJJIL();

    void LJIILL(Message message, C1831420xeL c1831420xeL);

    void LJIILLIIL(Message message);

    void LJIIZILJ(String str, String str2);

    void LJIJI(String str, String str2, C1831070xdm c1831070xdm);

    void LJJ();

    int LJJI();

    void LJJIFFI(String str, String str2, InterfaceC1745510vPm interfaceC1745510vPm);
}
