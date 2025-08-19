package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.InterfaceC573180MTh;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public final class MsgContentCollect_aweme_fund_impl implements IMsgContentCollect {
    public static volatile MsgContentCollect_aweme_fund_impl LIZ;

    public static MsgContentCollect_aweme_fund_impl LJFF() {
        if (LIZ == null) {
            synchronized (MsgContentCollect_aweme_fund_impl.class) {
                if (LIZ == null) {
                    LIZ = new MsgContentCollect_aweme_fund_impl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Integer, Function2<Message, Boolean, Object>> LIZ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_aweme_fund_impl.LIZ;
        return KspMsgContentResolver_aweme_fund_impl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Class<?>, Class<?>> LIZIZ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_aweme_fund_impl.LIZ;
        return KspMsgContentResolver_aweme_fund_impl.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LIZJ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_aweme_fund_impl.LIZ;
        return KspMsgContentResolver_aweme_fund_impl.LJ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Integer, List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>>> LIZLLL() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_aweme_fund_impl.LIZ;
        return KspMsgContentResolver_aweme_fund_impl.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final List<Pair<InterfaceC573180MTh, Function2<Message, Boolean, Object>>> LJ() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_aweme_fund_impl.LIZ;
        return KspMsgContentResolver_aweme_fund_impl.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.msg.IMsgContentCollect
    public final Map<Integer, Class<?>> getContentMap() {
        Map<Integer, Function2<Message, Boolean, Object>> map = KspMsgContentResolver_aweme_fund_impl.LIZ;
        return KspMsgContentResolver_aweme_fund_impl.LIZLLL;
    }
}
