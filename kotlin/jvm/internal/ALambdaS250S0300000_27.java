package kotlin.jvm.internal;

import X.AbstractC1024290ceW;
import X.AbstractC1268270j02;
import X.AbstractC1268410j0G;
import X.AbstractC1294700jgf;
import X.AnonymousClass1164;
import X.C04PN;
import X.C04QB;
import X.C04YG;
import X.C0HJ8;
import X.C1240120iGd;
import X.C1240130iGe;
import X.C1268490j0O;
import X.C1294240jfv;
import X.C1294280jfz;
import X.C1294300jg1;
import X.C1294670jgc;
import X.C1294680jgd;
import X.C1294690jge;
import X.C1294840jgt;
import X.C1486070ofK;
import X.C2238321CcN;
import X.C442650HHg;
import X.C547980LUj;
import X.C548000LUl;
import X.C930600aDP;
import X.C930610aDQ;
import X.C930620aDR;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1240230iGo;
import X.InterfaceC1485280oe3;
import X.InterfaceC930590aDO;
import X.RunnableC1268330j08;
import Y.AConsumerS109S0100000_22;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import cn.ever.cloud.sdk.entity.EcVideoInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.performance.hprof.api.ILiveCrashApi;
import com.bytedance.android.livesdk.performance.hprof.data.LiveUploadInfoRes;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.feed.cache.loader.UnconsumedVideoDownloader;
import com.ss.android.ugc.aweme.feed.cache.loader.UnconsumedVideoDownloader$download$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorSimpleFirstResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.cache.ProfileVisitorDiskCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoDiskCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic.EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2;
import com.ss.android.ugc.aweme.memories.cloudalbum.datasource.EcVideoInfoStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bduploader.BDObjectInfo;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDObjectUploaderListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS250S0300000_27 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS250S0300000_27(Function1 function1, Function1<? super List<Object>, Unit> function12, Type type, Function1<? super Throwable, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = type;
    }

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
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        AbstractC1268270j02 abstractC1268270j02 = (AbstractC1268270j02) aLambdaS250S0300000_27.l2;
        List actions = CollectionsKt__CollectionsJVMKt.listOf((AbstractC1268410j0G) aLambdaS250S0300000_27.l0);
        abstractC1268270j02.getClass();
        Intrinsics.checkNotNullParameter(actions, "actions");
        C1268490j0O.LIZ.getClass();
        C1268490j0O.LIZIZ.LIZIZ().post(new RunnableC1268330j08(abstractC1268270j02, actions));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && !UnconsumedVideoDownloader.LIZ()) {
            UnconsumedVideoDownloader.LIZJ.add(((Aweme) aLambdaS250S0300000_27.l0).getAid());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download unconsumed video success: ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        ((InterfaceC1240230iGo) aLambdaS250S0300000_27.l1).LIZ((UnconsumedVideoDownloader$download$1) aLambdaS250S0300000_27.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download video ");
        sb.append(zBooleanValue);
        sb.append("  ");
        sb.append(((Aweme) aLambdaS250S0300000_27.l0).getAid());
        StringBuilderCache.release(sb);
        if (!zBooleanValue) {
            C1240130iGe.LIZ((C1240130iGe) aLambdaS250S0300000_27.l2);
        } else {
            ((C1240130iGe) aLambdaS250S0300000_27.l2).LIZIZ((C1240120iGd) aLambdaS250S0300000_27.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        C1294840jgt it = (C1294840jgt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ColdLaunchRequestCombiner.HandleState handleState = it.LIZJ.get();
        ColdLaunchRequestCombiner.HandleState handleState2 = ColdLaunchRequestCombiner.HandleState.END;
        if (handleState != handleState2) {
            Integer numValueOf = null;
            if (!false) {
                Map map = (Map) aLambdaS250S0300000_27.l2;
                Context context = (Context) aLambdaS250S0300000_27.l0;
                Lego.RequestTransaction requestTransaction = (Lego.RequestTransaction) aLambdaS250S0300000_27.l1;
                it.LIZ((SettingCombineModel) map.get(it.LIZ));
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(requestTransaction, "requestTransaction");
                if (it.LIZJ.get() == ColdLaunchRequestCombiner.HandleState.ERROR) {
                    it.LIZIZ.LJ(requestTransaction);
                    it.LIZJ.set(handleState2);
                    ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
                    String str = it.LIZ;
                    BaseCombineMode baseCombineModeLIZLLL = it.LIZIZ.LIZLLL();
                    if (baseCombineModeLIZLLL != null) {
                        numValueOf = Integer.valueOf(baseCombineModeLIZLLL.getHttpCode());
                    }
                    ColdLaunchRequestCombiner.LJFF(str, numValueOf);
                }
            }
        }
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0aDN] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        final C930610aDQ c930610aDQ = (C930610aDQ) aLambdaS250S0300000_27.l2;
        LiveUploadInfoRes liveUploadInfoRes = (LiveUploadInfoRes) ((C941030aUE) obj).data;
        File file = (File) aLambdaS250S0300000_27.l1;
        final IFileUploadCallback iFileUploadCallback = (IFileUploadCallback) aLambdaS250S0300000_27.l0;
        if (liveUploadInfoRes != null) {
            C930620aDR c930620aDR = c930610aDQ.LIZJ;
            String domain = liveUploadInfoRes.getDomain();
            String accessKey = liveUploadInfoRes.getAccessKey();
            String secretKey = liveUploadInfoRes.getSecretKey();
            String spaceName = liveUploadInfoRes.getSpaceName();
            String session = liveUploadInfoRes.getSession();
            final ?? r5 = new InterfaceC930590aDO() { // from class: X.0aDN
                @Override // X.InterfaceC930590aDO
                public final void LIZ(final String str, final boolean z) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final C930610aDQ c930610aDQ2 = c930610aDQ;
                    final IFileUploadCallback iFileUploadCallback2 = iFileUploadCallback;
                    normalExecutor.submit(new Runnable() { // from class: com.bytedance.android.livesdk.performance.hprof.UploadTTLiveStrategy$uploadHprofFile$1$uploadFinish$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0161: IGET (r1 I:com.bytedance.services.apm.api.IFileUploadCallback) = (r4 I:com.bytedance.android.livesdk.performance.hprof.UploadTTLiveStrategy$uploadHprofFile$1$uploadFinish$1) (LINE:459105) com.bytedance.android.livesdk.performance.hprof.UploadTTLiveStrategy$uploadHprofFile$1$uploadFinish$1.c com.bytedance.services.apm.api.IFileUploadCallback, block:B:57:0x0153 */
                        /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.livesdk.performance.hprof.UploadTTLiveStrategy$uploadHprofFile$1$uploadFinish$1] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            ?? r4;
                            long jCurrentTimeMillis;
                            long roomId;
                            long jLongValue;
                            long liveRoomMode;
                            InterfaceC1162204Zt<Room> room;
                            Room value;
                            int i;
                            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
                            C930600aDP c930600aDP;
                            try {
                                if (!z) {
                                    iFileUploadCallback2.onFail("uploadHprofToTTLive upload fail");
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject();
                                c930610aDQ2.getClass();
                                jSONObject.put("update_version_code", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getUpdateVersionCode()));
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                boolean z2 = false;
                                String str2 = "";
                                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                                    C930610aDQ c930610aDQ3 = c930610aDQ2;
                                    roomId = value.getRoomId();
                                    String anchorId = value.getAnchorId();
                                    Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
                                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(anchorId);
                                    if (longOrNull != null) {
                                        jLongValue = longOrNull.longValue();
                                    } else {
                                        jLongValue = -1;
                                    }
                                    LiveMode streamType = value.getStreamType();
                                    c930610aDQ3.getClass();
                                    if (streamType == null) {
                                        i = -1;
                                    } else {
                                        i = C04PN.LIZ[streamType.ordinal()];
                                    }
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i != 3) {
                                                if (i != 4) {
                                                    if (i == 5) {
                                                        str2 = "media";
                                                    }
                                                } else {
                                                    str2 = "voice_live";
                                                }
                                            } else {
                                                str2 = "third_party";
                                            }
                                        } else {
                                            str2 = "game";
                                        }
                                    } else {
                                        str2 = "video_live";
                                    }
                                    liveRoomMode = value.getLiveRoomMode();
                                    Application applicationLIZ = C442650HHg.LIZ();
                                    Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                                    if (c930610aDQ3.LIZIZ == null) {
                                        c930610aDQ3.LIZIZ = KevaSpAopHook.getSharedPreferences(applicationLIZ, "live_hprofdumpper_sp", 0);
                                    }
                                    SharedPreferences sharedPreferences = c930610aDQ3.LIZIZ;
                                    if (sharedPreferences == null) {
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                    } else {
                                        jCurrentTimeMillis = sharedPreferences.getLong("last_dump_time", 0L);
                                    }
                                    C04QB hostService = TTLiveSDKContext.getHostService();
                                    if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (c930600aDP = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).LJI) != null && c930600aDP.LIZ) {
                                        z2 = true;
                                    }
                                } else {
                                    jCurrentTimeMillis = -1;
                                    roomId = -1;
                                    jLongValue = -1;
                                    liveRoomMode = -1;
                                }
                                ((ILiveCrashApi) LiveClient.get().getService(ILiveCrashApi.class)).uploadHprofInfo(1L, str2, Long.valueOf(liveRoomMode), Long.valueOf(jCurrentTimeMillis), str, Boolean.FALSE, Boolean.valueOf(z2), Long.valueOf(roomId), Long.valueOf(jLongValue), -1L, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(iFileUploadCallback2, 244), 113), new AConsumerS109S0100000_22((Function1) new ALambdaS894S0100000_10(iFileUploadCallback2, 5), 113));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.pe.hpr.UploadTTLiveStrategy$uploadHprofFile$1$uploadFinish$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                iFileUploadCallback2.onFail(th.getMessage());
                            }
                        }
                    });
                }
            };
            c930620aDR.getClass();
            if (domain == null) {
                domain = "";
            }
            if (accessKey == null) {
                accessKey = "";
            }
            if (secretKey == null) {
                secretKey = "";
            }
            if (spaceName == null) {
                spaceName = "";
            }
            if (session == null) {
                session = "";
            }
            final BDObjectUploader bDObjectUploader = new BDObjectUploader();
            bDObjectUploader.setSliceSize(5);
            bDObjectUploader.setSocketNum(5);
            bDObjectUploader.setFileRetryCount(2);
            bDObjectUploader.setSliceRetryCount(2);
            bDObjectUploader.setTopAccessKey(accessKey);
            bDObjectUploader.setTopSecretKey(secretKey);
            bDObjectUploader.setTopSessionToken(session);
            bDObjectUploader.setSpaceName(spaceName);
            bDObjectUploader.setEnableHttps(1);
            bDObjectUploader.setUploadDomain(domain);
            bDObjectUploader.setEnableCommitUpload(true);
            if (file != null) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                bDObjectUploader.setListener(new BDObjectUploaderListener() { // from class: X.0j9i
                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final int objectUploadCheckNetState(int i, int i2) {
                        return 0;
                    }

                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final void onLog(int i, int i2, String str) {
                    }

                    @Override // com.ss.bduploader.BDObjectUploaderListener
                    public final void onNotify(int i, long j, BDObjectInfo bDObjectInfo) {
                        String str = "";
                        boolean z = false;
                        if (i != 6) {
                            if (i == 7) {
                                bDObjectUploader.close();
                                InterfaceC930590aDO interfaceC930590aDO = r5;
                                if (interfaceC930590aDO != null) {
                                    interfaceC930590aDO.LIZ("", false);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        bDObjectUploader.close();
                        InterfaceC930590aDO interfaceC930590aDO2 = r5;
                        if (interfaceC930590aDO2 == null) {
                            return;
                        }
                        if (bDObjectInfo != null) {
                            z = true;
                            String str2 = bDObjectInfo.mImageTosKey;
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                        interfaceC930590aDO2.LIZ(str, z);
                    }
                });
                bDObjectUploader.setFilePath(1, new String[]{absolutePath});
                bDObjectUploader.start();
            }
        } else {
            c930610aDQ.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        List<User> oldVisitorList;
        List<String> validCachedUids;
        ProfileVisitorFirstListResponse resp = (ProfileVisitorFirstListResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<User> newVisitorList = resp.getNewVisitorList();
        if ((newVisitorList == null || newVisitorList.isEmpty()) && (((oldVisitorList = resp.getOldVisitorList()) == null || oldVisitorList.isEmpty()) && (validCachedUids = resp.getValidCachedUids()) != null && !validCachedUids.isEmpty())) {
            ((Ref.BooleanRef) aLambdaS250S0300000_27.l1).element = true;
            if (AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL() && ((Ref.ObjectRef) aLambdaS250S0300000_27.l0).element != 0) {
                List<String> validCachedUids2 = resp.getValidCachedUids();
                if (validCachedUids2 == null) {
                    validCachedUids2 = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                ProfileVisitorFirstListResponse profileVisitorFirstListResponseLIZIZ = ProfileVisitorDiskCache.LIZIZ();
                if (profileVisitorFirstListResponseLIZIZ != null) {
                    List<User> newVisitorList2 = profileVisitorFirstListResponseLIZIZ.getNewVisitorList();
                    if (newVisitorList2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : newVisitorList2) {
                            if (CollectionsKt___CollectionsKt.contains(validCachedUids2, ((User) obj2).getUid())) {
                                arrayList2.add(obj2);
                            }
                        }
                        arrayList.addAll(arrayList2);
                    }
                    List<User> oldVisitorList2 = profileVisitorFirstListResponseLIZIZ.getOldVisitorList();
                    if (oldVisitorList2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : oldVisitorList2) {
                            if (CollectionsKt___CollectionsKt.contains(validCachedUids2, ((User) obj3).getUid())) {
                                arrayList3.add(obj3);
                            }
                        }
                        arrayList.addAll(arrayList3);
                    }
                }
                resp.setOldVisitorList(arrayList);
                C2238321CcN c2238321CcN = (C2238321CcN) aLambdaS250S0300000_27.l2;
                c2238321CcN.LJIIJJI(c2238321CcN.a);
            }
        }
        return resp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            if (it.getFileStream() != null) {
                Function1 function1 = (Function1) aLambdaS250S0300000_27.l0;
                Object objFromJson = GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), new InputStreamReader(it.getFileStream(), Charsets.UTF_8), (Type) aLambdaS250S0300000_27.l2);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                function1.invoke(objFromJson);
            } else {
                String filePath = it.getFilePath();
                if (filePath != null) {
                    Function1 function12 = (Function1) aLambdaS250S0300000_27.l0;
                    Object objFromJson2 = GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), new InputStreamReader(new FileInputStream(new File(filePath)), Charsets.UTF_8), (Type) aLambdaS250S0300000_27.l2);
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    function12.invoke(objFromJson2);
                } else {
                    ((Function1) aLambdaS250S0300000_27.l1).invoke(new Throwable("gecko file is null"));
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileGeckoUtils$loadClassFromJsonResAsync$2", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            ((Function1) aLambdaS250S0300000_27.l1).invoke(e);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.uti.ProfileGeckoUtils$loadClassFromJsonResAsync$2", "inv1", "java/lang/NullPointerException", ProfileManager.VERSION);
            ((Function1) aLambdaS250S0300000_27.l1).invoke(e2);
        } catch (OutOfMemoryError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.uti.ProfileGeckoUtils$loadClassFromJsonResAsync$2", "inv1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            System.gc();
            ((Function1) aLambdaS250S0300000_27.l1).invoke(e3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS250S0300000_27 aLambdaS250S0300000_27, Object obj) {
        AbstractC1294700jgf c1294670jgc;
        EcVideoInfoStatus ecVideoInfoStatus;
        String str;
        String str2;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        EcVideoInfoFetchComponent ecVideoInfoFetchComponent = (EcVideoInfoFetchComponent) aLambdaS250S0300000_27.l2;
        Iterator it = result.iterator();
        while (true) {
            C1294280jfz c1294280jfzLJFF = null;
            if (it.hasNext()) {
                EcVideoInfo ecVideoInfo = (EcVideoInfo) it.next();
                Intrinsics.checkNotNullParameter(ecVideoInfo, "<this>");
                if (ecVideoInfo.getStatus() == 0) {
                    c1294670jgc = new C1294680jgd(new C548000LUl(ecVideoInfo.getAssetId(), C547980LUj.LIZ(ecVideoInfo.getP360()), C547980LUj.LIZ(ecVideoInfo.getP480()), C547980LUj.LIZ(ecVideoInfo.getP720())), System.currentTimeMillis());
                } else {
                    String assetId = ecVideoInfo.getAssetId();
                    C1294690jge c1294690jge = EcVideoInfoStatus.Companion;
                    int status = ecVideoInfo.getStatus();
                    c1294690jge.getClass();
                    if (status != 0) {
                        if (status != 1) {
                            if (status != 2) {
                                ecVideoInfoStatus = EcVideoInfoStatus.TRANS_MISS;
                            } else {
                                ecVideoInfoStatus = EcVideoInfoStatus.TRANS_FAILED;
                            }
                        } else {
                            ecVideoInfoStatus = EcVideoInfoStatus.TRANS_DOING;
                        }
                    } else {
                        ecVideoInfoStatus = EcVideoInfoStatus.TRANS_SUCCESS;
                    }
                    c1294670jgc = new C1294670jgc(ecVideoInfoStatus, assetId);
                }
                if (c1294670jgc instanceof C1294680jgd) {
                    EcMob.LJIJ(EcVideoInfoStatus.TRANS_SUCCESS, c1294670jgc.LIZ);
                    ((ConcurrentHashMap) ecVideoInfoFetchComponent.c.getValue()).put(c1294670jgc.LIZ, c1294670jgc);
                    EcVideoInfoDiskCache ecVideoInfoDiskCache = (EcVideoInfoDiskCache) ecVideoInfoFetchComponent.d.getValue();
                    AFLambdaS385S0000000_27 insertCallback = AFLambdaS385S0000000_27.get$arr$(86);
                    ecVideoInfoDiskCache.getClass();
                    Intrinsics.checkNotNullParameter(insertCallback, "insertCallback");
                    synchronized (ecVideoInfoDiskCache.LIZ) {
                        try {
                            try {
                                c1294280jfzLJFF = ((C1294300jg1) ecVideoInfoDiskCache.LIZIZ.getValue()).LJFF(C0HJ8.LIZIZ(c1294670jgc.LIZ));
                                if (c1294280jfzLJFF != null) {
                                    C1294240jfv c1294240jfvLIZJ = c1294280jfzLJFF.LIZJ();
                                    String json = ((Gson) ecVideoInfoDiskCache.LIZJ.getValue()).toJson(c1294670jgc);
                                    Intrinsics.checkNotNull(json);
                                    byte[] bytes = json.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                    c1294240jfvLIZJ.write(bytes);
                                    c1294240jfvLIZJ.flush();
                                    c1294240jfvLIZJ.close();
                                    c1294280jfzLJFF.LIZIZ();
                                }
                                ((C1294300jg1) ecVideoInfoDiskCache.LIZIZ.getValue()).flush();
                                insertCallback.invoke(Boolean.TRUE);
                                if (c1294280jfzLJFF != null) {
                                    try {
                                        c1294280jfzLJFF.LIZ();
                                    } catch (Exception e) {
                                        e = e;
                                        str = "c.s.a.u.aw.mem1.clo2.alb.pre2.log1.ecv1";
                                        str2 = "a";
                                        CatcherTrace.reportThrowable(e, str, str2, "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        arrayList2.add(c1294670jgc);
                                    }
                                }
                            } finally {
                                if (c1294280jfzLJFF != null) {
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.clo2.alb.pre2.log1.ecv1", "a", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            insertCallback.invoke(Boolean.FALSE);
                            if (c1294280jfzLJFF != null) {
                                try {
                                    c1294280jfzLJFF.LIZ();
                                } catch (Exception e3) {
                                    e = e3;
                                    str = "c.s.a.u.aw.mem1.clo2.alb.pre2.log1.ecv1";
                                    str2 = "a";
                                    CatcherTrace.reportThrowable(e, str, str2, "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    arrayList2.add(c1294670jgc);
                                }
                            }
                        }
                    }
                    arrayList2.add(c1294670jgc);
                } else if (c1294670jgc instanceof C1294670jgc) {
                    EcMob.LJIJ(((C1294670jgc) c1294670jgc).LIZIZ, c1294670jgc.LIZ);
                    arrayList.add(c1294670jgc);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS250S0300000_27.l0, Dispatchers.getMain(), null, new EcVideoInfoFetchComponent$fetchVideoInfo$1$1$2((Function2) aLambdaS250S0300000_27.l1, arrayList, arrayList2, null), 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS250S0300000_27 r15, java.lang.Object r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS250S0300000_27.invoke$4(kotlin.jvm.internal.ALambdaS250S0300000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS250S0300000_27(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<ProfileVisitorSimpleFirstResponse> objectRef, C2238321CcN c2238321CcN) {
        super(1);
        this.$t = c2238321CcN;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS250S0300000_27(C930610aDQ c930610aDQ, File file, IFileUploadCallback iFileUploadCallback, int i) {
        super(1);
        this.$t = i;
        this.l2 = c930610aDQ;
        this.l1 = file;
        this.l0 = iFileUploadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS250S0300000_27(Aweme aweme, InterfaceC1240230iGo interfaceC1240230iGo, UnconsumedVideoDownloader$download$1 unconsumedVideoDownloader$download$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = interfaceC1240230iGo;
        this.l2 = unconsumedVideoDownloader$download$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS250S0300000_27(Aweme aweme, AbstractC1024290ceW abstractC1024290ceW, Video video, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l2 = abstractC1024290ceW;
        this.l1 = video;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS250S0300000_27(Aweme aweme, Aweme aweme2, C1240130iGe<C1240120iGd> c1240130iGe, C1240120iGd c1240120iGd) {
        super(1);
        this.$t = c1240120iGd;
        this.l0 = aweme;
        this.l2 = aweme2;
        this.l1 = c1240130iGe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS250S0300000_27(Map map, Map<String, SettingCombineModel> map2, Context context, Lego.RequestTransaction requestTransaction) {
        super(1);
        this.$t = requestTransaction;
        this.l2 = map;
        this.l0 = map2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS250S0300000_27(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, EcVideoInfoFetchComponent ecVideoInfoFetchComponent, Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = coroutineScope;
        this.l2 = coroutineScope2;
        this.l1 = ecVideoInfoFetchComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS250S0300000_27(AbstractC1268270j02 abstractC1268270j02, AbstractC1268410j0G abstractC1268410j0G, JsonObject jsonObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = abstractC1268270j02;
        this.l0 = abstractC1268410j0G;
        this.l1 = jsonObject;
    }
}
