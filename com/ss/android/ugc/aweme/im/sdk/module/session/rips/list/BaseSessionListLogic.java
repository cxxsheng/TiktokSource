package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.AnonymousClass1591;
import X.C01G4;
import X.C0FTY;
import X.C1723450uqC;
import X.C1738730vEq;
import X.C1754030vdW;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1754740vef;
import X.C1844970y0C;
import X.C1858420yLt;
import X.C1858880yMd;
import X.C1859830yOA;
import X.C1861780yRJ;
import X.C1863830yUc;
import X.C1867080yZr;
import X.C20433414qf;
import X.C20433614qh;
import X.C2334891GLc;
import X.C777710UVy;
import X.C980303le;
import X.InterfaceC1860920yPv;
import X.InterfaceC1861720yRD;
import X.InterfaceC1861800yRL;
import X.InterfaceC515840K4t;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.crash.Ensure;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.IMUnreadCountReporterOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.ecom.ui.list.EcomSessionListLogic;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SessionCacheExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.GroupSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.HintGeneratorChain;
import com.ss.android.ugc.aweme.im.sdk.setting.IMSessionDeleteFixSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS82S1300000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseSessionListLogic extends BasicRipsLogic<SessionListState> implements SessionListLogicApi, InterfaceC515840K4t {
    public static boolean hasReportConversationList;
    public static SessionListUserActiveViewModel userActiveVM;
    public static final Companion Companion = new Companion();
    public static C1754030vdW greetingManager = new C1754030vdW();
    public static final Function0<HintGeneratorChain> singleChainProvider = AFLambdaS334S0000000_36.get$arr$(580);
    public static final Function0<HintGeneratorChain> groupChainProvider = AFLambdaS334S0000000_36.get$arr$(579);
    public static final CopyOnWriteArrayList<InterfaceC515840K4t> mCallbacks = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, AbstractC1860600yPP> parsedSessionMapGlobal = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, AbstractC1861480yQp> externalInteractMapGlobal = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, BaseCellModel> businessSessionMapGlobal = new ConcurrentHashMap<>();
    public static final InterfaceC1860920yPv dataContext = new InterfaceC1860920yPv() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic$Companion$dataContext$1
        @Override // X.InterfaceC1860920yPv
        public final void LIZ() {
        }

        @Override // X.InterfaceC1860920yPv
        public final SessionListUserActiveViewModel LIZJ() {
            BaseSessionListLogic.Companion.getClass();
            return BaseSessionListLogic.userActiveVM;
        }

        @Override // X.InterfaceC1860920yPv
        public final void LIZLLL(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            ConcurrentHashSet<C980303le<Boolean>> concurrentHashSet = C1861780yRJ.LIZ;
            C1861780yRJ.LIZ.remove(new C980303le(id, C777710UVy.a));
        }

        @Override // X.InterfaceC1860920yPv
        public final void LIZIZ(String id, Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ConcurrentHashSet<C980303le<Boolean>> concurrentHashSet = C1861780yRJ.LIZ;
            C1861780yRJ.LIZ.add(new C980303le<>(id, new AObjectS173S0100000_36((Function1) new ALambdaS94S1200000_12(this, (BaseSessionListLogic$Companion$dataContext$1) id, (String) callback, (Function1<? super Boolean, Unit>) 14), 125)));
        }
    };

    public boolean checkHasData(boolean z) {
        return true;
    }

    public void closeRecommend() {
    }

    public abstract void expandAllInteract();

    public abstract int getListSize();

    public abstract /* synthetic */ void insertOrUpdateSessionData(AbstractC1860600yPP abstractC1860600yPP, UpdateConversationInfo updateConversationInfo, TraceLog traceLog);

    public abstract long loadMore(String str);

    public void loadMoreConversation() {
    }

    public abstract /* synthetic */ void onDeleteExternalInteract(String str, TraceLog traceLog);

    public abstract /* synthetic */ void onDeleteSessionData(AbstractC1860600yPP abstractC1860600yPP, TraceLog traceLog);

    public abstract /* synthetic */ void onQuerySessionData(Map<String, AbstractC1860600yPP> map, TraceLog traceLog);

    public abstract void onSessionShowMob(int i, C1858880yMd c1858880yMd);

    public abstract /* synthetic */ void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog);

    public abstract /* synthetic */ void onUpdateExternalInteract(AbstractC1861480yQp abstractC1861480yQp, TraceLog traceLog);

    public void recallRemove(int i, C0FTY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void removeRecommend(C0FTY data, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void resetInitLoadStatus() {
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        RedPointReporter redPointReporter = RedPointReporter.a;
        redPointReporter.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "RedPointReporter_init", null);
        RedPointReporter.k = C1738730vEq.LIZ();
        RedPointReporter.j = Math.min(C1738730vEq.LIZ(), 99);
        IMLog2.LJIIJ(iMModuleTag, "RedPointReporter_onCreate", MapsKt__MapsKt.mapOf(TuplesKt.to("bottomRealCount", String.valueOf(RedPointReporter.k)), TuplesKt.to("bottomShowCount", String.valueOf(RedPointReporter.j))));
        C1738730vEq.LIZIZ(redPointReporter);
        ((Handler) RedPointReporter.b.getValue()).sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        RedPointReporter redPointReporter = RedPointReporter.a;
        redPointReporter.getClass();
        C1738730vEq.LIZJ(redPointReporter);
        RedPointReporter.i.clear();
        RedPointReporter.j = 0;
        RedPointReporter.k = 0;
        RedPointReporter.c = false;
        RedPointReporter.d = false;
        RedPointReporter.e = false;
        Lazy lazy = RedPointReporter.b;
        QmiHandler.removeMessages2((Handler) lazy.getValue(), 2);
        ((ConcurrentHashMap) C1867080yZr.LIZIZ).clear();
        if (((Number) IMUnreadCountReporterOptExp.LIZ.getValue()).intValue() == 1) {
            RedPointReporter.g.set(false);
            RedPointReporter.f.set(false);
            QmiHandler.removeMessages2((Handler) lazy.getValue(), 1);
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_destroy", null);
        if (C01G4.LIZ(17)) {
            synchronized (IMFluencyTaskPoolMgr.class) {
                IMModuleTag iMModuleTag = IMModuleTag.FLUENCY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reset ");
                sb.append("session_list");
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                Map<String, C2334891GLc> map = IMFluencyTaskPoolMgr.LIZ;
                C2334891GLc c2334891GLc = (C2334891GLc) ((LinkedHashMap) map).get("session_list");
                if (c2334891GLc != null) {
                    c2334891GLc.LJ(2);
                    c2334891GLc.LJ.clear();
                }
                map.remove("session_list");
            }
        }
    }

    public static final class Companion {
        public static AbstractC1861480yQp LJFF(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return BaseSessionListLogic.externalInteractMapGlobal.get(id);
        }

        public final void LJIIJJI(InterfaceC515840K4t callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_removeCallback", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode())), TuplesKt.to("callback", callback.toString())));
            BaseSessionListLogic.mCallbacks.remove(callback);
        }

        public final void LJIIL(InterfaceC515840K4t callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_setCallbacks", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode())), TuplesKt.to("callback", callback.toString())));
            BaseSessionListLogic.mCallbacks.add(callback);
        }

        public static void LJIILIIL(List list2, TraceLog traceLog) {
            Intrinsics.checkNotNullParameter(list2, "list2");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            NoticeSessionUtilsKt.LIZJ("BaseSessionListLogic_updateBusinessSessionList", new ALambdaS310S0300000_36(new ArrayList(list2), (ArrayList<Object>) traceLog, (TraceLog) list2, (List<Object>) 25), true);
        }

        public static void LIZLLL(Conversation conversation, TraceLog traceLog) {
            AbstractC1860600yPP abstractC1860600yPPRemove = BaseSessionListLogic.parsedSessionMapGlobal.remove(conversation.getConversationId());
            if (abstractC1860600yPPRemove != null) {
                LJII(abstractC1860600yPPRemove, "deleteConversation", traceLog);
            } else {
                AbstractC1860600yPP abstractC1860600yPPLIZ = LIZ(conversation, traceLog);
                if (abstractC1860600yPPLIZ != null) {
                    LJII(abstractC1860600yPPLIZ, "deleteConversation2", traceLog);
                }
            }
            RedPointReporter redPointReporter = RedPointReporter.a;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            redPointReporter.LIZLLL(conversationId);
        }

        public static void LIZJ(Conversation conversation, TraceLog traceLog) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_deleteConversation", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("cid", conversation.getConversationId())));
            if (((Boolean) IMSessionDeleteFixSettings.LIZ.getValue()).booleanValue()) {
                NoticeSessionUtilsKt.LIZJ("deleteConversation", new ALambdaS561S0200000_36(conversation, traceLog, 107), true);
            } else {
                LIZLLL(conversation, traceLog);
            }
        }

        public static void LJ(String id, TraceLog traceLog) {
            String string;
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            BaseSessionListLogic.externalInteractMapGlobal.remove(id);
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_deleteExternalInteract", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ()), TuplesKt.to("id", id)));
            Iterator<InterfaceC515840K4t> it = BaseSessionListLogic.mCallbacks.iterator();
            boolean z = false;
            while (it.hasNext()) {
                InterfaceC515840K4t next = it.next();
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
                if (next != null) {
                    string = next.toString();
                } else {
                    string = null;
                }
                pairArr[1] = TuplesKt.to("callback", string);
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_deleteExternalInteract run callback", MapsKt__MapsKt.mapOf(pairArr));
                if (next == null) {
                    z = true;
                } else {
                    next.onDeleteExternalInteract(id, traceLog);
                }
            }
            if (z) {
                Ensure.ensureNotReachHere();
            }
            RedPointReporter.a.LIZLLL(id);
        }

        public static void LJIILL(final AbstractC1861480yQp external, TraceLog traceLog) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(external, "external");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            if (Intrinsics.areEqual(external.k, "2")) {
                EcomSessionListLogic.Companion.getClass();
                EcomSessionListLogic.whiteListNoticeId.add(external.a);
            }
            ConcurrentHashMap<String, AbstractC1861480yQp> concurrentHashMap = BaseSessionListLogic.externalInteractMapGlobal;
            AbstractC1861480yQp abstractC1861480yQp = concurrentHashMap.get(external.a);
            if (abstractC1861480yQp != null) {
                external.LJIIIIZZ(abstractC1861480yQp);
            }
            concurrentHashMap.put(external.a, external);
            external.j = new AnonymousClass1591() { // from class: X.0yPS
                @Override // X.AnonymousClass1591
                public final boolean LIZ() {
                    return C1754270vdu.LJI().LIZ();
                }

                @Override // X.AnonymousClass1591
                public final boolean LIZIZ(SessionInteract interact) {
                    String str;
                    Intrinsics.checkNotNullParameter(interact, "interact");
                    AbstractC1861480yQp abstractC1861480yQp2 = external;
                    InterfaceC1861910yRW interfaceC1861910yRW = C1866020yY9.p;
                    if (interfaceC1861910yRW == null) {
                        return false;
                    }
                    String id = interfaceC1861910yRW.getId();
                    if (abstractC1861480yQp2 != null) {
                        str = abstractC1861480yQp2.a;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.equals(id, str)) {
                        return false;
                    }
                    return true;
                }

                @Override // X.AnonymousClass1591
                public final void LIZJ(C1859600yNn params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (C1754270vdu.LJI().LIZ()) {
                        InterfaceC1754870ves interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(ActivityStack.getMainActivity());
                        if (interfaceC1754870vesLJL != null) {
                            interfaceC1754870vesLJL.HQ(external);
                        }
                    }
                    C1859610yNo.LIZ(params);
                }

                @Override // X.AnonymousClass1591
                public final void LIZLLL(Context context, Fragment fragment, String tag) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    InterfaceC1754870ves interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(context);
                    if (interfaceC1754870vesLJL != null) {
                        interfaceC1754870vesLJL.AS(null, tag, fragment);
                    }
                }
            };
            int iLIZLLL = 0;
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_onUpdateExternalInteract", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ()), TuplesKt.to("id", external.a)));
            Iterator<InterfaceC515840K4t> it = BaseSessionListLogic.mCallbacks.iterator();
            while (true) {
                numValueOf = null;
                String string = null;
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC515840K4t next = it.next();
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
                if (next != null) {
                    string = next.toString();
                }
                pairArr[1] = TuplesKt.to("callback", string);
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_updateExternalInteract run callback", MapsKt__MapsKt.mapOf(pairArr));
                if (next != null) {
                    next.onUpdateExternalInteract(external, traceLog);
                }
            }
            RedPointReporter redPointReporter = RedPointReporter.a;
            String str = external.a;
            UnreadState unreadStateLIZIZ = external.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ != null) {
                iLIZLLL = unreadStateLIZIZ.LIZLLL();
            }
            int i = external.b;
            UnreadState unreadStateLIZIZ2 = external.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ2 != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ2.LIZIZ());
            }
            redPointReporter.LJIIIZ(str, iLIZLLL, false, i, numValueOf);
        }

        public static AbstractC1860600yPP LIZ(Conversation conversation, TraceLog traceLog) {
            Long lValueOf;
            Message lastMessage;
            Long lValueOf2;
            Long lValueOf3;
            Long lValueOf4;
            Long lValueOf5;
            Long lValueOf6;
            Long lValueOf7;
            Long lValueOf8;
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            if (conversation.isLastHintMessageUpdated()) {
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                Pair[] pairArr = new Pair[3];
                if (traceLog != null) {
                    lValueOf8 = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf8 = null;
                }
                pairArr[0] = TuplesKt.to("opID", lValueOf8);
                pairArr[1] = TuplesKt.to("cid", conversation.getConversationId());
                pairArr[2] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_convertToIMSessionData use lastHintMessage", MapsKt__MapsKt.mapOf(pairArr));
                lastMessage = conversation.getLastHintMessage();
            } else {
                IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr2 = new Pair[3];
                if (traceLog != null) {
                    lValueOf = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf = null;
                }
                pairArr2[0] = TuplesKt.to("opID", lValueOf);
                pairArr2[1] = TuplesKt.to("cid", conversation.getConversationId());
                pairArr2[2] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                IMLog2.LJIIJ(iMModuleTag2, "BaseSessionListLogic_convertToIMSessionData use lastMessage", MapsKt__MapsKt.mapOf(pairArr2));
                lastMessage = conversation.getLastMessage();
            }
            if (IMClearMsgExp.LIZ()) {
                if (!ConversationExtKt.LIZIZ(conversation) && lastMessage == null) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.SESSION_LIST;
                    Pair[] pairArr3 = new Pair[3];
                    if (traceLog != null) {
                        lValueOf7 = Long.valueOf(traceLog.LIZ);
                    } else {
                        lValueOf7 = null;
                    }
                    pairArr3[0] = TuplesKt.to("opID", lValueOf7);
                    pairArr3[1] = TuplesKt.to("cid", conversation.getConversationId());
                    pairArr3[2] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                    IMLog2.LJIIJ(iMModuleTag3, "BaseSessionListLogic_convertToIMSessionData fail, cause lastMessage is null, 会话展示不出来1", MapsKt__MapsKt.mapOf(pairArr3));
                    return null;
                }
            } else if (lastMessage == null) {
                IMModuleTag iMModuleTag4 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr4 = new Pair[3];
                if (traceLog != null) {
                    lValueOf2 = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf2 = null;
                }
                pairArr4[0] = TuplesKt.to("opID", lValueOf2);
                pairArr4[1] = TuplesKt.to("cid", conversation.getConversationId());
                pairArr4[2] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                IMLog2.LJIIJ(iMModuleTag4, "BaseSessionListLogic_convertToIMSessionData fail, cause lastMessage is null, 会话展示不出来2", MapsKt__MapsKt.mapOf(pairArr4));
                return null;
            }
            if (conversation.getSortOrder() <= 0) {
                IMModuleTag iMModuleTag5 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr5 = new Pair[3];
                if (traceLog != null) {
                    lValueOf6 = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf6 = null;
                }
                pairArr5[0] = TuplesKt.to("opID", lValueOf6);
                pairArr5[1] = TuplesKt.to("cid", conversation.getConversationId());
                pairArr5[2] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                IMLog2.LJIIJ(iMModuleTag5, "BaseSessionListLogic_convertToIMSessionData fail, sortOrder <= 0, 会话展示不出来", MapsKt__MapsKt.mapOf(pairArr5));
                return null;
            }
            C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
            if (TextUtils.isEmpty(c1859830yOALJIIIIZZ.r)) {
                lValueOf3 = -1L;
            } else {
                lValueOf3 = Long.valueOf(Long.parseLong(c1859830yOALJIIIIZZ.r));
            }
            Intrinsics.checkNotNullExpressionValue(lValueOf3, "getCurrentUidLong(...)");
            int iLIZ = C1863830yUc.LIZ(lValueOf3.longValue(), conversation);
            if (iLIZ < 0) {
                IMModuleTag iMModuleTag6 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr6 = new Pair[4];
                if (traceLog != null) {
                    lValueOf5 = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf5 = null;
                }
                pairArr6[0] = TuplesKt.to("opID", lValueOf5);
                pairArr6[1] = TuplesKt.to("cid", conversation.getConversationId());
                pairArr6[2] = TuplesKt.to("validCheckCode", Integer.valueOf(iLIZ));
                pairArr6[3] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                IMLog2.LJIIJ(iMModuleTag6, "BaseSessionListLogic_convertToIMSessionData fail, isConversationValid , 会话展示不出来", MapsKt__MapsKt.mapOf(pairArr6));
                return null;
            }
            if (conversation.isGroupChat()) {
                GroupSessionData groupSessionData = new GroupSessionData(conversation, BaseSessionListLogic.groupChainProvider.invoke(), -1);
                BaseSessionListLogic.Companion.getClass();
                groupSessionData.LJFF = new WeakReference<>(BaseSessionListLogic.dataContext);
                groupSessionData.LJIILIIL();
                return groupSessionData;
            }
            if (!conversation.isSingleChat()) {
                return null;
            }
            if (C1754620veT.LJ(conversation.getConversationId()) <= 0) {
                IMModuleTag iMModuleTag7 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr7 = new Pair[3];
                if (traceLog != null) {
                    lValueOf4 = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf4 = null;
                }
                pairArr7[0] = TuplesKt.to("opID", lValueOf4);
                pairArr7[1] = TuplesKt.to("cid", conversation.getConversationId());
                pairArr7[2] = TuplesKt.to("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                IMLog2.LJIIJ(iMModuleTag7, "BaseSessionListLogic_convertToIMSessionData fail, cause cid is illegal,uid parse fail, 会话展示不出来", MapsKt__MapsKt.mapOf(pairArr7));
                return null;
            }
            SingleSessionData singleSessionData = new SingleSessionData(conversation, BaseSessionListLogic.greetingManager, BaseSessionListLogic.singleChainProvider.invoke(), -1, BaseSessionListLogic.dataContext.LIZJ());
            BaseSessionListLogic.Companion.getClass();
            singleSessionData.LJFF = new WeakReference<>(BaseSessionListLogic.dataContext);
            singleSessionData.LJIIL();
            return singleSessionData;
        }

        public static void LJIILJJIL(Conversation conversation, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            LJI(conversation, traceLog, "updateConversation", updateConversationInfo);
        }

        public static Map LJIIIZ(List list, String str, TraceLog traceLog) {
            ConcurrentHashMap<String, AbstractC1860600yPP> concurrentHashMap = BaseSessionListLogic.parsedSessionMapGlobal;
            int size = concurrentHashMap.size();
            Map<? extends String, ? extends AbstractC1860600yPP> mapLIZIZ = LIZIZ(list, str, traceLog);
            concurrentHashMap.putAll(mapLIZIZ);
            int size2 = concurrentHashMap.size();
            Lazy lazy = SessionCacheExperiment.LIZ;
            if (size + 1 <= 20 && 20 <= size2) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(AFLambdaS365S0000000_12.get$arr$(417));
                if (listLIZIZ == null) {
                    listLIZIZ = new ArrayList();
                }
                C1858420yLt c1858420yLt = new C1858420yLt();
                c20433414qfLIZ.getClass();
                C20433614qh.LJ().LLLLLL(listLIZIZ, c1858420yLt);
            }
            return mapLIZIZ;
        }

        public static void LJIIJ(final List conversations, final String from, final TraceLog traceLog) {
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            Intrinsics.checkNotNullParameter(from, "from");
            final String str = C1859830yOA.LJIIIIZZ().r;
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "BaseSessionListLogic_queryConversationList begin", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("uid", str), TuplesKt.to("from", from)));
            NoticeSessionUtilsKt.LIZJ("BaseSessionListLogic_queryConversationList", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic$Companion$queryConversationList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String string;
                    SessionListLogicPreloader.LJ.getClass();
                    SessionListLogicPreloader.LJI("queryConversationList");
                    traceLog.LIZIZ("BaseSessionListLogic_queryConversationList", true);
                    IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                    IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_queryConversationList run", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("uid", C1859830yOA.LJIIIIZZ().r), TuplesKt.to("size", Integer.valueOf(conversations.size()))));
                    BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                    List<Conversation> list = conversations;
                    TraceLog traceLog2 = traceLog;
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    companion.getClass();
                    Map<String, AbstractC1860600yPP> mapLJIIIZ = BaseSessionListLogic.Companion.LJIIIZ(list, str2, traceLog2);
                    traceLog.LIZIZ("qcl2", false);
                    TraceLog traceLog3 = traceLog;
                    String str3 = from;
                    Intrinsics.checkNotNull(str);
                    traceLog3.LIZIZ("BaseSessionListLogic_querySessionData", true);
                    IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_querySessionData begin", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog3.LIZ)), TuplesKt.to("uid", C1859830yOA.LJIIIIZZ().r), TuplesKt.to("mapSize", Integer.valueOf(mapLJIIIZ.size())), TuplesKt.to("from", str3)));
                    CopyOnWriteArrayList<InterfaceC515840K4t> copyOnWriteArrayList = BaseSessionListLogic.mCallbacks;
                    IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_querySessionData after filter", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog3.LIZ)), TuplesKt.to("outMapSize", Integer.valueOf(mapLJIIIZ.size())), TuplesKt.to("callPath", traceLog3.LIZ()), TuplesKt.to("callbackSize", Integer.valueOf(copyOnWriteArrayList.size()))));
                    Iterator<InterfaceC515840K4t> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC515840K4t next = it.next();
                        IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog3.LIZ));
                        if (next != null) {
                            string = next.toString();
                        } else {
                            string = null;
                        }
                        pairArr[1] = TuplesKt.to("callback", string);
                        IMLog2.LJIIJ(iMModuleTag2, "BaseSessionListLogic_querySessionData run callback", MapsKt__MapsKt.mapOf(pairArr));
                        if (next != null) {
                            next.onQuerySessionData(mapLJIIIZ, traceLog3);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, true);
        }

        public static void LJII(AbstractC1860600yPP abstractC1860600yPP, String str, TraceLog traceLog) {
            Integer numValueOf;
            String string;
            traceLog.LIZIZ("BaseSessionListLogic_onDeleteSession", true);
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
            pairArr[1] = TuplesKt.to("from", str);
            CopyOnWriteArrayList<InterfaceC515840K4t> copyOnWriteArrayList = BaseSessionListLogic.mCallbacks;
            if (copyOnWriteArrayList != null) {
                numValueOf = Integer.valueOf(copyOnWriteArrayList.size());
            } else {
                numValueOf = null;
            }
            pairArr[2] = TuplesKt.to("callbackSize", numValueOf);
            pairArr[3] = TuplesKt.to("cid", abstractC1860600yPP.LIZ.getConversationId());
            pairArr[4] = TuplesKt.to("callPath", traceLog.LIZ());
            IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_onDeleteSession", MapsKt__MapsKt.mapOf(pairArr));
            Iterator<InterfaceC515840K4t> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC515840K4t next = it.next();
                IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                Pair[] pairArr2 = new Pair[2];
                pairArr2[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
                if (next != null) {
                    string = next.toString();
                } else {
                    string = null;
                }
                pairArr2[1] = TuplesKt.to("callback", string);
                IMLog2.LJIIJ(iMModuleTag2, "BaseSessionListLogic_onDeleteSession run callback", MapsKt__MapsKt.mapOf(pairArr2));
                if (next != null) {
                    next.onDeleteSessionData(abstractC1860600yPP, traceLog);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void LJIIIIZZ(AbstractC1861480yQp interact, Context context, InterfaceC1861800yRL interactContext) {
            long jMax;
            C1844970y0C c1844970y0C;
            InterfaceC1861720yRD interfaceC1861720yRD;
            Intrinsics.checkNotNullParameter(interact, "interact");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(interactContext, "interactContext");
            IMModuleTag iMModuleTag = IMModuleTag.UNPINNED_SORTED;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processExternalInteract ");
            sb.append(interact.a);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!ImCancelTopSortOptExp.LIZ() || interact.i == 50) {
                jMax = interact.h;
            } else {
                jMax = Math.max(interact.h, C1754050vdY.LJ().LJIIJJI(interact.a));
            }
            C1754740vef c1754740vef = C1754740vef.LIZ;
            int i = interact.i;
            c1754740vef.getClass();
            interact.c = C1754740vef.LIZIZ(i, jMax);
            if ((interact instanceof InterfaceC1861720yRD) && (interfaceC1861720yRD = (InterfaceC1861720yRD) interact) != null) {
                interfaceC1861720yRD.LIZJ(AFLambdaS394S0000000_36.get$arr$(104));
                interfaceC1861720yRD.LIZLLL(new ALambdaS561S0200000_36(context, interfaceC1861720yRD, 108));
            }
            if ((interact instanceof C1844970y0C) && (c1844970y0C = (C1844970y0C) interact) != null && c1844970y0C.l.getShowTimestamp()) {
                c1844970y0C.f3817m = TimeUtils.getCreateTimeDescriptionForSessionList(context, c1844970y0C.h);
            }
            interact.LJIIJJI(interactContext);
        }

        public static Map LIZIZ(List conversations, String uid, TraceLog traceLog) {
            Long lValueOf;
            Integer numValueOf;
            UnreadState.UnreadStyle unreadStyleLIZJ;
            Long lValueOf2;
            UnreadState unreadStateLJIIJ;
            UnreadState unreadStateLJIIJ2;
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            Intrinsics.checkNotNullParameter(uid, "uid");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = conversations.iterator();
            while (it.hasNext()) {
                Conversation conversation = (Conversation) it.next();
                BaseSessionListLogic.Companion.getClass();
                AbstractC1860600yPP abstractC1860600yPPLIZ = LIZ(conversation, traceLog);
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                Pair[] pairArr = new Pair[5];
                if (traceLog != null) {
                    lValueOf = Long.valueOf(traceLog.LIZ);
                } else {
                    lValueOf = null;
                }
                pairArr[0] = TuplesKt.to("opID", lValueOf);
                pairArr[1] = TuplesKt.to("uid", C1859830yOA.LJIIIIZZ().r);
                pairArr[2] = TuplesKt.to("cid", conversation.getConversationId());
                if (abstractC1860600yPPLIZ != null && (unreadStateLJIIJ2 = abstractC1860600yPPLIZ.LJIIJ()) != null) {
                    numValueOf = Integer.valueOf(unreadStateLJIIJ2.LIZLLL());
                } else {
                    numValueOf = null;
                }
                pairArr[3] = TuplesKt.to("unreadCount", numValueOf);
                if (abstractC1860600yPPLIZ != null && (unreadStateLJIIJ = abstractC1860600yPPLIZ.LJIIJ()) != null) {
                    unreadStyleLIZJ = unreadStateLJIIJ.LIZJ();
                } else {
                    unreadStyleLIZJ = null;
                }
                pairArr[4] = TuplesKt.to("unreadStyle", unreadStyleLIZJ);
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_convertToIMSessionDataMap", MapsKt__MapsKt.mapOf(pairArr));
                if (abstractC1860600yPPLIZ != null) {
                    linkedHashMap.put(conversation.getConversationId(), abstractC1860600yPPLIZ);
                }
                if (!NoticeSessionUtilsKt.LJI) {
                    Pair[] pairArr2 = new Pair[3];
                    if (traceLog != null) {
                        lValueOf2 = Long.valueOf(traceLog.LIZ);
                    } else {
                        lValueOf2 = null;
                    }
                    pairArr2[0] = TuplesKt.to("opID", lValueOf2);
                    pairArr2[1] = TuplesKt.to("uid", C1859830yOA.LJIIIIZZ().r);
                    pairArr2[2] = TuplesKt.to("cid", conversation.getConversationId());
                    IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_convertToIMSessionDataMap current is not active...", MapsKt__MapsKt.mapOf(pairArr2));
                    return new LinkedHashMap();
                }
                if (abstractC1860600yPPLIZ != null) {
                    RedPointReporter redPointReporter = RedPointReporter.a;
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    redPointReporter.LJIIIZ(conversationId, (int) conversation.getUnreadCount(), false, -1000, null);
                } else {
                    RedPointReporter redPointReporter2 = RedPointReporter.a;
                    String conversationId2 = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    redPointReporter2.LIZLLL(conversationId2);
                }
            }
            return linkedHashMap;
        }

        public static void LJI(Conversation conversation, TraceLog traceLog, String str, UpdateConversationInfo updateConversationInfo) {
            String str2;
            traceLog.LIZIZ("BaseSessionListLogic_insertOrUpdateSessionData", true);
            String str3 = C1859830yOA.LJIIIIZZ().r;
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog.LIZ));
            pairArr[1] = TuplesKt.to("uid", str3);
            pairArr[2] = TuplesKt.to("cid", conversation.getConversationId());
            pairArr[3] = TuplesKt.to("from", str);
            if (updateConversationInfo != null) {
                str2 = updateConversationInfo.LIZ;
            } else {
                str2 = null;
            }
            pairArr[4] = TuplesKt.to("info.from", str2);
            IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_insertOrUpdateSessionData", MapsKt__MapsKt.mapOf(pairArr));
            NoticeSessionUtilsKt.LIZJ("BaseSessionListLogic_insertOrUpdateSessionData", new ALambdaS82S1300000_12(conversation, traceLog, str3, updateConversationInfo, 1), true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
