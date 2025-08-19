package com.ss.android.ugc.aweme.split.mv_lib.msg;

import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public interface IMsgContentCollect {
    Map<Integer, Function2<Message, Boolean, Object>> LIZ();

    Map<Class<?>, Class<?>> LIZIZ();

    List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LIZJ();

    Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZLLL();

    List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJ();

    Map<Integer, Class<?>> getContentMap();
}
