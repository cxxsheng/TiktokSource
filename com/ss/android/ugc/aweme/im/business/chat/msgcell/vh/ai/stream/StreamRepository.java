package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream;

import X.C1708980uSr;
import X.C1725770utw;
import X.C1736770vBg;
import X.C1746690vRg;
import X.C1746730vRk;
import X.C1746760vRn;
import X.C1G2P;
import X.C1G2Q;
import X.InterfaceC1746780vRp;
import X.InterfaceC1746810vRs;
import Y.AConsumerS106S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.abtest.ImStreamMsgSpeedSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.chat.markdown.IIMMarkdownAccessService;
import com.ss.android.ugc.aweme.im.chat.markdown.IMMarkdownAccessServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StreamRepository {
    public static final long LIZ;
    public static final long LIZIZ;
    public static final long LIZJ;
    public static final List<String> LIZLLL;
    public static final Map<String, InterfaceC1746780vRp> LJ;
    public static final Map<String, String> LJFF;
    public static final Map<String, Long> LJI;
    public static final Set<Message> LJII;
    public static final Set<Message> LJIIIIZZ;
    public static final List<C1725770utw> LJIIIZ;

    public static final class ThunkFetcherBackend implements C1G2Q {
        public final String LIZ;
        public final InterfaceC1746810vRs LIZIZ;
        public Disposable LIZJ;
        public C1G2P LIZLLL;
        public int LJ;

        @Override // X.C1G2Q
        public final void onComplete() {
            this.LIZIZ.onComplete();
        }

        @Override // X.C1G2Q
        public final void LIZ(Throwable tr) {
            Intrinsics.checkNotNullParameter(tr, "tr");
            this.LIZIZ.onFailed(tr);
        }

        public ThunkFetcherBackend(String taskId, C1746730vRk observer) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.LIZ = taskId;
            this.LIZIZ = observer;
        }

        @Override // X.C1G2Q
        public final void LIZIZ(String field, String str) {
            Intrinsics.checkNotNullParameter(field, "field");
            if (Intrinsics.areEqual(field, "data") && this.LIZJ != null) {
                try {
                    this.LJ++;
                    this.LIZIZ.LIZ((C1746690vRg) GsonUtil.LIZ(str, C1746690vRg.class), this.LJ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.str7.str60", "onex", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZIZ.onFailed(e);
                }
            }
        }

        public final void LIZJ(int i, int i2, boolean z) {
            this.LIZJ = ChatRoomApiUtil.LIZ.fetchMessageStream(this.LIZ, i, i2, z).subscribeOn(Schedulers.io()).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS918S0100000_34(this, 635), 156)).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS918S0100000_34(this, 636), 156));
        }
    }

    public static void LJI() {
        for (Message message : LJII) {
            if (message != null) {
                message.getLocalExt().remove("ai_stream_show_text");
                C1736770vBg.LJJII(message);
            }
        }
        LJII.clear();
        for (Message message2 : LJIIIIZZ) {
            if (message2 != null) {
                message2.getLocalExt().remove("is_stream_disturbed");
                C1736770vBg.LJJII(message2);
            }
        }
        LJIIIIZZ.clear();
        ((LinkedHashMap) LJI).clear();
    }

    static {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Lazy lazy = ImStreamMsgSpeedSettings.LIZIZ;
        Long lLIZ = ((C1746760vRn) lazy.getValue()).LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 100;
        }
        LIZ = jLongValue;
        Long lLIZJ = ((C1746760vRn) lazy.getValue()).LIZJ();
        if (lLIZJ != null) {
            jLongValue2 = lLIZJ.longValue();
        } else {
            jLongValue2 = 30;
        }
        LIZIZ = jLongValue2;
        Long lLIZIZ = ((C1746760vRn) lazy.getValue()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue3 = lLIZIZ.longValue();
        } else {
            jLongValue3 = 120;
        }
        LIZJ = jLongValue3;
        LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP, "，", ".", "。", "?", "？", "！", "!"});
        LJ = new LinkedHashMap();
        LJFF = new LinkedHashMap();
        LJI = new LinkedHashMap();
        LJII = new LinkedHashSet();
        LJIIIIZZ = new LinkedHashSet();
        LJIIIZ = new ArrayList();
    }

    public static void LIZ(Message msg) {
        InterfaceC1746780vRp interfaceC1746780vRpRemove;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLJIIIIZZ = C1708980uSr.LJIIIIZZ(msg);
        if (strLJIIIIZZ != null && (interfaceC1746780vRpRemove = LJ.remove(strLJIIIIZZ)) != null) {
            interfaceC1746780vRpRemove.onDestroy();
            interfaceC1746780vRpRemove.LIZ();
        }
    }

    public static boolean LIZLLL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLJIIIIZZ = C1708980uSr.LJIIIIZZ(msg);
        if (strLJIIIIZZ == null || ((LinkedHashMap) LJ).get(strLJIIIIZZ) == null) {
            return false;
        }
        return true;
    }

    public static Observable LJ(Message msg, boolean z) {
        IIMMarkdownAccessService iIMMarkdownAccessServiceLIZIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLJIIIIZZ = C1708980uSr.LJIIIIZZ(msg);
        if (strLJIIIIZZ == null) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJ;
        Object imStreamProcessor = linkedHashMap.get(strLJIIIIZZ);
        if (imStreamProcessor == null) {
            if (z) {
                IIMMarkdownAccessService.LIZ.getClass();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMMarkdownAccessService.class, false);
                if (serviceFromMap != null) {
                    iIMMarkdownAccessServiceLIZIZ = (IIMMarkdownAccessService) serviceFromMap;
                } else {
                    iIMMarkdownAccessServiceLIZIZ = IMMarkdownAccessServiceImpl.LIZIZ();
                }
                if (iIMMarkdownAccessServiceLIZIZ == null || (imStreamProcessor = iIMMarkdownAccessServiceLIZIZ.LIZ(msg)) == null) {
                    imStreamProcessor = new ImStreamProcessor(msg);
                }
            } else {
                imStreamProcessor = new ImStreamProcessor(msg);
            }
            linkedHashMap.put(strLJIIIIZZ, imStreamProcessor);
        }
        InterfaceC1746780vRp interfaceC1746780vRp = (InterfaceC1746780vRp) imStreamProcessor;
        interfaceC1746780vRp.LIZJ(msg);
        return interfaceC1746780vRp.LIZIZ();
    }

    public static void LIZIZ(int i, String str, List list) {
        InterfaceC1746780vRp interfaceC1746780vRp;
        Object obj = ((LinkedHashMap) LJFF).get(str);
        if (obj == null || (interfaceC1746780vRp = (InterfaceC1746780vRp) ((LinkedHashMap) LJ).get(obj)) == null) {
            return;
        }
        interfaceC1746780vRp.LJ(i, list);
    }

    public static C1725770utw LJFF(String words, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(words, "words");
        C1725770utw c1725770utw = (C1725770utw) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(LJIIIZ);
        if (c1725770utw != null) {
            c1725770utw.LIZ = words;
            c1725770utw.LIZIZ = z;
            c1725770utw.LIZJ = list;
            c1725770utw.LIZLLL = list2;
            return c1725770utw;
        }
        return new C1725770utw(words, z, list, list2);
    }
}
