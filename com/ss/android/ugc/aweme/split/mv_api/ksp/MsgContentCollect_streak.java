package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public final class MsgContentCollect_streak implements IMsgContentCollect {
    public static volatile MsgContentCollect_streak LIZ;

    public static MsgContentCollect_streak LJFF() {
        if (LIZ == null) {
            synchronized (MsgContentCollect_streak.class) {
                if (LIZ == null) {
                    LIZ = new MsgContentCollect_streak();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Integer, Function2<Message, Boolean, Object>> LIZ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_streak.LIZ;
        return KspMsgContentResolver_streak.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Class<?>, Class<?>> LIZIZ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_streak.LIZ;
        return KspMsgContentResolver_streak.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LIZJ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_streak.LIZ;
        return KspMsgContentResolver_streak.LJ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZLLL() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_streak.LIZ;
        return KspMsgContentResolver_streak.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_streak.LIZ;
        return KspMsgContentResolver_streak.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Integer, Class<?>> getContentMap() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_streak.LIZ;
        return KspMsgContentResolver_streak.LIZLLL;
    }
}
