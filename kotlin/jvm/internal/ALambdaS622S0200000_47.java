package kotlin.jvm.internal;

import X.C1808990x4A;
import X.C1809000x4B;
import X.C1C05;
import X.C2218641Blj;
import X.C2227451Bzw;
import X.C2227481Bzz;
import X.InterfaceC2218821Bm1;
import X.InterfaceC2227461Bzx;
import X.InterfaceC2228671C4o;
import android.content.DialogInterface;
import com.bytedance.bdp.app.miniapp.se.security.censor.InfoCensorServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.cpapi.impl.handler.net.sse.CreateEventSourceTaskApiHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnPreloadVideoTaskChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.drawlevel.span.ReaderClickSpan;
import com.dragon.reader.lib.drawlevel.span.ReaderMarkingSpan;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.model.range.DragonIntRange;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.minigame.merge.miniapp.business.rank.RankListRequester;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.minigame.merge.miniapp.business.rank.RelationType;
import com.minigame.merge.miniapp.business.rank.ResultType;
import com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS622S0200000_47 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(RankServiceImpl rankServiceImpl, RankListDataCallback rankListDataCallback, int i) {
        super(2);
        this.$t = i;
        this.l1 = rankServiceImpl;
        this.l0 = rankListDataCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(InterfaceC2227461Bzx interfaceC2227461Bzx, InfoCensorServiceImpl infoCensorServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC2227461Bzx;
        this.l1 = infoCensorServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(AbsMarkingLine absMarkingLine, IDragonRenderArgs iDragonRenderArgs, int i) {
        super(2);
        this.$t = i;
        this.l1 = absMarkingLine;
        this.l0 = iDragonRenderArgs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C2218641Blj.LIZJ("0", (JSONObject) aLambdaS622S0200000_47.l0);
        InterfaceC2218821Bm1 interfaceC2218821Bm1 = (InterfaceC2218821Bm1) aLambdaS622S0200000_47.l1;
        if (interfaceC2218821Bm1 != null) {
            interfaceC2218821Bm1.LIZIZ();
        }
        dialog.dismiss();
        TranscodeDialog.LIZ.getClass();
        TranscodeDialog.LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        BdpLogger.i("RankService", "request /rank/get start, relationType:friend");
        return ((RankServiceImpl) aLambdaS622S0200000_47.l1).getNetRequester().LIZ(C1809000x4B.LIZ((C1809000x4B) aLambdaS622S0200000_47.l0, RelationType.FRIEND.getValue(), 0, 253));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Flow appendJoin = (Flow) obj;
        Intrinsics.checkNotNullParameter(appendJoin, "$this$appendJoin");
        BdpLogger.i("RankService", "request /rank/get start, relationType:all");
        return ((RankServiceImpl) aLambdaS622S0200000_47.l1).getNetRequester().LIZ(C1809000x4B.LIZ((C1809000x4B) aLambdaS622S0200000_47.l0, RelationType.ALL.getValue(), 0, 253));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        C1808990x4A c1808990x4A = (C1808990x4A) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (c1808990x4A != null) {
            RankServiceImpl rankServiceImpl = (RankServiceImpl) aLambdaS622S0200000_47.l1;
            RankListDataCallback rankListDataCallback = (RankListDataCallback) aLambdaS622S0200000_47.l0;
            BdpLogger.i("RankService", "request success, show rank list");
            rankServiceImpl.showRankDataDialog(c1808990x4A, rankListDataCallback);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        ((CpRequestServiceImpl) aLambdaS622S0200000_47.l1).asyncRequest((HttpRequestTask) aLambdaS622S0200000_47.l0, new HttpRequestCallback() { // from class: X.1C4l
            @Override // com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback
            public final void onRequestFinish(HttpRequestResult requestResult) {
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                puppetValueSuspendChain.resume(requestResult);
            }

            @Override // com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback
            public final void onRequestAbort(HttpRequestTask requestTask) {
                Intrinsics.checkNotNullParameter(requestTask, "requestTask");
                puppetValueSuspendChain.error(new CancelEvent("onRequestAbort"));
            }
        });
        return (HttpRequestResult) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(CpRequestServiceImpl cpRequestServiceImpl, HttpRequestTask httpRequestTask, int i) {
        super(2);
        this.$t = i;
        this.l1 = cpRequestServiceImpl;
        this.l0 = httpRequestTask;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        Exception exception = (Exception) obj2;
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof IllegalArgumentException) {
            i = 20000;
        } else {
            i = 21101;
        }
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS622S0200000_47.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreatePreloadVideoTaskApiHandler) aLambdaS622S0200000_47.l1).getCurrentApiRuntime();
        OnPreloadVideoTaskChangeApiInvokeParamBuilder onPreloadVideoTaskChangeApiInvokeParamBuilderCreate = OnPreloadVideoTaskChangeApiInvokeParamBuilder.create();
        onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.preloadId(Integer.valueOf(iIntValue));
        onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.state("fail");
        onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.errNo(Integer.valueOf(i));
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.errMsg(message);
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onPreloadVideoTaskChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create().preloadId(taskI…essage.orEmpty()).build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onPreloadVideoTaskChange", bdpCpApiInvokeParamBuild).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult netResult = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(netResult, "netResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /rank/set end, errNo:");
        sb.append(netResult.errInfo.errCode);
        sb.append(" errMsg:");
        sb.append(netResult.errInfo.msg);
        BdpLogger.i("RankService", StringBuilderCache.release(sb));
        RankListRequester netRequester = ((RankServiceImpl) aLambdaS622S0200000_47.l1).getNetRequester();
        int i = netResult.errInfo.errCode;
        netRequester.getClass();
        ResultType resultTypeLIZIZ = RankListRequester.LIZIZ(i);
        if (resultTypeLIZIZ == ResultType.SUCCESS) {
            ((RankListDataCallback) aLambdaS622S0200000_47.l0).onSuccess(null);
        } else {
            ((RankListDataCallback) aLambdaS622S0200000_47.l0).onFail(resultTypeLIZIZ, netResult.errInfo.msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler, ApiInvokeInfo apiInvokeInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = createEventSourceTaskApiHandler;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Set<Map.Entry<String, String>> setEntrySet;
        Object next;
        C2227481Bzz c2227481Bzz;
        long jLongValue;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        C1C05 c1c05 = (C1C05) param.data;
        String str = null;
        if (c1c05 != null && (c2227481Bzz = c1c05.LIZ) != null) {
            long j = c2227481Bzz.LIZIZ;
            if (j == 1) {
                InterfaceC2227461Bzx interfaceC2227461Bzx = (InterfaceC2227461Bzx) aLambdaS622S0200000_47.l0;
                List<String> list = c2227481Bzz.LJ;
                List<String> list2 = c2227481Bzz.LIZLLL;
                if (c1c05 != null) {
                    str = c1c05.LIZIZ;
                }
                interfaceC2227461Bzx.onSuccess(list, list2, str);
            } else if (j == 2) {
                InterfaceC2227461Bzx interfaceC2227461Bzx2 = (InterfaceC2227461Bzx) aLambdaS622S0200000_47.l0;
                if (c1c05 != null) {
                    str = c1c05.LIZIZ;
                }
                interfaceC2227461Bzx2.onFail(str);
            } else if (j == 0) {
                InfoCensorServiceImpl.Companion.getClass();
                C2227451Bzw.LIZ().put(c2227481Bzz.LIZ, (InterfaceC2227461Bzx) aLambdaS622S0200000_47.l0);
                InfoCensorServiceImpl infoCensorServiceImpl = (InfoCensorServiceImpl) aLambdaS622S0200000_47.l1;
                Long l = c2227481Bzz.LIZJ;
                if (l != null && l.longValue() > 0) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = PageSessionHandleDelay.DEFAULT;
                }
                infoCensorServiceImpl.loopGetCensorResult(jLongValue);
            } else if (j == 3) {
                InterfaceC2227461Bzx interfaceC2227461Bzx3 = (InterfaceC2227461Bzx) aLambdaS622S0200000_47.l0;
                if (c1c05 != null) {
                    str = c1c05.LIZIZ;
                }
                interfaceC2227461Bzx3.onCensorError(str);
            } else {
                InterfaceC2227461Bzx interfaceC2227461Bzx4 = (InterfaceC2227461Bzx) aLambdaS622S0200000_47.l0;
                if (c1c05 != null) {
                    str = c1c05.LIZIZ;
                }
                interfaceC2227461Bzx4.onFail(str);
            }
        } else {
            Map<String, String> map2 = param.headers;
            if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        String str2 = (String) ((Map.Entry) next).getKey();
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = str2.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase, "x-tt-logid")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    str = (String) entry.getValue();
                }
            }
            ((InterfaceC2227461Bzx) aLambdaS622S0200000_47.l0).onServerError(param.errInfo, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        DragonIntRange dragonIntRange = (DragonIntRange) obj;
        Integer start = dragonIntRange.getLower();
        Integer end = dragonIntRange.getUpper();
        Set setEntrySet = ((HashMap) obj2).entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "customStyleMap.entries");
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : setEntrySet) {
            if (ReaderClickSpan.class.isAssignableFrom((Class) ((Map.Entry) obj3).getKey())) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value != null) {
                arrayList2.add(value);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.drawlevel.span.ReaderClickSpan");
            }
        }
        if (!arrayList2.isEmpty()) {
            AbsMarkingLine absMarkingLine = (AbsMarkingLine) aLambdaS622S0200000_47.l1;
            IDragonRenderArgs iDragonRenderArgs = (IDragonRenderArgs) aLambdaS622S0200000_47.l0;
            Intrinsics.checkExpressionValueIsNotNull(start, "start");
            int iIntValue = start.intValue();
            Intrinsics.checkExpressionValueIsNotNull(end, "end");
            absMarkingLine.drawMarkingLine(iDragonRenderArgs, arrayList2, iIntValue, end.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        DragonIntRange dragonIntRange = (DragonIntRange) obj;
        Integer start = dragonIntRange.getLower();
        Integer end = dragonIntRange.getUpper();
        Set setEntrySet = ((HashMap) obj2).entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "customStyleMap.entries");
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : setEntrySet) {
            if (ReaderMarkingSpan.class.isAssignableFrom((Class) ((Map.Entry) obj3).getKey())) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value != null) {
                arrayList2.add(value);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.drawlevel.span.ReaderMarkingSpan");
            }
        }
        if (!arrayList2.isEmpty()) {
            AbsMarkingLine absMarkingLine = (AbsMarkingLine) aLambdaS622S0200000_47.l1;
            IDragonRenderArgs iDragonRenderArgs = (IDragonRenderArgs) aLambdaS622S0200000_47.l0;
            Intrinsics.checkExpressionValueIsNotNull(start, "start");
            int iIntValue = start.intValue();
            Intrinsics.checkExpressionValueIsNotNull(end, "end");
            absMarkingLine.drawMarkingBackground(iDragonRenderArgs, arrayList2, iIntValue, end.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(ApiInvokeInfo apiInvokeInfo, CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createPreloadVideoTaskApiHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1C4m] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.1C3n, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService$ForeBackgroundListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1GHa] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS622S0200000_47 aLambdaS622S0200000_47, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        HttpRequestResult result = (HttpRequestResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        final CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler = (CreateEventSourceTaskApiHandler) aLambdaS622S0200000_47.l1;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS622S0200000_47.l0;
        createEventSourceTaskApiHandler.getClass();
        if (!result.success || result.body == null) {
            CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler, apiInvokeInfo, "error", null, null, null, null, Integer.valueOf(result.statusCode), Integer.valueOf(result.errCode), result.errType, result.message, 60);
        } else {
            final InputStream inputStream = result.body;
            Intrinsics.checkNotNull(inputStream);
            final ?? r0 = new InterfaceC2228671C4o() { // from class: X.1C4m
                @Override // X.InterfaceC2228671C4o
                public void onEvent(String str, String str2, Long l, String data) {
                    String string;
                    Intrinsics.checkNotNullParameter(data, "data");
                    CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler2 = createEventSourceTaskApiHandler;
                    ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                    if (l != null) {
                        string = l.toString();
                    } else {
                        string = null;
                    }
                    CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler2, apiInvokeInfo2, "event", str, string, str2, data, null, null, null, null, 960);
                }
            };
            ?? r3 = new Object(inputStream, r0) { // from class: X.1GHa
                public static final Options LJ;
                public static final ByteString LJFF;
                public final InputStream LIZ;
                public final InterfaceC2228671C4o LIZIZ;
                public final BufferedSource LIZJ;
                public String LIZLLL;

                static {
                    Options.Companion companion = Options.Companion;
                    ByteString.Companion companion2 = ByteString.Companion;
                    LJ = companion.of(companion2.encodeUtf8("\r\n"), companion2.encodeUtf8("\r"), companion2.encodeUtf8("\n"), companion2.encodeUtf8("data: "), companion2.encodeUtf8("data:"), companion2.encodeUtf8("data\r\n"), companion2.encodeUtf8("data\r"), companion2.encodeUtf8("data\n"), companion2.encodeUtf8("id: "), companion2.encodeUtf8("id:"), companion2.encodeUtf8("id\r\n"), companion2.encodeUtf8("id\r"), companion2.encodeUtf8("id\n"), companion2.encodeUtf8("event: "), companion2.encodeUtf8("event:"), companion2.encodeUtf8("event\r\n"), companion2.encodeUtf8("event\r"), companion2.encodeUtf8("event\n"), companion2.encodeUtf8("retry: "), companion2.encodeUtf8("retry:"));
                    LJFF = companion2.encodeUtf8("\r\n");
                }

                /* JADX WARN: Code restructure failed: missing block: B:59:0x00d8, code lost:
                
                    throw new java.lang.AssertionError();
                 */
                /* JADX WARN: Removed duplicated region for block: B:82:0x00ae A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:84:0x009c A[SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ() throws java.io.EOFException {
                    /*
                        Method dump skipped, instructions count: 217
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2333831GHa.LIZ():boolean");
                }

                {
                    Intrinsics.checkNotNullParameter(inputStream, "inputStream");
                    Intrinsics.checkNotNullParameter(r0, "callback");
                    this.LIZ = inputStream;
                    this.LIZIZ = r0;
                    this.LIZJ = Okio.buffer(Okio.source(inputStream));
                }
            };
            try {
                CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler, apiInvokeInfo, "open", null, null, null, null, null, null, null, null, 1020);
                ?? r2 = new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.1C3n
                    @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                    public final void onBackgroundOverLimitTime() {
                        List<String> listOptListString;
                        CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler2 = createEventSourceTaskApiHandler;
                        createEventSourceTaskApiHandler2.getClass();
                        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_TTREQUEST_CONFIG});
                        if (settings != null && (listOptListString = MiniAppSettingsHelper.optListString(settings, "disable_sse_interrupt_list")) != null) {
                            String appId = createEventSourceTaskApiHandler2.LIZ.getAppInfo().getAppId();
                            if (appId == null) {
                                appId = "";
                            }
                            if (listOptListString.contains(appId)) {
                                BdpLogger.i(createEventSourceTaskApiHandler.LIZIZ, "DisableSSEInterrupt = true, not interrupt when background over Limit Time");
                                return;
                            }
                        }
                        BdpTask.TaskType taskType = BdpTask.TaskType.IO;
                        final CreateEventSourceTaskApiHandler createEventSourceTaskApiHandler3 = createEventSourceTaskApiHandler;
                        final ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                        BdpPool.execute(taskType, new Runnable() { // from class: X.1C3m
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                HttpRequestTask httpRequestTask = CreateEventSourceTaskApiHandler.LJ.get(Integer.valueOf(createEventSourceTaskApiHandler3.LIZJ));
                                if (httpRequestTask != null) {
                                    CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler3, apiInvokeInfo2, "error", null, null, null, null, 10501, 94, "U", "App in Background", 60);
                                    httpRequestTask.cancel();
                                }
                            }
                        });
                    }
                };
                createEventSourceTaskApiHandler.LIZLLL = r2;
                ((ForeBackgroundService) createEventSourceTaskApiHandler.LIZ.getService(ForeBackgroundService.class)).registerForeBackgroundListener(r2);
                do {
                } while (r3.LIZ());
                CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler, apiInvokeInfo, "close", null, null, null, null, null, null, null, null, 1020);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.ne.sse.cre14", "prres", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e(createEventSourceTaskApiHandler.LIZIZ, th);
                if (!Intrinsics.areEqual(th.getClass().getCanonicalName(), "com.ttnet.org.chromium.net.urlconnection.TTRequestCanceledException") && !Intrinsics.areEqual(th.getClass().getCanonicalName(), "okhttp3.internal.http2.StreamResetException")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("streaming error, ");
                    sb.append(th.getMessage());
                    CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler, apiInvokeInfo, "error", null, null, null, null, 21104, 30, "D", StringBuilderCache.release(sb), 60);
                } else {
                    CreateEventSourceTaskApiHandler.LIZIZ(createEventSourceTaskApiHandler, apiInvokeInfo, "close", null, null, null, null, null, null, null, null, 1020);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(JSONObject jSONObject, InterfaceC2218821Bm1 interfaceC2218821Bm1, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
        this.l1 = interfaceC2218821Bm1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS622S0200000_47(RankServiceImpl rankServiceImpl, C1809000x4B c1809000x4B, int i) {
        super(2);
        this.$t = i;
        this.l1 = rankServiceImpl;
        this.l0 = c1809000x4B;
    }
}
