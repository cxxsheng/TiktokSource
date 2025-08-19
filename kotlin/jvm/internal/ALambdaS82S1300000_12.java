package kotlin.jvm.internal;

import X.AbstractC1860600yPP;
import X.C0L7O;
import X.C0L7R;
import X.C0LA6;
import X.C1G59;
import X.C530450KkS;
import X.C539340Kyn;
import X.C542590L9q;
import X.C744140T0v;
import X.InterfaceC2239111Cde;
import X.InterfaceC515840K4t;
import X.RunnableC542570L9o;
import android.content.Intent;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.composer.tools.CheckResult;
import com.ss.android.ugc.aweme.services.composer.tools.FaceImageCheckResult;
import com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser;
import com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseStickers$2$2$1;
import com.ss.android.ugc.aweme.social.modelparser.ModelSilentStickerParser;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.canvas.Canvas;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS82S1300000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S1300000_12 aLambdaS82S1300000_12) {
        ((Function3) aLambdaS82S1300000_12.l1).invoke(((InterfaceC2239111Cde) aLambdaS82S1300000_12.l3).LIZ((JSONObject) aLambdaS82S1300000_12.l2), Boolean.FALSE, aLambdaS82S1300000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S1300000_12 aLambdaS82S1300000_12) {
        List<SessionInteract> listAssembleListData = ((LabelTabSessionListLogic) aLambdaS82S1300000_12.l3).assembleListData();
        LabelTabSessionListLogic labelTabSessionListLogic = (LabelTabSessionListLogic) aLambdaS82S1300000_12.l3;
        NoticeSessionUtilsKt.runOnMain(labelTabSessionListLogic, new ALambdaS37S1400000_12((TraceLog) aLambdaS82S1300000_12.l2, (TraceLog) aLambdaS82S1300000_12.l1, (List<? extends SessionInteract>) listAssembleListData, (List<? extends SessionInteract>) aLambdaS82S1300000_12.s0, (String) labelTabSessionListLogic, (LabelTabSessionListLogic) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS82S1300000_12 aLambdaS82S1300000_12) {
        final ALambdaS37S1400000_12 aLambdaS37S1400000_12 = new ALambdaS37S1400000_12((TraceLog) aLambdaS82S1300000_12.l2, (TraceLog) aLambdaS82S1300000_12.l1, (List<? extends SessionInteract>) ((SessionListLogic) aLambdaS82S1300000_12.l3).assembleListData(), (List<? extends SessionInteract>) aLambdaS82S1300000_12.s0, (String) aLambdaS82S1300000_12.l3, (SessionListLogic) 1);
        Set<Integer> set = NoticeSessionUtilsKt.LIZ;
        AsyncStackHandler.postAtFrontOfQueue(NoticeSessionUtilsKt.LIZLLL, new Runnable() { // from class: X.0Jb8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS37S1400000_12.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS82S1300000_12 aLambdaS82S1300000_12) {
        float fFloatValue;
        Canvas canvasLIZ;
        Float duration;
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> parseStickers: go publish block");
        int iIntValue = ((EditComposerModelParser) aLambdaS82S1300000_12.l3).LJFF.getFirst().intValue();
        int iIntValue2 = ((EditComposerModelParser) aLambdaS82S1300000_12.l3).LJFF.getSecond().intValue();
        C0L7O c0l7o = ((EditComposerModelParser) aLambdaS82S1300000_12.l3).LIZIZ;
        C0LA6 c0la6 = c0l7o.LJIIJ;
        C0L7R c0l7r = c0l7o.LJFF;
        if (c0l7r != null && (canvasLIZ = c0l7r.LIZ()) != null && (duration = canvasLIZ.getDuration()) != null) {
            fFloatValue = duration.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EditComposerModelParser$parseStickers$2$2$1(new ModelSilentStickerParser(c0la6, (int) (fFloatValue * 1000)), (EditComposerModelParser) aLambdaS82S1300000_12.l3, iIntValue, iIntValue2, new C744140T0v(aLambdaS82S1300000_12.s0, iIntValue, iIntValue2, iIntValue, iIntValue2), (Intent) aLambdaS82S1300000_12.l2, (Continuation) aLambdaS82S1300000_12.l1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S1300000_12 aLambdaS82S1300000_12) {
        boolean zLIZIZ;
        Integer numValueOf;
        String string;
        if (IMClearMsgExp.LIZ()) {
            zLIZIZ = ConversationExtKt.LIZIZ((Conversation) aLambdaS82S1300000_12.l1);
        } else {
            zLIZIZ = false;
        }
        if (((Conversation) aLambdaS82S1300000_12.l1).getLastMessage() == null && !zLIZIZ) {
            BaseSessionListLogic.Companion.getClass();
            AbstractC1860600yPP abstractC1860600yPPRemove = BaseSessionListLogic.parsedSessionMapGlobal.remove(((Conversation) aLambdaS82S1300000_12.l1).getConversationId());
            if (abstractC1860600yPPRemove != null) {
                BaseSessionListLogic.Companion.LJII(abstractC1860600yPPRemove, "insertOrUpdateSessionData", (TraceLog) aLambdaS82S1300000_12.l3);
            }
        } else if (((Conversation) aLambdaS82S1300000_12.l1).isLastHintMessageUpdated() && ((Conversation) aLambdaS82S1300000_12.l1).getLastHintMessage() == null && !zLIZIZ) {
            BaseSessionListLogic.Companion.getClass();
            AbstractC1860600yPP abstractC1860600yPPRemove2 = BaseSessionListLogic.parsedSessionMapGlobal.remove(((Conversation) aLambdaS82S1300000_12.l1).getConversationId());
            if (abstractC1860600yPPRemove2 != null) {
                BaseSessionListLogic.Companion.LJII(abstractC1860600yPPRemove2, "insertOrUpdateSessionData2", (TraceLog) aLambdaS82S1300000_12.l3);
            }
        } else {
            BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf((Conversation) aLambdaS82S1300000_12.l1);
            TraceLog traceLog = (TraceLog) aLambdaS82S1300000_12.l3;
            String str = aLambdaS82S1300000_12.s0;
            Intrinsics.checkNotNull(str);
            companion.getClass();
            AbstractC1860600yPP abstractC1860600yPP = (AbstractC1860600yPP) ((LinkedHashMap) BaseSessionListLogic.Companion.LJIIIZ(listListOf, str, traceLog)).get(((Conversation) aLambdaS82S1300000_12.l1).getConversationId());
            if (abstractC1860600yPP != null) {
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_insertOrUpdateSessionData run", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS82S1300000_12.l3).LIZ)), TuplesKt.to("uid", aLambdaS82S1300000_12.s0), TuplesKt.to("cid", ((Conversation) aLambdaS82S1300000_12.l1).getConversationId())));
                UpdateConversationInfo updateConversationInfo = (UpdateConversationInfo) aLambdaS82S1300000_12.l2;
                TraceLog traceLog2 = (TraceLog) aLambdaS82S1300000_12.l3;
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("opID", Long.valueOf(traceLog2.LIZ));
                CopyOnWriteArrayList<InterfaceC515840K4t> copyOnWriteArrayList = BaseSessionListLogic.mCallbacks;
                if (copyOnWriteArrayList != null) {
                    numValueOf = Integer.valueOf(copyOnWriteArrayList.size());
                } else {
                    numValueOf = null;
                }
                pairArr[1] = TuplesKt.to("callbackSize", numValueOf);
                pairArr[2] = TuplesKt.to("cid", abstractC1860600yPP.LIZ.getConversationId());
                pairArr[3] = TuplesKt.to("callPath", traceLog2.LIZ());
                IMLog2.LJIIJ(iMModuleTag, "BaseSessionListLogic_insertOrUpdateSession", MapsKt__MapsKt.mapOf(pairArr));
                Iterator<InterfaceC515840K4t> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC515840K4t next = it.next();
                    IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                    Pair[] pairArr2 = new Pair[2];
                    pairArr2[0] = TuplesKt.to("opID", Long.valueOf(traceLog2.LIZ));
                    if (next != null) {
                        string = next.toString();
                    } else {
                        string = null;
                    }
                    pairArr2[1] = TuplesKt.to("callback", string);
                    IMLog2.LJIIJ(iMModuleTag2, "BaseSessionListLogic_insertOrUpdateSession run callback", MapsKt__MapsKt.mapOf(pairArr2));
                    if (next != null) {
                        next.insertOrUpdateSessionData(abstractC1860600yPP, updateConversationInfo, traceLog2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS82S1300000_12 aLambdaS82S1300000_12) {
        FaceImageCheckResult faceImageCheckResult;
        String title;
        String subtitle;
        String str;
        FaceImageCheckResult faceImageCheckResult2;
        if (!((IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3).f13386t) {
            QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), ((IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3).p);
            ((IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3).g = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("face check success cost = ");
            IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = (IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3;
            sb.append(iMRecognizeSenseEditComponent.g - iMRecognizeSenseEditComponent.f);
            IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb));
            Double occlusionRate = null;
            if (!((List) aLambdaS82S1300000_12.l2).isEmpty()) {
                Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2 = (IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3;
                RunnableC542570L9o runnableC542570L9o = iMRecognizeSenseEditComponent2.q;
                Number faceSplitTimeOutThreshold = iMRecognizeSenseEditComponent2.t0().getFaceSplitTimeOutThreshold();
                if (faceSplitTimeOutThreshold == null) {
                    faceSplitTimeOutThreshold = 20;
                }
                mainThreadHandler.postDelayed(runnableC542570L9o, faceSplitTimeOutThreshold.longValue() * 1000);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start split face hasTimeOut = ");
                sb2.append(((IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3).f13386t);
                IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb2));
                String splitFaceEffectId = ((IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3).t0().getSplitFaceEffectId();
                if (splitFaceEffectId == null) {
                    splitFaceEffectId = "";
                }
                C542590L9q.LIZ(splitFaceEffectId, new ALambdaS137S1100000_12((IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3, aLambdaS82S1300000_12.s0, 99));
            } else {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS82S1300000_12.l1, 0);
                if (orNull instanceof FaceImageCheckResult) {
                    faceImageCheckResult = (FaceImageCheckResult) orNull;
                } else {
                    faceImageCheckResult = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                if (faceImageCheckResult != null) {
                    title = faceImageCheckResult.getTitle();
                } else {
                    title = null;
                }
                sb3.append(title);
                sb3.append('\n');
                if (faceImageCheckResult != null) {
                    subtitle = faceImageCheckResult.getSubtitle();
                } else {
                    subtitle = null;
                }
                sb3.append(subtitle);
                String strRelease = StringBuilderCache.release(sb3);
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent3 = (IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3;
                C539340Kyn c539340Kyn = new C539340Kyn(false, 1, strRelease);
                iMRecognizeSenseEditComponent3.getClass();
                iMRecognizeSenseEditComponent3.A0(new ALambdaS57S0200100_12(iMRecognizeSenseEditComponent3, 0L, c539340Kyn, 2));
            }
            if (!((List) aLambdaS82S1300000_12.l2).isEmpty()) {
                str = "success";
            } else {
                str = "fail";
            }
            Object orNull2 = CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS82S1300000_12.l1, 0);
            if ((orNull2 instanceof FaceImageCheckResult) && (faceImageCheckResult2 = (FaceImageCheckResult) orNull2) != null) {
                occlusionRate = faceImageCheckResult2.getOcclusionRate();
            }
            IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent4 = (IMRecognizeSenseEditComponent) aLambdaS82S1300000_12.l3;
            IMRecognizeSenseLogger.LJFF("face_detect", "after_shoot", str, occlusionRate, null, null, Long.valueOf(iMRecognizeSenseEditComponent4.g - iMRecognizeSenseEditComponent4.f), 48);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S1300000_12(SessionListLogic sessionListLogic, SessionListLogic sessionListLogic2, TraceLog traceLog, List<? extends SessionInteract> list, String str) {
        super(0);
        this.$t = str;
        this.l3 = sessionListLogic;
        this.l2 = sessionListLogic2;
        this.l1 = traceLog;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S1300000_12(Function3 function3, Function3<? super String, ? super Boolean, ? super String, Unit> function32, InterfaceC2239111Cde interfaceC2239111Cde, JSONObject jSONObject, String str) {
        super(0);
        this.$t = str;
        this.l1 = function3;
        this.l3 = function32;
        this.l2 = interfaceC2239111Cde;
        this.s0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S1300000_12(Conversation conversation, TraceLog traceLog, String str, UpdateConversationInfo updateConversationInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = conversation;
        this.l3 = traceLog;
        this.s0 = str;
        this.l2 = updateConversationInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S1300000_12(LabelTabSessionListLogic labelTabSessionListLogic, LabelTabSessionListLogic labelTabSessionListLogic2, TraceLog traceLog, List<? extends SessionInteract> list, String str) {
        super(0);
        this.$t = str;
        this.l3 = labelTabSessionListLogic;
        this.l2 = labelTabSessionListLogic2;
        this.l1 = traceLog;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S1300000_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2, List<Integer> list, List<? extends CheckResult> list2, String str) {
        super(0);
        this.$t = str;
        this.l3 = iMRecognizeSenseEditComponent;
        this.l2 = iMRecognizeSenseEditComponent2;
        this.l1 = list;
        this.s0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S1300000_12(EditComposerModelParser editComposerModelParser, EditComposerModelParser editComposerModelParser2, String str, Intent intent, Continuation<? super Unit> continuation) {
        super(0);
        this.$t = continuation;
        this.l3 = editComposerModelParser;
        this.s0 = editComposerModelParser2;
        this.l2 = str;
        this.l1 = intent;
    }
}
