package kotlin.jvm.internal;

import X.C0JUK;
import X.C0JUL;
import X.C475020IdF;
import X.C497050JUm;
import X.C497060JUn;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.media.BdpChooseMediaCallback;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.cpapi.impl.helper.HandleMediaApiHelper;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.webcomponent.WebComponentService;
import com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider;
import com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.view.webcore.scroller.WebViewScroller;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS187S0400000_11;
import kotlin.jvm.internal.ALambdaS82S0301000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS104S0201000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(int i, WebComponentService webComponentService, WebViewManager.IRender iRender, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = webComponentService;
        this.l0 = iRender;
    }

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        new MiniAppFileDao((Context) aLambdaS104S0201000_11.l0, (MiniAppMetaInfo) aLambdaS104S0201000_11.l1).LJ(new ALambdaS26S0001000_11(aLambdaS104S0201000_11.i2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        ((InnerLiveCastIpcProvider) aLambdaS104S0201000_11.l0).setFramePerSecond(((ProducerProcessFrameReader) aLambdaS104S0201000_11.l1).getAppId(), aLambdaS104S0201000_11.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        int iLongValue;
        C497060JUn c497060JUn = (C497060JUn) aLambdaS104S0201000_11.l1;
        Long l = ((C497050JUm) aLambdaS104S0201000_11.l0).LIZ;
        if (l != null) {
            iLongValue = (int) l.longValue();
        } else {
            iLongValue = 60;
        }
        c497060JUn.LIZIZ = iLongValue;
        C497060JUn c497060JUn2 = (C497060JUn) aLambdaS104S0201000_11.l1;
        if (c497060JUn2.LIZIZ <= 0) {
            c497060JUn2.LIZIZ = 60;
        }
        VideoService videoService = (VideoService) c497060JUn2.LIZ.getService(VideoService.class);
        int i = aLambdaS104S0201000_11.i2;
        final C497060JUn c497060JUn3 = (C497060JUn) aLambdaS104S0201000_11.l1;
        videoService.chooseVideo(i, c497060JUn3.LIZIZ, new VideoService.ResultCallback<List<? extends String>>() { // from class: X.0JUl
            @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService.ResultCallback
            public final void onSucceed(List<? extends String> list) {
                final List<? extends String> result = list;
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.isEmpty()) {
                    final C497060JUn c497060JUn4 = c497060JUn3;
                    BdpPool.postLogic(new Runnable() { // from class: X.0JUi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C497060JUn c497060JUn5 = c497060JUn4;
                            String str = result.get(0);
                            c497060JUn5.getClass();
                            if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                PathService pathService = (PathService) c497060JUn5.LIZ.getService(PathService.class);
                                C497070JUo c497070JUo = new C497070JUo();
                                HandleMediaApiHelper.Companion companion = HandleMediaApiHelper.Companion;
                                File currentContextTempDir = pathService.getCurrentContextTempDir();
                                ALambdaS187S0400000_11 aLambdaS187S0400000_11 = new ALambdaS187S0400000_11(c497070JUo, pathService, c497060JUn5, booleanRef, 0);
                                companion.getClass();
                                HandleMediaApiHelper.Companion.LIZLLL(str, currentContextTempDir, aLambdaS187S0400000_11);
                                if (booleanRef.element) {
                                    c497060JUn5.callbackData(ApiCallbackData.Builder.createFail(c497060JUn5.getApiName(), "over the max duration", 21101, 1, "D").build());
                                    return;
                                } else {
                                    c497060JUn5.callbackOk(c497070JUo.LIZ);
                                    return;
                                }
                            }
                            c497060JUn5.callbackCancel();
                        }
                    });
                } else {
                    onFailed(3, "No valid result");
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.media.VideoService.ResultCallback
            public final void onFailed(int i2, String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                if (i2 != 3) {
                    if (i2 != 7) {
                        if (i2 != 10) {
                            C497060JUn c497060JUn4 = c497060JUn3;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cause: ");
                            sb.append(i2);
                            sb.append(", errMsg: ");
                            sb.append(extraMsg);
                            c497060JUn4.callbackInternalError(StringBuilderCache.release(sb));
                            return;
                        }
                        c497060JUn3.callbackSystemAuthDeny();
                        return;
                    }
                    c497060JUn3.callbackFailCancel();
                    return;
                }
                c497060JUn3.callbackInternalError(extraMsg);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        IDouyinInfoInterface iDouyinInfoInterface = (IDouyinInfoInterface) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(IDouyinInfoInterface.class);
        String appId = ((MoreMenuHelperService) aLambdaS104S0201000_11.l1).getAppContext().getAppInfo().getAppId();
        int i = aLambdaS104S0201000_11.i2;
        final Function1 function1 = (Function1) aLambdaS104S0201000_11.l0;
        final MoreMenuHelperService moreMenuHelperService = (MoreMenuHelperService) aLambdaS104S0201000_11.l1;
        iDouyinInfoInterface.getAwemeFriendsList(appId, i, new IpcBaseCallback<String>() { // from class: com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService$loadFriendsData$1$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i2, String str, String str2) {
                if (str2 != null) {
                    MoreMenuHelperService moreMenuHelperService2 = moreMenuHelperService;
                    Function1<JSONArray, Unit> function12 = function1;
                    try {
                        JSONArray jSONArray = new JSONArray(str2);
                        if (jSONArray.length() != 0) {
                            function12.invoke(jSONArray);
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.MoreMenuHelperService$loadFriendsData$1$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e(moreMenuHelperService2.mTag, "im json parser error");
                    }
                    function12.invoke(null);
                    return;
                }
                function1.invoke(null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        int totalOffset;
        WebViewScroller scroller;
        int iConvertRxToPx = NativeDimenUtil.convertRxToPx(aLambdaS104S0201000_11.i2);
        WebComponentService webComponentService = (WebComponentService) aLambdaS104S0201000_11.l1;
        int realKeyboardHeight = webComponentService.getRealKeyboardHeight(webComponentService.keyBoardHeightService.getKeyboardHeight());
        if (iConvertRxToPx < realKeyboardHeight) {
            WebViewManager.IRender iRender = (WebViewManager.IRender) aLambdaS104S0201000_11.l0;
            if (iRender != null && (scroller = iRender.getScroller()) != null) {
                totalOffset = scroller.getTotalOffset();
            } else {
                totalOffset = 0;
            }
            WebViewManager.IRender iRender2 = (WebViewManager.IRender) aLambdaS104S0201000_11.l0;
            if (iRender2 != null) {
                iRender2.smoothOffsetTopAndBottom((iConvertRxToPx - realKeyboardHeight) - totalOffset);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        if (aLambdaS104S0201000_11.i2 == 1) {
            GameLiveServiceV2Impl gameLiveServiceV2Impl = (GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1;
            if (!gameLiveServiceV2Impl.hasGuidePanelShown) {
                gameLiveServiceV2Impl.registerGameLiveGuidePanelCloseEvent();
                ((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).registerGameLiveGuidePanelStartEvent();
                ((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).curGuideFrom = aLambdaS104S0201000_11.i2;
                RouterService routerService = (RouterService) ((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).getAppContext().getService(RouterService.class);
                Uri uri = Uri.parse(((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).getGameLiveGuidePanelLynxUrl(aLambdaS104S0201000_11.i2));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(getGameLiveGuidePanelLynxUrl(guideFrom))");
                RouterService.OpenSchemaEntity openSchemaEntity = new RouterService.OpenSchemaEntity(uri, true, false, false, true, true, LivePhotoEditExperiments.DEFAULT);
                final GameLiveServiceV2Impl gameLiveServiceV2Impl2 = (GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1;
                final Function1 function1 = (Function1) aLambdaS104S0201000_11.l0;
                final int i = aLambdaS104S0201000_11.i2;
                routerService.openSchema(openSchemaEntity, new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izk
                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onSuccess() {
                        BdpLogger.d("GameLiveServiceV2Impl", "open GameLiveGuidePanel onSuccess");
                        gameLiveServiceV2Impl2.isGuidePanelShowing = true;
                        gameLiveServiceV2Impl2.hasGuidePanelShown = true;
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(0);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        BdpLogger.d("GameLiveServiceV2Impl", "open GameLiveGuidePanel onCommonError");
                        if (i == 1) {
                            gameLiveServiceV2Impl2.clearDailyFirstStart();
                        }
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(5);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                    public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("open GameLiveGuidePanel onBusinessError ");
                        sb.append(failType);
                        BdpLogger.d("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
                        if (i == 1) {
                            gameLiveServiceV2Impl2.clearDailyFirstStart();
                        }
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(5);
                        }
                    }
                });
            }
        } else {
            ((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).registerGameLiveGuidePanelStartEvent();
            ((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).curGuideFrom = aLambdaS104S0201000_11.i2;
            RouterService routerService2 = (RouterService) ((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).getAppContext().getService(RouterService.class);
            Uri uri2 = Uri.parse(((GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1).getGameLiveGuidePanelLynxUrl(aLambdaS104S0201000_11.i2));
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(getGameLiveGuidePanelLynxUrl(guideFrom))");
            RouterService.OpenSchemaEntity openSchemaEntity2 = new RouterService.OpenSchemaEntity(uri2, true, false, false, true, true, LivePhotoEditExperiments.DEFAULT);
            final GameLiveServiceV2Impl gameLiveServiceV2Impl22 = (GameLiveServiceV2Impl) aLambdaS104S0201000_11.l1;
            final Function1 function12 = (Function1) aLambdaS104S0201000_11.l0;
            final int i2 = aLambdaS104S0201000_11.i2;
            routerService2.openSchema(openSchemaEntity2, new ExtendOperateListener<OpenSchemaError>() { // from class: X.0Izk
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onSuccess() {
                    BdpLogger.d("GameLiveServiceV2Impl", "open GameLiveGuidePanel onSuccess");
                    gameLiveServiceV2Impl22.isGuidePanelShowing = true;
                    gameLiveServiceV2Impl22.hasGuidePanelShown = true;
                    Function1<Integer, Unit> function122 = function12;
                    if (function122 != null) {
                        function122.invoke(0);
                    }
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onCommonError(ExtendOperateResult<OpenSchemaError> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    BdpLogger.d("GameLiveServiceV2Impl", "open GameLiveGuidePanel onCommonError");
                    if (i2 == 1) {
                        gameLiveServiceV2Impl22.clearDailyFirstStart();
                    }
                    Function1<Integer, Unit> function122 = function12;
                    if (function122 != null) {
                        function122.invoke(5);
                    }
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener
                public final void onBusinessError(Enum failType, ExtendOperateResult operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open GameLiveGuidePanel onBusinessError ");
                    sb.append(failType);
                    BdpLogger.d("GameLiveServiceV2Impl", StringBuilderCache.release(sb));
                    if (i2 == 1) {
                        gameLiveServiceV2Impl22.clearDailyFirstStart();
                    }
                    Function1<Integer, Unit> function122 = function12;
                    if (function122 != null) {
                        function122.invoke(5);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS104S0201000_11 aLambdaS104S0201000_11) throws JSONException {
        URL url = new URL(((BdpRequest) aLambdaS104S0201000_11.l0).getUrl());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(url.getProtocol());
        sb.append("://");
        sb.append(url.getHost());
        sb.append(url.getPath());
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phase", "request");
        JSONObject jSONObject2 = new JSONObject();
        BdpRequest bdpRequest = (BdpRequest) aLambdaS104S0201000_11.l0;
        jSONObject2.put("method", bdpRequest.getMethod());
        String query = url.getQuery();
        if (query == null) {
            query = "";
        }
        jSONObject2.put("query", query);
        jSONObject2.put("header", bdpRequest.getHeaders());
        jSONObject.put("data", jSONObject2);
        ArrayList arrayList = new ArrayList();
        int i = aLambdaS104S0201000_11.i2;
        arrayList.add(TuplesKt.to("type", "network"));
        arrayList.add(TuplesKt.to("env", "logic"));
        arrayList.add(TuplesKt.to("name", strRelease));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("native-");
        sb2.append(i);
        arrayList.add(TuplesKt.to("logId", StringBuilderCache.release(sb2)));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS104S0201000_11.l1).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, "info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS104S0201000_11 aLambdaS104S0201000_11) {
        int i;
        final boolean z;
        boolean z2;
        boolean z3;
        int iLongValue;
        int iCoerceAtMost;
        boolean z4;
        int i2;
        HandleMediaApiHelper.Companion companion = HandleMediaApiHelper.Companion;
        Integer num = ((C0JUL) aLambdaS104S0201000_11.l0).LIZ;
        int i3 = 9;
        if (num == null) {
            num = 9;
        }
        int iIntValue = num.intValue();
        companion.getClass();
        if (iIntValue > 0) {
            i3 = 20;
            if (iIntValue <= 20) {
                i3 = iIntValue;
            }
        }
        JSONArray jSONArray = ((C0JUL) aLambdaS104S0201000_11.l0).LIZIZ;
        if (jSONArray != null && jSONArray.length() == 1 && ((C0JUL) aLambdaS104S0201000_11.l0).LIZIZ.get(0).equals("image")) {
            i = 100;
        } else {
            JSONArray jSONArray2 = ((C0JUL) aLambdaS104S0201000_11.l0).LIZIZ;
            if (jSONArray2 != null && jSONArray2.length() == 1 && ((C0JUL) aLambdaS104S0201000_11.l0).LIZIZ.get(0).equals(UGCMonitor.TYPE_VIDEO)) {
                i = 102;
            } else {
                i = 101;
            }
        }
        JSONArray jSONArray3 = ((C0JUL) aLambdaS104S0201000_11.l0).LJ;
        if (jSONArray3 != null && jSONArray3.length() == 1 && jSONArray3.get(0).equals("original")) {
            z = true;
        } else {
            z = false;
        }
        int i4 = aLambdaS104S0201000_11.i2;
        if ((i4 & 2) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i4 & 1) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        Long l = ((C0JUL) aLambdaS104S0201000_11.l0).LIZLLL;
        if (l != null) {
            iLongValue = (int) l.longValue();
        } else {
            iLongValue = 10;
        }
        intRef.element = iLongValue;
        if (z2 && !z3) {
            iCoerceAtMost = UserPublishActiveness.INVALID_VALUE;
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(iLongValue, 3), 60);
        }
        intRef.element = iCoerceAtMost;
        final C0JUK c0juk = (C0JUK) aLambdaS104S0201000_11.l1;
        int i5 = aLambdaS104S0201000_11.i2;
        BdpChooseMediaCallback bdpChooseMediaCallback = new BdpChooseMediaCallback() { // from class: X.0JUO
            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public final void onCancel() {
                c0juk.callbackFailCancel();
            }

            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public final void onSuccess(List<BdpMediaEntity> list) {
                final boolean z5;
                if (list != null && (!list.isEmpty())) {
                    final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((BdpMediaEntity) it.next()).path);
                    }
                    BdpMediaEntity bdpMediaEntity = (BdpMediaEntity) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    if (bdpMediaEntity != null && bdpMediaEntity.b == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    final C0JUK c0juk2 = c0juk;
                    final Ref.IntRef intRef2 = intRef;
                    final boolean z6 = z;
                    BdpPool.postLogic(new Runnable() { // from class: X.0JUN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            C0JUK c0juk3 = c0juk2;
                            boolean z7 = z5;
                            List<String> list2 = arrayList;
                            int i6 = intRef2.element;
                            boolean z8 = z6;
                            c0juk3.getClass();
                            JSONArray jSONArray4 = new JSONArray();
                            PathService pathService = (PathService) c0juk3.LIZ.getService(PathService.class);
                            File currentContextTempDir = pathService.getCurrentContextTempDir();
                            for (String str : list2) {
                                File file = new File(str);
                                if (!file.exists()) {
                                    if (DebugUtil.DEBUGLOG) {
                                        String str2 = c0juk3.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("mediaFile is not exists ");
                                        sb.append(str);
                                        BdpLogger.d(str2, StringBuilderCache.release(sb));
                                    }
                                } else {
                                    JSONObject jSONObject = new JSONObject();
                                    if (DebugUtil.DEBUGLOG) {
                                        BdpLogger.d(c0juk3.LIZIZ, "mediaPath ", str);
                                    }
                                    HandleMediaApiHelper.Companion.getClass();
                                    String strLIZ = HandleMediaApiHelper.Companion.LIZ(str);
                                    if (DebugUtil.DEBUGLOG) {
                                        BdpLogger.d(c0juk3.LIZIZ, "fileType ", strLIZ);
                                    }
                                    List<String> list3 = c0juk3.LIZJ;
                                    Locale ROOT = Locale.ROOT;
                                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                    String lowerCase = strLIZ.toLowerCase(ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    if (list3.contains(lowerCase)) {
                                        BdpAppContext context = c0juk3.LIZ;
                                        Intrinsics.checkNotNullExpressionValue(context, "context");
                                        File fileLIZIZ = HandleMediaApiHelper.Companion.LIZIZ(context, file, currentContextTempDir, z8);
                                        String path = fileLIZIZ.getPath();
                                        Intrinsics.checkNotNullExpressionValue(path, "toFile.path");
                                        jSONObject.put("tempFilePath", pathService.toSchemePath(path));
                                        long fileSize = IOUtils.getFileSize(fileLIZIZ);
                                        if (fileSize == 0) {
                                            String str3 = c0juk3.LIZIZ;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Size = 0, mediaPath = ");
                                            sb2.append(str);
                                            sb2.append(", fileType = ");
                                            sb2.append(strLIZ);
                                            BdpLogger.w(str3, StringBuilderCache.release(sb2));
                                        }
                                        jSONObject.put("size", fileSize);
                                        jSONObject.put("mediaType", "image");
                                    } else {
                                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                        i6 = i6;
                                        HandleMediaApiHelper.Companion.LIZLLL(str, currentContextTempDir, new ALambdaS82S0301000_11(jSONObject, pathService, i6, booleanRef, 1));
                                        if (booleanRef.element && z7) {
                                            c0juk3.callbackData(ApiCallbackData.Builder.createFail(c0juk3.getApiName(), "over the max duration", 21101, 1, "D").build());
                                            BdpLogger.e(c0juk3.LIZIZ, "exceed max duration durationTime");
                                            return;
                                        }
                                    }
                                    if (jSONObject.has("tempFilePath")) {
                                        jSONArray4.put(jSONObject);
                                    }
                                }
                            }
                            if (jSONArray4.length() <= 0) {
                                c0juk3.callbackInternalError("no supported media files chosen");
                                return;
                            }
                            C0JUM c0jum = new C0JUM();
                            c0jum.LIZ.put("tempFiles", jSONArray4);
                            c0juk3.callbackOk(c0jum.LIZ);
                        }
                    });
                    return;
                }
                c0juk.callbackFailCancel();
            }

            @Override // com.bytedance.bdp.appbase.media.BdpChooseMediaCallback
            public final void onFail(Integer num2, String str) {
                int iIntValue2 = num2.intValue();
                if (iIntValue2 == 10) {
                    c0juk.callbackSystemAuthDeny();
                    return;
                }
                C0JUK c0juk2 = c0juk;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Choose failed, errType: ");
                sb.append(iIntValue2);
                sb.append(", errMsg: ");
                sb.append(str);
                c0juk2.callbackInternalError(StringBuilderCache.release(sb));
            }
        };
        Activity currentActivity = c0juk.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            bdpChooseMediaCallback.onFail(3, "Can't get current activity.");
        } else {
            if ((i5 & 2) > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i5 & 1) > 0) {
                switch (i) {
                    case 100:
                        if (z4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(currentActivity, i, i3, iCoerceAtMost, z4, true, null, bdpChooseMediaCallback));
                            break;
                        } else {
                            ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openImageCapture(currentActivity, bdpChooseMediaCallback);
                            break;
                        }
                    case 101:
                        if (z4) {
                            i2 = 101;
                        } else {
                            i2 = 103;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(currentActivity, i2, i3, iCoerceAtMost, z4, true, null, bdpChooseMediaCallback));
                        break;
                    default:
                        if (z4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseMediaMenuDialog(currentActivity, i, i3, iCoerceAtMost, z4, true, null, bdpChooseMediaCallback));
                            break;
                        } else {
                            ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).openVideoCapture(currentActivity, iCoerceAtMost, bdpChooseMediaCallback);
                            break;
                        }
                }
            } else if (z4) {
                BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder();
                builder.setSelectMaxCount(i3);
                builder.setMaxDuration(iCoerceAtMost);
                builder.setPickMediaType(i);
                ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).startMediaPickActivity(currentActivity, builder.build(), bdpChooseMediaCallback);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS104S0201000_11 r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS104S0201000_11.invoke$5(kotlin.jvm.internal.ALambdaS104S0201000_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(C0JUL c0jul, int i, C0JUK c0juk, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c0jul;
        this.i2 = i;
        this.l1 = c0juk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(InnerLiveCastIpcProvider innerLiveCastIpcProvider, ProducerProcessFrameReader producerProcessFrameReader, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = innerLiveCastIpcProvider;
        this.l1 = producerProcessFrameReader;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(BdpRequest bdpRequest, RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = bdpRequest;
        this.l1 = runtimeContextLogServiceImpl;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(BdpAppContext bdpAppContext, int i, C475020IdF c475020IdF, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = bdpAppContext;
        this.i2 = i;
        this.l1 = c475020IdF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(Context context, MiniAppMetaInfo miniAppMetaInfo, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = context;
        this.l1 = miniAppMetaInfo;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0201000_11(MoreMenuHelperService moreMenuHelperService, MoreMenuHelperService moreMenuHelperService2, int i, Function1<? super JSONArray, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = moreMenuHelperService;
        this.i2 = moreMenuHelperService2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS104S0201000_11(C497060JUn c497060JUn, C497050JUm c497050JUm, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c497060JUn;
        this.l0 = c497050JUm;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS104S0201000_11(int i, int i2, GameLiveServiceV2Impl gameLiveServiceV2Impl, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = gameLiveServiceV2Impl;
    }
}
