package kotlin.jvm.internal;

import X.C0GE0;
import X.C1BUH;
import X.C1F6H;
import X.C1FME;
import X.C1G3E;
import X.C1G3F;
import X.C1G3H;
import X.C1G3Y;
import X.C1G59;
import X.C2268221DjV;
import X.C2309601FLv;
import X.C2313031FZa;
import X.C2315271FdC;
import X.C2330191G3a;
import X.C319190CWk;
import X.C792860Uwj;
import X.InterfaceC21600519Yq;
import X.InterfaceC2326081Fud;
import android.os.SystemClock;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AIGCStickerResponse;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.JsEventSubscriberDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryWelcomeDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatCard;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS130S1200000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) {
        ?? path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        ((C2315271FdC) aLambdaS130S1200000_50.l2).LJFF.put(aLambdaS130S1200000_50.s0, path);
        ((Ref.ObjectRef) aLambdaS130S1200000_50.l1).element = path;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("page_name", aLambdaS130S1200000_50.s0);
        jSONObject.put("btm", ((BtmPageInstance) aLambdaS130S1200000_50.l1).getBtm());
        jSONObject.put("native_status", ((BtmPageLifecycle.State) aLambdaS130S1200000_50.l2).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IMLog iMLog = IMLog.LIZ;
        String str = aLambdaS130S1200000_50.s0;
        Function1 function1 = (Function1) aLambdaS130S1200000_50.l2;
        C1F6H c1f6h = (C1F6H) aLambdaS130S1200000_50.l1;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        function1.invoke(then.getService((Class) c1f6h.a));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name = ");
        sb.append(str);
        sb.append(", apiTime = ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        IMLog.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) {
        long jLongValue;
        long jLongValue2;
        C1G3F node = (C1G3F) obj;
        Intrinsics.checkNotNullParameter(node, "node");
        if (node instanceof C1G3E) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(node);
            sb.append(aLambdaS130S1200000_50.s0);
            sb.append("0->0");
            return StringBuilderCache.release(sb);
        }
        Long l = (Long) ((Map) aLambdaS130S1200000_50.l1).get(node);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = Long.MIN_VALUE;
        }
        C2330191G3a c2330191G3a = ((C1G3Y) aLambdaS130S1200000_50.l2).LIZJ;
        c2330191G3a.getClass();
        Long l2 = c2330191G3a.LIZIZ.get(node);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else if (node instanceof C1G3H) {
            jLongValue2 = 0;
        } else {
            jLongValue2 = Long.MAX_VALUE;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(node);
        sb2.append(aLambdaS130S1200000_50.s0);
        sb2.append(jLongValue);
        sb2.append("->");
        sb2.append(jLongValue + jLongValue2);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) {
        InterfaceC2326081Fud interfaceC2326081FudCopy;
        InterfaceC2326081Fud interfaceC2326081Fud = (InterfaceC2326081Fud) obj;
        if (interfaceC2326081Fud instanceof HistoryWelcomeDataItem) {
            HistoryWelcomeDataItem historyWelcomeDataItem = (HistoryWelcomeDataItem) interfaceC2326081Fud;
            interfaceC2326081FudCopy = historyWelcomeDataItem.copy(historyWelcomeDataItem.moduleType, historyWelcomeDataItem.leadingWord, aLambdaS130S1200000_50.s0, historyWelcomeDataItem.rawConfig, historyWelcomeDataItem.showAgreeGuide, historyWelcomeDataItem.id);
        } else {
            HistoryChatCard historyChatCardCopy = null;
            if (interfaceC2326081Fud instanceof HistoryReceiveCardDataItem) {
                HistoryReceiveCardDataItem historyReceiveCardDataItem = (HistoryReceiveCardDataItem) interfaceC2326081Fud;
                HistoryChatCard card = historyReceiveCardDataItem.getCard();
                if (card != null) {
                    historyChatCardCopy = card.copy(aLambdaS130S1200000_50.s0, card.cardType, card.searchId, card.leadingWord, card.leadingWordIndex, card.leadingWordType, card.moreCard, card.showInfo, card.feedbackTag, card.cardId);
                }
                interfaceC2326081FudCopy = historyReceiveCardDataItem.copy(historyChatCardCopy, historyReceiveCardDataItem.id);
            }
            return Unit.INSTANCE;
        }
        if (interfaceC2326081FudCopy != null) {
            ((JsEventSubscriberDelegate) aLambdaS130S1200000_50.l2).d.LIZJ(interfaceC2326081FudCopy, (String) ((Ref.ObjectRef) aLambdaS130S1200000_50.l1).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) throws JSONException {
        Map<String, Object> customData;
        C319190CWk c319190CWk = (C319190CWk) obj;
        ConcurrentHashSet<String> concurrentHashSet = C2309601FLv.LIZ;
        int i = 0;
        if (c319190CWk != null && !c319190CWk.LIZ) {
            i = 1;
        }
        String sceneId = ((C792860Uwj) aLambdaS130S1200000_50.l2).LIZ.LIZ;
        String triggerFrom = aLambdaS130S1200000_50.s0;
        C1FME trigger = (C1FME) aLambdaS130S1200000_50.l1;
        if (c319190CWk == null || (customData = c319190CWk.LIZIZ) == null) {
            customData = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(customData, "customData");
        JSONObject jSONObject = new JSONObject(customData);
        jSONObject.put("scene_id", sceneId);
        jSONObject.put("trigger", trigger.getName());
        jSONObject.put("trigger_from", triggerFrom);
        Boolean boolValueOf = null;
        ApmAgent.monitorStatusAndEvent("hpe_error_recover", i, jSONObject, null, null);
        C1BUH c1buh = C1BUH.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRecover result:");
        if (c319190CWk != null) {
            boolValueOf = Boolean.valueOf(c319190CWk.LIZ);
        }
        sb.append(boolValueOf);
        sb.append(". sceneId:");
        sb.append(((C792860Uwj) aLambdaS130S1200000_50.l2).LIZ.LIZ);
        sb.append(" from:");
        sb.append(aLambdaS130S1200000_50.s0);
        sb.append(", trigger:");
        sb.append(((C1FME) aLambdaS130S1200000_50.l1).getName());
        c1buh.LIZLLL("HPErrorHandler", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS130S1200000_50 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp r7 = (com.ss.android.ugc.aweme.tools.cutsamemv.model.CategoryResp) r7
            X.0Gry r2 = X.C433190Gry.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "query template success : resp = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ImuseTemplateEntranceService"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0, r1)
            int r0 = r7.getStatus_code()
            r3 = 0
            if (r0 == 0) goto L51
            java.lang.Object r2 = r6.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            if (r2 == 0) goto L39
            int r0 = r7.getStatus_code()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r7.getMessage()
            if (r0 != 0) goto L36
            java.lang.String r0 = "null"
        L36:
            r2.invoke(r1, r0)
        L39:
            java.lang.String r4 = r6.s0
            int r0 = r7.getStatus_code()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r7.getMessage()
            java.lang.String r0 = r7.getLogId()
            com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor.LJIILIIL(r4, r1, r3, r2, r0)
        L4e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L51:
            X.1FiH r0 = r7.LIZIZ()
            if (r0 == 0) goto La1
            X.14wD r0 = r0.LIZ()
            if (r0 == 0) goto La1
            java.util.List r0 = r0.LIZIZ()
            r4 = 1
            if (r0 == 0) goto La1
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La1
            X.1FiH r0 = r7.LIZIZ()
            if (r0 == 0) goto L4e
            X.14wD r0 = r0.LIZ()
            if (r0 == 0) goto L4e
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L4e
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.1FiF r1 = (X.C2318401FiF) r1
            if (r1 == 0) goto L4e
            java.lang.String r0 = r7.getLogId()
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r1 = X.C2318381FiD.LIZIZ(r1, r0, r4)
            if (r1 == 0) goto L4e
            java.lang.Object r0 = r6.l2
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.String r2 = r6.s0
            r0.invoke(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor.LJIILIIL(r2, r0, r4, r1, r0)
            goto L4e
        La1:
            X.1FiH r0 = r7.LIZIZ()
            if (r0 == 0) goto Led
            X.14wD r0 = r0.LIZ()
            if (r0 == 0) goto Led
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto Led
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0UbK r0 = (X.C779590UbK) r0
            if (r0 == 0) goto Led
            X.0UbL r0 = r0.LIZ()
            if (r0 == 0) goto Led
            int r5 = r0.LIZIZ()
            java.lang.String r4 = r0.LIZ()
            if (r4 != 0) goto Lcd
        Lcb:
            java.lang.String r4 = "filter"
        Lcd:
            java.lang.Object r2 = r6.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            if (r2 == 0) goto Lde
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = X.C2318451FiK.LIZ(r5)
            r2.invoke(r1, r0)
        Lde:
            java.lang.String r2 = r6.s0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = r7.getLogId()
            com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor.LJIILIIL(r2, r4, r3, r1, r0)
            goto L4e
        Led:
            r5 = 9999(0x270f, float:1.4012E-41)
            goto Lcb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS130S1200000_50.invoke$6(kotlin.jvm.internal.ALambdaS130S1200000_50, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS130S1200000_50 aLambdaS130S1200000_50, Object obj) {
        Integer status;
        AwemeDraftModel awemeDraftModelLJJIJ;
        AIGCStickerModel aigcStickerModel;
        Integer status2;
        AwemeDraftModel awemeDraftModelLJJIJ2;
        Integer status3;
        AwemeDraftModel awemeDraftModelLJJIJ3;
        AIGCStickerModel aigcStickerModel2;
        AwemeDraftModel awemeDraftModelLJJIJ4;
        AIGCStickerResponse aIGCStickerResponse = (AIGCStickerResponse) obj;
        if (aIGCStickerResponse != null) {
            String str = aLambdaS130S1200000_50.s0;
            AwemeDraft awemeDraft = (AwemeDraft) aLambdaS130S1200000_50.l2;
            Function1 function1 = (Function1) aLambdaS130S1200000_50.l1;
            AIGCStickerModel aigcStickerModel3 = null;
            if (aIGCStickerResponse.status_code == 0 && (status3 = aIGCStickerResponse.getStatus()) != null && status3.intValue() == 1) {
                C0GE0 c0ge0 = C0GE0.LIZIZ;
                C1G59.LJIILIIL(c0ge0, "query task download");
                AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
                if (Intrinsics.areEqual(C2268221DjV.LIZ().getAccountService().getCurrentUserID(), C2313031FZa.LIZLLL(str))) {
                    Video videoLJJLIIIJLJLI = aIGCStickerResponse.LJJLIIIJLJLI();
                    if (videoLJJLIIIJLJLI != null) {
                        AIGCStickerServiceImpl.LIZIZ(str, videoLJJLIIIJLJLI, true, function1);
                    }
                    InterfaceC21600519Yq aigcStickerMobService = aIGCStickerServiceImpl.getAigcStickerMobService();
                    if (awemeDraft != null && (awemeDraftModelLJJIJ4 = awemeDraft.LJJIJ()) != null) {
                        aigcStickerModel3 = awemeDraftModelLJJIJ4.getAigcStickerModel();
                    }
                    aigcStickerMobService.LIZJ(true, 1, aigcStickerModel3);
                } else {
                    C1G59.LJIILIIL(c0ge0, "query task success, but uid changed");
                    InterfaceC21600519Yq aigcStickerMobService2 = aIGCStickerServiceImpl.getAigcStickerMobService();
                    if (awemeDraft != null && (awemeDraftModelLJJIJ3 = awemeDraft.LJJIJ()) != null && (aigcStickerModel2 = awemeDraftModelLJJIJ3.getAigcStickerModel()) != null) {
                        aigcStickerModel2.setErrorCode(-100013);
                        aigcStickerModel2.setErrorMsg("query task success, but uid changed");
                        aigcStickerModel3 = aigcStickerModel2;
                    }
                    aigcStickerMobService2.LIZJ(false, 1, aigcStickerModel3);
                    function1.invoke(Boolean.FALSE);
                }
            } else if (aIGCStickerResponse.status_code == 0 && (status2 = aIGCStickerResponse.getStatus()) != null && status2.intValue() == 0) {
                C1G59.LJIILIIL(C0GE0.LIZIZ, "query task not complete");
                InterfaceC21600519Yq aigcStickerMobService3 = AIGCStickerServiceImpl.LIZ.getAigcStickerMobService();
                if (awemeDraft != null && (awemeDraftModelLJJIJ2 = awemeDraft.LJJIJ()) != null) {
                    aigcStickerModel3 = awemeDraftModelLJJIJ2.getAigcStickerModel();
                }
                aigcStickerMobService3.LIZJ(false, 0, aigcStickerModel3);
                function1.invoke(Boolean.FALSE);
            } else if (aIGCStickerResponse.status_code == 0 && (status = aIGCStickerResponse.getStatus()) != null && status.intValue() == 2) {
                C1G59.LJIILIIL(C0GE0.LIZIZ, "query task compile error");
                InterfaceC21600519Yq aigcStickerMobService4 = AIGCStickerServiceImpl.LIZ.getAigcStickerMobService();
                if (awemeDraft != null && (awemeDraftModelLJJIJ = awemeDraft.LJJIJ()) != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
                    aigcStickerModel.setErrorCode(Integer.valueOf(aIGCStickerResponse.error_code));
                    aigcStickerModel.setErrorMsg(aIGCStickerResponse.message);
                    aigcStickerModel3 = aigcStickerModel;
                }
                aigcStickerMobService4.LIZJ(false, 2, aigcStickerModel3);
                AIGCStickerServiceImpl.LIZJ(new AIGCStickerModel(str, -1, C2313031FZa.LIZIZ(str), null, null, Integer.valueOf(aIGCStickerResponse.status_code), aIGCStickerResponse.message, null, null, null, null, null));
                function1.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1200000_50(String str, String str2, AwemeDraft awemeDraft, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1200000_50(String str, String str2, JsEventSubscriberDelegate jsEventSubscriberDelegate, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = jsEventSubscriberDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1200000_50(BtmPageLifecycle.State state, String str, BtmPageInstance btmPageInstance, int i) {
        super(1);
        this.$t = i;
        this.l2 = state;
        this.s0 = str;
        this.l1 = btmPageInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1200000_50(C792860Uwj c792860Uwj, String str, C1FME c1fme, int i) {
        super(1);
        this.$t = i;
        this.l2 = c792860Uwj;
        this.s0 = str;
        this.l1 = c1fme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1200000_50(C2315271FdC c2315271FdC, C2315271FdC c2315271FdC2, String str, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = c2315271FdC;
        this.s0 = c2315271FdC2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1200000_50(String str, String str2, Function1<? super CLS, Unit> function1, C1F6H c1f6h) {
        super(1);
        this.$t = c1f6h;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1200000_50(Function2 function2, Function2<? super Integer, ? super String, Unit> function22, String str, Function1<? super NewMvItem, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = function2;
        this.s0 = function22;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S1200000_50(String str, String str2, Map<C1G3F<?, ?>, Long> map, C1G3Y c1g3y) {
        super(1);
        this.$t = c1g3y;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = map;
    }
}
