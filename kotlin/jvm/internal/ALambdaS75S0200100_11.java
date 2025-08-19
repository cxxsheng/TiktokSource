package kotlin.jvm.internal;

import X.C459600HtT;
import X.C473820IbJ;
import X.C473920IbT;
import X.C474490IcO;
import X.C474520IcR;
import X.C474830Icw;
import X.C474850Icy;
import X.C477680IhX;
import X.C477710Iha;
import X.C479080Ijn;
import X.C479090Ijo;
import X.C479100Ijp;
import X.C479320IkB;
import X.C488380Iyn;
import android.app.Application;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService;
import com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener;
import com.bytedance.bdp.app.interactgame.util.InteractBlankDetector;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsShareRequest;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.ShareMessageObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.ShareMessageParams;
import com.bytedance.minigame.webglgame.config.StarkWebGLConfig;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.service.AbsImageXRequester;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.option.share.ShareInfoModel;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS75S0200100_11 extends Lambda implements Function2 {
    public final int $t;
    public long j2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) throws BlankViewUtil.StopEvent {
        Flow join = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        ((BlankViewUtil.DetectResult) aLambdaS75S0200100_11.l1).setScreenshotDuration(SystemClock.elapsedRealtime() - aLambdaS75S0200100_11.j2);
        if (bitmap != null) {
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS75S0200100_11.l0;
            Lazy lazy = InteractBlankDetector.LIZ;
            return BlankViewUtil.detectBlankView(bdpAppContext, bitmap, (BlankViewUtil.DetectorConfig) InteractBlankDetector.LIZ.getValue(), (BlankViewUtil.DetectResult) aLambdaS75S0200100_11.l1, null);
        }
        BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) aLambdaS75S0200100_11.l1;
        detectResult.setErrMsg("get sonicView snapshot fail");
        throw new BlankViewUtil.StopEvent(detectResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C477680IhX c477680IhX = RegulusManager.LIZ;
        RegulusManager.Timing timing = (RegulusManager.Timing) aLambdaS75S0200100_11.l1;
        C477710Iha c477710Iha = (C477710Iha) aLambdaS75S0200100_11.l0;
        if (th == null) {
            z = true;
        } else {
            z = false;
        }
        RegulusManager.LJFF(timing, c477710Iha, z, String.valueOf(th), aLambdaS75S0200100_11.j2);
        if (th == null) {
            ConcurrentHashMap<String, C477710Iha> concurrentHashMap = RegulusManager.LIZJ;
            C477710Iha c477710Iha2 = (C477710Iha) aLambdaS75S0200100_11.l0;
            concurrentHashMap.put(c477710Iha2.LIZ, c477710Iha2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C479320IkB c479320IkB = new C479320IkB(((ShareRequester) aLambdaS75S0200100_11.l1).LJIIIZ((ShareInfoModel) aLambdaS75S0200100_11.l0));
        long j = aLambdaS75S0200100_11.j2;
        c479320IkB.LIZLLL = j;
        c479320IkB.LIZJ = j;
        c479320IkB.LIZIZ = j;
        return c479320IkB;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C479320IkB c479320IkB = new C479320IkB(((ShareRequester) aLambdaS75S0200100_11.l1).LJIIIZ((ShareInfoModel) aLambdaS75S0200100_11.l0));
        long j = aLambdaS75S0200100_11.j2;
        c479320IkB.LIZLLL = j;
        c479320IkB.LIZJ = j;
        c479320IkB.LIZIZ = j;
        return c479320IkB;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) {
        ErrorCodeEvent it = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
        Intrinsics.checkNotNullParameter(it, "it");
        C477680IhX c477680IhX = RegulusManager.LIZ;
        RegulusManager.LJFF((RegulusManager.Timing) aLambdaS75S0200100_11.l1, (C477710Iha) aLambdaS75S0200100_11.l0, false, it.errorCode.toString(), aLambdaS75S0200100_11.j2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadRuleFile error: ");
        sb.append(it.errorCode);
        BdpLogger.e("RegulusManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) {
        String platformSession;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        C479080Ijn c479080Ijn = (C479080Ijn) aLambdaS75S0200100_11.l1;
        C488380Iyn c488380Iyn = (C488380Iyn) aLambdaS75S0200100_11.l0;
        long j = aLambdaS75S0200100_11.j2;
        c479080Ijn.getClass();
        String appId = BdpAppInfoUtil.getInstance().getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
        C479100Ijp c479100Ijp = new C479100Ijp(Long.parseLong(appId), c488380Iyn.LIZ.LIZ);
        HostAppUserInfo hostAppUserInfo = ((HostInfoService) c479080Ijn.LIZ.getService(HostInfoService.class)).getHostAppUserInfo();
        String appId2 = c479080Ijn.LIZ.getAppInfo().getAppId();
        if (appId2 == null) {
            platformSession = null;
        } else {
            platformSession = InnerHostProcessBridge.getPlatformSession(appId2);
        }
        c479100Ijp.LIZJ = platformSession;
        c479100Ijp.LIZLLL = c488380Iyn.LIZIZ;
        c479100Ijp.LJ = "live_anchor";
        c479100Ijp.LJFF = hostAppUserInfo.getUserId();
        c479100Ijp.LJI = hostAppUserInfo.getSecUserId();
        c479100Ijp.LJII = c488380Iyn.LJ;
        C479090Ijo c479090Ijo = new C479090Ijo(c479100Ijp);
        c479090Ijo.LIZLLL = j;
        c479090Ijo.LIZJ = j;
        c479090Ijo.LIZIZ = j;
        return c479090Ijo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        return Chain.Companion.create().map(new ALambdaS948S0100000_11((StarkWebGLConfig) aLambdaS75S0200100_11.l1, 321)).map(new ALambdaS948S0100000_11((TMGRuntime) aLambdaS75S0200100_11.l0, 322)).join(AFLambdaS424S0000000_11.get$arr$(126)).join(new ALambdaS948S0100000_11((TMGRuntime) aLambdaS75S0200100_11.l0, 323)).certain(new ALambdaS50S0000100_11(aLambdaS75S0200100_11.j2, 1));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, X.0Icy] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) throws NoSuchAlgorithmException {
        Flow map = (Flow) obj;
        String html = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(html, "html");
        C474830Icw pageContent = ((FeatureCenterServiceImpl) aLambdaS75S0200100_11.l1).getPageContent(html);
        String strMd5Hex = null;
        if (pageContent != null) {
            StringBuilder sb = new StringBuilder(pageContent.LIZ);
            Iterator<T> it = pageContent.LIZIZ.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("allText = ");
            sb2.append((Object) sb);
            BdpLogger.d("FeatureCenterService", StringBuilderCache.release(sb2));
            if (sb.length() != 0) {
                strMd5Hex = CharacterUtils.md5Hex(sb.toString());
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS75S0200100_11.j2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pageHash: ");
        sb3.append(strMd5Hex);
        sb3.append(", time: ");
        sb3.append(jElapsedRealtime);
        BdpLogger.i("FeatureCenterService", StringBuilderCache.release(sb3));
        ((Ref.ObjectRef) aLambdaS75S0200100_11.l0).element = new C474850Icy(strMd5Hex, Long.valueOf(jElapsedRealtime));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) throws JSONException {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester = (com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester) aLambdaS75S0200100_11.l1;
        com.minigame.merge.option.share.ShareInfoModel shareInfoModel = (com.minigame.merge.option.share.ShareInfoModel) aLambdaS75S0200100_11.l0;
        HostInfoService hostInfoService = (HostInfoService) ((AbsShareRequest) shareRequester).appContext.getService(HostInfoService.class);
        ShareMessageObj shareMessageObj = new ShareMessageObj(shareRequester.LJFF());
        shareMessageObj.title = shareInfoModel.title;
        shareMessageObj.description = shareInfoModel.desc;
        shareMessageObj.uri = shareInfoModel.imageUrl;
        shareMessageObj.query = shareInfoModel.queryString;
        shareMessageObj.sharechannel = shareInfoModel.shareType;
        shareMessageObj.channel = shareInfoModel.innerChannel;
        shareMessageObj.templateid = shareInfoModel.templateId;
        HostAppUserInfo hostAppUserInfo = hostInfoService.getHostAppUserInfo();
        shareMessageObj.uid = hostAppUserInfo.getUserId();
        shareMessageObj.secuid = hostAppUserInfo.getSecUserId();
        shareMessageObj.session = shareRequester.LJI();
        JSONObject jSONObject = new JSONObject(shareInfoModel.shareExtra.toJsonString());
        String str = shareInfoModel.linkTitle;
        if (str != null && str.length() > 0) {
            jSONObject.put("link_title", str);
        }
        shareMessageObj.shareextra = jSONObject;
        shareMessageObj.useDynamicShare = shareInfoModel.isUseDynamicShare();
        String str2 = shareMessageObj.channel;
        if (str2 != null && (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO) || Intrinsics.areEqual(str2, "anchor"))) {
            shareMessageObj.queryMountscenario = 2;
            shareMessageObj.queryContentscenario = 1;
            shareMessageObj.queryAnchorname = "小糖豆";
        }
        shareMessageObj.useGenImg = Boolean.valueOf(((SuffixMetaServiceInterface) ((AbsShareRequest) shareRequester).appContext.getService(SuffixMetaServiceInterface.class)).get().LIZ(shareInfoModel));
        ShareMessageParams shareMessageParams = new ShareMessageParams(shareMessageObj);
        long j = aLambdaS75S0200100_11.j2;
        shareMessageParams.connectTimeOutMs = j;
        shareMessageParams.readTimeOutMs = j;
        shareMessageParams.writeTimeOutMs = j;
        return shareMessageParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS75S0200100_11 aLambdaS75S0200100_11, Object obj, Object obj2) throws BlankScreenUtil.StopEvent {
        Boolean boolValueOf;
        List<String> list;
        boolean z;
        Flow map = (Flow) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String appId = ((BdpAppContext) aLambdaS75S0200100_11.l0).getAppInfo().getAppId();
        if (appId != null) {
            if ((BlankScreenUtil.LIZJ().LIZ != 1 && BlankScreenUtil.LIZJ().LIZIZ != 1) || (list = BlankScreenUtil.LIZJ().LIZJ) == null || (!list.contains("*") && !list.contains(appId))) {
                z = false;
            } else {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("存在白屏或半白屏问题，是否需要上传截图文件: ");
        sb.append(boolValueOf);
        BdpLogger.i("BlankScreenUtil", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            Application applicationContext = ((BdpAppContext) aLambdaS75S0200100_11.l0).getApplicationContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("android_");
            sb2.append("game_pure_color");
            sb2.append('_');
            sb2.append(((BdpAppContext) aLambdaS75S0200100_11.l0).getAppInfo().getAppId());
            sb2.append('_');
            sb2.append(System.currentTimeMillis());
            sb2.append('_');
            sb2.append(UUID.randomUUID());
            final File fileLIZ = C459600HtT.LIZ(applicationContext, bitmap, true, StringBuilderCache.release(sb2), 16);
            if (fileLIZ != null) {
                AbsImageXRequester absImageXRequester = BlankScreenUtil.LIZ;
                final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS75S0200100_11.l0;
                final TTCode code = TTCodeHolder.getCode(bdpAppContext.getApplicationContext());
                final C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS75S0200100_11.l1;
                final long j = aLambdaS75S0200100_11.j2;
                AbsImageXRequester absImageXRequester2 = BlankScreenUtil.LIZ;
                String str = code.code;
                Intrinsics.checkNotNullExpressionValue(str, "ttCode.code");
                absImageXRequester2.LIZ(new C473920IbT(str)).map(new Function2<Flow, NetResult<C474520IcR>, Unit>() { // from class: com.minigame.merge.miniapp.util.BlankScreenUtil$uploadScreenshot$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, NetResult<C474520IcR> netResult) throws BlankScreenUtil.StopEvent {
                        C474490IcO c474490IcO;
                        Flow map2 = flow;
                        NetResult<C474520IcR> netResult2 = netResult;
                        Intrinsics.checkNotNullParameter(map2, "$this$map");
                        Intrinsics.checkNotNullParameter(netResult2, "netResult");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("获取imageX token: ");
                        sb3.append(netResult2.errInfo.msg);
                        BdpLogger.i("BlankScreenUtil", StringBuilderCache.release(sb3));
                        C474520IcR c474520IcR = netResult2.data;
                        if (c474520IcR != null && (c474490IcO = c474520IcR.LIZ) != null) {
                            BdpLogger.i("BlankScreenUtil", "上传截图文件到imageX");
                            final long jElapsedRealtime = SystemClock.elapsedRealtime();
                            AbsImageXRequester absImageXRequester3 = BlankScreenUtil.LIZ;
                            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("service_id", BlankScreenUtil.LIZ(code, c474490IcO.LIZJ)), TuplesKt.to("access_key_id", BlankScreenUtil.LIZ(code, c474490IcO.LIZ)), TuplesKt.to("session_token", BlankScreenUtil.LIZ(code, c474490IcO.LIZLLL)), TuplesKt.to("secret_access_key", BlankScreenUtil.LIZ(code, c474490IcO.LIZIZ)));
                            BdpAppImageUploadService bdpAppImageUploadService = (BdpAppImageUploadService) BdpManager.getInst().getService(BdpAppImageUploadService.class);
                            final File file = fileLIZ;
                            final C473820IbJ c473820IbJ2 = c473820IbJ;
                            final long j2 = j;
                            final BdpAppContext bdpAppContext2 = bdpAppContext;
                            bdpAppImageUploadService.uploadImageByImageX(mapMapOf, file, new BdpHostImageXUploadListener() { // from class: X.0IbK
                                @Override // com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener
                                public final void onResult(boolean z2, String str2, String str3, Map<String, ? extends Object> map3) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("截图上传结果: ");
                                    sb4.append(z2);
                                    sb4.append(" (");
                                    sb4.append(str2);
                                    sb4.append(", ");
                                    sb4.append(str3);
                                    sb4.append(')');
                                    BdpLogger.i("BlankScreenUtil", StringBuilderCache.release(sb4));
                                    if (file.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                    if (!z2) {
                                        C473820IbJ c473820IbJ3 = c473820IbJ2;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(c473820IbJ3.LJFF);
                                        sb5.append("imageX upload fail: ");
                                        sb5.append(str3);
                                        sb5.append('.');
                                        c473820IbJ3.LIZ(StringBuilderCache.release(sb5));
                                    }
                                    C473820IbJ c473820IbJ4 = c473820IbJ2;
                                    c473820IbJ4.LJ = str2;
                                    c473820IbJ4.LJIIIZ = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    c473820IbJ2.LJIIJ = SystemClock.elapsedRealtime() - j2;
                                    BdpAppContext bdpAppContext3 = bdpAppContext2;
                                    C473820IbJ c473820IbJ5 = c473820IbJ2;
                                    int i = C482310Ip0.LIZIZ;
                                    C0J9U.LJFF(new RunnableC473810IbI(bdpAppContext3, c473820IbJ5), ThreadPools.backGround(), true);
                                    BdpLogger.i("BlankScreenUtil", "Set finish detect");
                                }
                            });
                            return Unit.INSTANCE;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("imageX鉴权异常: ");
                        sb4.append(netResult2.errInfo);
                        sb4.append('.');
                        String strRelease = StringBuilderCache.release(sb4);
                        BdpLogger.e("BlankScreenUtil", strRelease);
                        C473820IbJ c473820IbJ3 = c473820IbJ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(c473820IbJ3.LJFF);
                        sb5.append(strRelease);
                        c473820IbJ3.LIZ(StringBuilderCache.release(sb5));
                        throw new BlankScreenUtil.StopEvent(c473820IbJ);
                    }
                }).certain(new ALambdaS80S0200100_11(c473820IbJ, j, bdpAppContext, 4)).start();
                return Unit.INSTANCE;
            }
            C473820IbJ c473820IbJ2 = (C473820IbJ) aLambdaS75S0200100_11.l1;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c473820IbJ2.LJFF);
            sb3.append("Failed to generate screenshot file!");
            c473820IbJ2.LIZ(StringBuilderCache.release(sb3));
            throw new BlankScreenUtil.StopEvent((C473820IbJ) aLambdaS75S0200100_11.l1);
        }
        throw new BlankScreenUtil.StopEvent((C473820IbJ) aLambdaS75S0200100_11.l1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(ShareRequester shareRequester, ShareInfoModel shareInfoModel, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.l0 = shareInfoModel;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(C479080Ijn c479080Ijn, C488380Iyn c488380Iyn, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = c479080Ijn;
        this.l0 = c488380Iyn;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester shareRequester, com.minigame.merge.option.share.ShareInfoModel shareInfoModel, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareRequester;
        this.l0 = shareInfoModel;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(RegulusManager.Timing timing, C477710Iha c477710Iha, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = timing;
        this.l0 = c477710Iha;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(StarkWebGLConfig starkWebGLConfig, TMGRuntime tMGRuntime, long j, int i) {
        super(2);
        this.$t = i;
        this.l1 = starkWebGLConfig;
        this.l0 = tMGRuntime;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(BdpAppContext bdpAppContext, C473820IbJ c473820IbJ, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = c473820IbJ;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0200100_11(BlankViewUtil.DetectResult detectResult, long j, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = detectResult;
        this.j2 = j;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS75S0200100_11) (LINE:67698695) kotlin.jvm.internal.ALambdaS75S0200100_11.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS75S0200100_11(FeatureCenterServiceImpl featureCenterServiceImpl, FeatureCenterServiceImpl featureCenterServiceImpl2, long j, Ref.ObjectRef<C474850Icy> objectRef) {
        Object obj;
        super(2);
        this.$t = objectRef;
        this.l1 = featureCenterServiceImpl;
        this.j2 = featureCenterServiceImpl2;
        this.l0 = obj;
    }
}
