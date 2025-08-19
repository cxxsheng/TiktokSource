package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes37.dex */
public final class LeakMsgInitMsgModelResult {
    public static final Companion LIZLLL = new Companion();
    public final List<Message> LIZ;
    public final List<Message> LIZIZ;
    public final LeakMsgPreContinueInfo LIZJ;

    public static final class Companion {
    }

    public LeakMsgInitMsgModelResult(List<Message> list, List<Message> list2, LeakMsgPreContinueInfo leakMsgPreContinueInfo) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = leakMsgPreContinueInfo;
    }

    @JvmStatic
    public static final LeakMsgInitMsgModelResult LIZ(IMSdkContext iMSdkContext, List<Message> list, List<Message> list2, LeakMsgPreContinueInfo leakMsgPreContinueInfo) {
        LIZLLL.getClass();
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if (list2 == null) {
            list2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (leakMsgPreContinueInfo == null) {
            leakMsgPreContinueInfo = new LeakMsgPreContinueInfo(iMSdkContext);
        }
        return new LeakMsgInitMsgModelResult(list, list2, leakMsgPreContinueInfo);
    }
}
