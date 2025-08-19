package kotlin.jvm.internal;

import X.C0FQE;
import X.C12MO;
import X.C1707810uQy;
import X.C1707820uQz;
import X.C1707830uR0;
import X.C1711350uWg;
import X.C1723990ur4;
import X.C1731270v2o;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.os.SystemClock;
import com.bd.im.model.group.groupchains.GroupChainsResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.LoadingScene;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataFetcher;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataRepository;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.log.FormatTechLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS8S2100100_34 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S2100100_34 aLambdaS8S2100100_34, Object obj) {
        C1731270v2o c1731270v2oLJJLIIIJLJLI;
        GroupChainsResponse groupChainsResponse = (GroupChainsResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestGroupChains success from: ");
        sb.append(aLambdaS8S2100100_34.s1);
        sb.append(" convId:");
        sb.append(((GroupChainsDataFetcher) aLambdaS8S2100100_34.l2).LIZ);
        sb.append(" chainsId:");
        sb.append(aLambdaS8S2100100_34.s0);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1723990ur4.LIZ(((GroupChainsDataFetcher) aLambdaS8S2100100_34.l2).LIZ, "id", aLambdaS8S2100100_34.s1, aLambdaS8S2100100_34.s0, SystemClock.elapsedRealtime() - aLambdaS8S2100100_34.j3, true, null, null);
        if (groupChainsResponse != null && (c1731270v2oLJJLIIIJLJLI = groupChainsResponse.LJJLIIIJLJLI()) != null) {
            GroupChainsDataFetcher groupChainsDataFetcher = (GroupChainsDataFetcher) aLambdaS8S2100100_34.l2;
            String str = aLambdaS8S2100100_34.s1;
            Lazy lazy = GroupChainsDataRepository.LIZ;
            GroupChainsDataRepository.LIZIZ(groupChainsDataFetcher.LIZ, c1731270v2oLJJLIIIJLJLI, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S2100100_34 aLambdaS8S2100100_34, Object obj) {
        String strValueOf;
        String errorMsg;
        Throwable th = (Throwable) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestGroupChains fail from: ");
        sb.append(aLambdaS8S2100100_34.s1);
        sb.append(" convId:");
        sb.append(((GroupChainsDataFetcher) aLambdaS8S2100100_34.l2).LIZ);
        sb.append(" chainsId:");
        sb.append(aLambdaS8S2100100_34.s0);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(th);
        IMLog2.LIZLLL(iMModuleTag, strRelease, th);
        ((GroupChainsDataFetcher) aLambdaS8S2100100_34.l2).getClass();
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            strValueOf = String.valueOf(apiServerException.getErrorCode());
            errorMsg = apiServerException.getErrorMsg();
        } else {
            strValueOf = null;
            errorMsg = null;
        }
        Pair pair = TuplesKt.to(strValueOf, errorMsg);
        C1723990ur4.LIZ(((GroupChainsDataFetcher) aLambdaS8S2100100_34.l2).LIZ, "id", aLambdaS8S2100100_34.s1, aLambdaS8S2100100_34.s0, SystemClock.elapsedRealtime() - aLambdaS8S2100100_34.j3, false, (String) pair.getFirst(), (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S2100100_34 aLambdaS8S2100100_34, Object obj) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        String str;
        char c;
        C12MO c12mo = (C12MO) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口成功， logid ");
        sb.append(c12mo.logId);
        IMLog.LIZIZ("StreamOpenChatServiceLogic", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = aLambdaS8S2100100_34.j3;
        long j2 = jCurrentTimeMillis - j;
        C1707810uQy c1707810uQy = (C1707810uQy) c12mo.LIZ;
        String str2 = "";
        if (c1707810uQy != null) {
            FormatStreamOpenChatLogic formatStreamOpenChatLogic = (FormatStreamOpenChatLogic) aLambdaS8S2100100_34.l2;
            if (Intrinsics.areEqual(c1707810uQy.LIZIZ(), Boolean.TRUE)) {
                ReadOnlyProperty readOnlyProperty = formatStreamOpenChatLogic.e;
                KProperty<?>[] kPropertyArr = FormatStreamOpenChatLogic.f10591m;
                ((FormatLoggerServiceLogic) readOnlyProperty.getValue(formatStreamOpenChatLogic, kPropertyArr[2])).s = j;
                BasicAIChatLoadingService basicAIChatLoadingService = (BasicAIChatLoadingService) formatStreamOpenChatLogic.g.getValue(formatStreamOpenChatLogic, kPropertyArr[4]);
                if (basicAIChatLoadingService != null) {
                    String strLIZ = c1707810uQy.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    LoadingScene scene = LoadingScene.OpenChat;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    KProperty<Object>[] kPropertyArr2 = BasicAIChatLoadingService.f10503m;
                    c = 1;
                    basicAIChatLoadingService.LJJIIJ(strLIZ, scene, true);
                } else {
                    c = 1;
                }
                FormatTechLoggerServiceLogic formatTechLoggerServiceLogic = (FormatTechLoggerServiceLogic) formatStreamOpenChatLogic.d.getValue(formatStreamOpenChatLogic, kPropertyArr[c]);
                String strLIZ2 = c1707810uQy.LIZ();
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                formatTechLoggerServiceLogic.getClass();
                formatTechLoggerServiceLogic.f = strLIZ2;
                if (!formatStreamOpenChatLogic.LJIIZILJ().longClickWindowsIsShowing()) {
                    if (IMFormatFpsOptExp.LIZIZ()) {
                        formatStreamOpenChatLogic.LJIIZILJ().scrollToBottom("FormatTextStreamViewHolder", true, null, -1);
                    } else {
                        formatStreamOpenChatLogic.LJIIZILJ().startSmoothScrollToBottom("FormatTextStreamViewHolder");
                    }
                }
            } else {
                IMLog.e("StreamOpenChatServiceLogic", "请求接口返回success = false");
            }
        }
        FormatStreamOpenChatLogic formatStreamOpenChatLogic2 = (FormatStreamOpenChatLogic) aLambdaS8S2100100_34.l2;
        Intrinsics.checkNotNull(c12mo);
        String str3 = aLambdaS8S2100100_34.s1;
        String str4 = aLambdaS8S2100100_34.s0;
        formatStreamOpenChatLogic2.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logid", c12mo.logId);
            if (StringExtKt.isNotNullOrEmpty(str3)) {
                jSONObject.put("query", str3);
            }
            if (StringExtKt.isNotNullOrEmpty(str4)) {
                jSONObject.put("answer", str4);
            }
            C1707810uQy c1707810uQy2 = (C1707810uQy) c12mo.LIZ;
            if (c1707810uQy2 != null && Intrinsics.areEqual(c1707810uQy2.LIZIZ(), Boolean.TRUE)) {
                ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
                C1707820uQz.LJII(FormatMonitorData.OpeningChat, new C1707830uR0((String) null, jSONObject, 6));
            } else {
                ILiveOuterService iLiveOuterService2 = C1707820uQz.LIZ;
                C1707820uQz.LJFF(FormatMonitorData.OpeningChat, new C1707830uR0("请求接口返回success = false", jSONObject, 2));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.for28", "moapi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        FormatStreamOpenChatLogic formatStreamOpenChatLogic3 = (FormatStreamOpenChatLogic) aLambdaS8S2100100_34.l2;
        FormatTechLoggerServiceLogic formatTechLoggerServiceLogic2 = (FormatTechLoggerServiceLogic) formatStreamOpenChatLogic3.d.getValue(formatStreamOpenChatLogic3, FormatStreamOpenChatLogic.f10591m[1]);
        String eventName = FormatMonitorData.OpeningChat.getEventName();
        String str5 = c12mo.logId;
        if (str5 == null) {
            str5 = "";
        }
        KProperty<Object>[] kPropertyArr3 = FormatTechLoggerServiceLogic.i;
        formatTechLoggerServiceLogic2.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("logid", str5);
        linkedHashMap.put("status", ProfileManager.VERSION);
        linkedHashMap.put("duration", String.valueOf(j2));
        formatTechLoggerServiceLogic2.LJIILLIIL().LJIJ(eventName, linkedHashMap);
        FormatStreamOpenChatLogic formatStreamOpenChatLogic4 = (FormatStreamOpenChatLogic) aLambdaS8S2100100_34.l2;
        Boolean boolValueOf = null;
        Context context = (Context) formatStreamOpenChatLogic4.getInjectionAware().get(Context.class, null);
        try {
            C1711350uWg c1711350uWg = formatStreamOpenChatLogic4.LJIILLIIL().e;
            if (c1711350uWg != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c1711350uWg.n.LIZ(c1711350uWg, C1711350uWg.F[12])) != null && (str = (String) interfaceC1162204Zt.getValue()) != null && str.length() > 0 && context != null) {
                IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(context);
                String uid = C0FQE.LIZIZ().getUid();
                if (uid != null) {
                    str2 = uid;
                }
                iUserDomainNativeStorageProviderUserDomainNativeStorage.setUserDomainStorageItem(str2, str, "", -1L, "x.setUserDomainStorageItem", "");
                boolValueOf = Boolean.valueOf(NativeProviderFactory.providerNativeStorage(context).setStorageItem(str, "", -1L, "x.getStorageItem", ""));
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.for.ch.for28", "clecad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2100100_34(long j, FormatStreamOpenChatLogic formatStreamOpenChatLogic, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = formatStreamOpenChatLogic;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2100100_34(String str, GroupChainsDataFetcher groupChainsDataFetcher, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = groupChainsDataFetcher;
        this.s0 = str2;
        this.j3 = j;
    }
}
