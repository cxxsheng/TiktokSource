package kotlin.jvm.internal;

import X.C1745560vPr;
import X.C1DRJ;
import X.C2246851Cq8;
import X.C2259601DPn;
import X.C2259781DQf;
import X.C2262581DaP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIntensifyActionAreaExperiment;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushBizInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import io.reactivex.ObservableEmitter;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ALambdaS27S0300100_48 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0300100_48 aLambdaS27S0300100_48, Object obj) {
        boolean z;
        BannerWindowConfig config = (BannerWindowConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (InnerPushIntensifyActionAreaExperiment.canSlidePullDown() && ImInnerPushManager.useNewWidget) {
            z = true;
        } else {
            z = false;
        }
        config.setCanSlidePullDown(z);
        if (((NotificationContent) aLambdaS27S0300100_48.l0).isGroupChat()) {
            InnerPushBizInfo innerPushBizInfo = ImInnerPushManager.bizInfo;
            innerPushBizInfo.setTemplateID(17546L);
            innerPushBizInfo.setImcType("group_chat");
        } else {
            InnerPushBizInfo innerPushBizInfo2 = ImInnerPushManager.bizInfo;
            innerPushBizInfo2.setTemplateID(17545L);
            innerPushBizInfo2.setImcType("private_chat");
        }
        ImInnerPushManager imInnerPushManager = ImInnerPushManager.INSTANCE;
        InnerPushMessage innerPushMessageGenerateInnerPushMessage = imInnerPushManager.generateInnerPushMessage((NotificationContent) aLambdaS27S0300100_48.l0, ImInnerPushManager.bizInfo);
        innerPushMessageGenerateInnerPushMessage.setTraceLog((TraceLog) aLambdaS27S0300100_48.l2);
        InnerPushRequest innerPushRequest = new InnerPushRequest(imInnerPushManager.businessType(), InnerPushPriority.PriorityMax, config, KickInnerPushPolicy.ReplaceOwn, innerPushMessageGenerateInnerPushMessage, new ALambdaS879S0100000_48((C1745560vPr) aLambdaS27S0300100_48.l1, 301));
        TraceLog traceLog = (TraceLog) aLambdaS27S0300100_48.l2;
        innerPushRequest.setMaxOverTime(120000);
        innerPushRequest.setAdaptOldPush(true);
        innerPushRequest.setTraceLog(traceLog);
        IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(ImInnerPushManager.innerPushService, ((C1745560vPr) aLambdaS27S0300100_48.l1).LIZ, "stage_build_request", System.currentTimeMillis() - aLambdaS27S0300100_48.j3, null, innerPushMessageGenerateInnerPushMessage, 8, null);
        String strAddInnerPushRequest = imInnerPushManager.addInnerPushRequest(innerPushRequest);
        C2246851Cq8.LIZ.LIZ(((C1745560vPr) aLambdaS27S0300100_48.l1).LIZ);
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_addImInnerPushRequest success", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS27S0300100_48.l2).LIZ)), TuplesKt.to("isGroupChat", Boolean.valueOf(((NotificationContent) aLambdaS27S0300100_48.l0).isGroupChat())), TuplesKt.to("addBannerRequest", strAddInnerPushRequest)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0300100_48 aLambdaS27S0300100_48, Object obj) {
        int iIntValue;
        int i;
        Integer numValueOf;
        C2259781DQf c2259781DQf = (C2259781DQf) obj;
        if (c2259781DQf != null) {
            List<MusicBuzModel> list = c2259781DQf.LIZ;
            Intrinsics.checkNotNullExpressionValue(list, "getMusicList(...)");
            for (MusicBuzModel musicBuzModel : list) {
                musicBuzModel.setLogPb(c2259781DQf.LIZJ);
                musicBuzModel.setComeFrom(1);
            }
            Integer num = c2259781DQf.LIZIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 3;
            }
            AIChooseMusicManager aIChooseMusicManager = (AIChooseMusicManager) aLambdaS27S0300100_48.l2;
            List<MusicBuzModel> list2 = c2259781DQf.LIZ;
            Boolean bool = c2259781DQf.LJ;
            Intrinsics.checkNotNullExpressionValue(bool, "getHasMore(...)");
            boolean zBooleanValue = bool.booleanValue();
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS27S0300100_48.j3;
            if (iIntValue == 2) {
                i = 2;
            } else {
                i = 3;
            }
            aIChooseMusicManager.LIZIZ = new C1DRJ(list2, zBooleanValue, jCurrentTimeMillis, i);
            AIChooseMusicManager aIChooseMusicManager2 = (AIChooseMusicManager) aLambdaS27S0300100_48.l2;
            Integer num2 = c2259781DQf.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(num2, "getCursor(...)");
            aIChooseMusicManager2.LIZJ = num2.intValue();
            C1DRJ c1drj = ((AIChooseMusicManager) aLambdaS27S0300100_48.l2).LIZIZ;
            Integer numValueOf2 = null;
            if (c1drj != null) {
                numValueOf = Integer.valueOf((int) c1drj.LIZJ);
            } else {
                numValueOf = null;
            }
            List list3 = (List) aLambdaS27S0300100_48.l1;
            if (list3 != null) {
                numValueOf2 = Integer.valueOf(list3.size());
            }
            C2259601DPn.LIZIZ(numValueOf, numValueOf2);
            ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS27S0300100_48.l0;
            C1DRJ c1drj2 = ((AIChooseMusicManager) aLambdaS27S0300100_48.l2).LIZIZ;
            Intrinsics.checkNotNull(c1drj2);
            observableEmitter.onNext(c1drj2);
            AIChooseMusicManager aIChooseMusicManager3 = (AIChooseMusicManager) aLambdaS27S0300100_48.l2;
            PublishSubject<C1DRJ> publishSubject = aIChooseMusicManager3.LJIIIIZZ;
            C1DRJ c1drj3 = aIChooseMusicManager3.LIZIZ;
            Intrinsics.checkNotNull(c1drj3);
            publishSubject.onNext(c1drj3);
        }
        ((AIChooseMusicManager) aLambdaS27S0300100_48.l2).LJIILL(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0300100_48 aLambdaS27S0300100_48, Object obj) throws JSONException {
        String str;
        JSONObject mobLocateResMonitor = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(mobLocateResMonitor, "$this$mobLocateResMonitor");
        if (!((C2262581DaP) aLambdaS27S0300100_48.l0).LJIIIIZZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        mobLocateResMonitor.put("is_preload", str);
        String str2 = ((PostAwemeModel) aLambdaS27S0300100_48.l2).h;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        mobLocateResMonitor.put("previous_page", str2);
        mobLocateResMonitor.put("req_duration", aLambdaS27S0300100_48.j3);
        mobLocateResMonitor.put("magic_number", ((C2262581DaP) aLambdaS27S0300100_48.l0).LJIIIZ);
        mobLocateResMonitor.put("is_success", "0");
        Throwable th = (Throwable) aLambdaS27S0300100_48.l1;
        if (th instanceof ApiServerException) {
            mobLocateResMonitor.put("err_code", Integer.valueOf(((ApiException) th).getErrorCode()));
            String errorMsg = ((ApiServerException) ((Throwable) aLambdaS27S0300100_48.l1)).getErrorMsg();
            if (errorMsg != null) {
                str3 = errorMsg;
            }
            mobLocateResMonitor.put("err_msg", str3);
        } else {
            mobLocateResMonitor.put("err_code", GeckoXAdapter.INVALID_BUCKET_ID);
            String message = ((Throwable) aLambdaS27S0300100_48.l1).getMessage();
            if (message != null) {
                str3 = message;
            }
            mobLocateResMonitor.put("err_msg", str3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0300100_48(C2262581DaP c2262581DaP, PostAwemeModel postAwemeModel, long j, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2262581DaP;
        this.l2 = postAwemeModel;
        this.j3 = j;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0300100_48(NotificationContent notificationContent, long j, C1745560vPr c1745560vPr, TraceLog traceLog, int i) {
        super(1);
        this.$t = i;
        this.l0 = notificationContent;
        this.j3 = j;
        this.l1 = c1745560vPr;
        this.l2 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS27S0300100_48) (LINE:84148231) kotlin.jvm.internal.ALambdaS27S0300100_48.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS27S0300100_48(AIChooseMusicManager aIChooseMusicManager, AIChooseMusicManager aIChooseMusicManager2, long j, List<String> list, ObservableEmitter<C1DRJ> observableEmitter) {
        Object obj;
        super(1);
        this.$t = observableEmitter;
        this.l2 = aIChooseMusicManager;
        this.j3 = aIChooseMusicManager2;
        this.l1 = obj;
        this.l0 = list;
    }
}
