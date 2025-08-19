package kotlin.jvm.internal;

import X.C0JOQ;
import X.C0JOR;
import X.C475360Idn;
import com.bytedance.bdp.app.miniapp.business.security.DetectionResultRecord;
import com.bytedance.bdp.app.miniapp.business.security.InternalDetectCallback;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.security.ServiceUsage;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveServiceHelper;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveSettings;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.stoploss.AbsStopLossStrategyModel;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.stoploss.block.BlockStrategyModel;
import com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel;
import com.tt.miniapp.stoploss.view.StopLossViewPage;
import com.tt.miniapphost.bcauth.BCRelationModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS18S2400000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S2400000_11 aLambdaS18S2400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        BCRelationModel bCRelationModel = (BCRelationModel) it.data;
        if (bCRelationModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("query bc success, api:");
            sb.append(aLambdaS18S2400000_11.s0);
            sb.append(", awemeId:");
            sb.append(aLambdaS18S2400000_11.s1);
            sb.append(", uid:");
            sb.append(bCRelationModel.uid);
            sb.append(", secUid:");
            sb.append(bCRelationModel.secUid);
            sb.append(", openId:");
            sb.append(bCRelationModel.openId);
            BdpLogger.i("BCAuthHelper", StringBuilderCache.release(sb));
            ((Function4) aLambdaS18S2400000_11.l5).invoke(bCRelationModel.uid, bCRelationModel.secUid, Boolean.TRUE, bCRelationModel.openId);
        } else {
            ErrorInfo errorInfo = it.errInfo;
            int i = errorInfo.errCode;
            if (i != 28005061) {
                if (i != 28005063) {
                    ((Function1) aLambdaS18S2400000_11.l4).invoke(CallbackDataHelper.buildCommonErrorResult(aLambdaS18S2400000_11.s0, NetResultHelper.convertBaseServerError(errorInfo)));
                } else {
                    ((Function0) aLambdaS18S2400000_11.l3).invoke();
                }
            } else {
                ((Function0) aLambdaS18S2400000_11.l2).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S2400000_11 aLambdaS18S2400000_11, Object obj, Object obj2) {
        final JSONArray jSONArray;
        SchemaInfo schemeInfo;
        MetaInfo metaInfo;
        EcoCoreEvent.Builder builder;
        SchemaInfo schemeInfo2;
        MetaInfo metaInfo2;
        C475360Idn c475360Idn;
        Flow map = (Flow) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        SensitiveServiceImpl sensitiveServiceImpl = (SensitiveServiceImpl) aLambdaS18S2400000_11.l5;
        if (sensitiveServiceImpl.p == null) {
            if (sensitiveServiceImpl.j) {
                c475360Idn = new C475360Idn(SensitiveErrorCode.SUCCESS, null, null);
            } else {
                c475360Idn = new C475360Idn(SensitiveErrorCode.BUILD_SUCCESS_BUT_NOT_USE, null, null);
            }
            sensitiveServiceImpl.p = c475360Idn;
        }
        final DetectionResultRecord detectionResultRecordClone = ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).q.clone();
        final JSONArray hyperLinks = SensitiveServiceHelper.INSTANCE.getHyperLinks();
        final SensitiveSettings settings = ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).LJIIIZ();
        final C0JOR config = ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).LJI();
        SensitiveServiceImpl sensitiveServiceImpl2 = (SensitiveServiceImpl) aLambdaS18S2400000_11.l5;
        final int i = sensitiveServiceImpl2.i;
        final Integer num = (Integer) aLambdaS18S2400000_11.l4;
        final String str = aLambdaS18S2400000_11.s0;
        final C475360Idn c475360Idn2 = sensitiveServiceImpl2.p;
        final AppInfo appInfo = (AppInfo) aLambdaS18S2400000_11.l2;
        final C0JOQ c0joq = sensitiveServiceImpl2.o;
        Object value = sensitiveServiceImpl2.f7427m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-deviceInfo>(...)");
        final JSONObject jSONObject = (JSONObject) value;
        final ServiceUsage serviceUsageClone = ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).r.clone();
        final String str2 = aLambdaS18S2400000_11.s1;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(config, "config");
        if (detectionResultRecordClone != null) {
            jSONArray = detectionResultRecordClone.getJSONArray();
        } else {
            jSONArray = null;
        }
        if (appInfo != null) {
            schemeInfo = appInfo.getSchemeInfo();
            metaInfo = appInfo.getMetaInfo();
        } else {
            schemeInfo = null;
            metaInfo = null;
        }
        Event.Builder builder2 = Event.builder("mp_strategy_inference_result", null, schemeInfo, metaInfo);
        builder2.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0JOO
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                Long lValueOf;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                String schema;
                String str3;
                SensitiveErrorCode sensitiveErrorCode;
                Integer numValueOf5;
                String str4;
                SensitiveErrorCode sensitiveErrorCode2;
                SchemaInfo schemeInfo3;
                kv("strategy", "mp_sensitive_word_detection");
                kv("strategy_enable", Integer.valueOf(settings.getEnableDetection() ? 1 : 0));
                kv("input", jSONArray);
                kv("duration", Integer.valueOf(i));
                kv("extract_duration", num);
                ServiceUsage serviceUsage = serviceUsageClone;
                List<String> list = null;
                if (serviceUsage != null) {
                    lValueOf = Long.valueOf(serviceUsage.getDetectDuration());
                } else {
                    lValueOf = null;
                }
                kv("detect_duration", lValueOf);
                C0JOQ c0joq2 = c0joq;
                if (c0joq2 != null) {
                    numValueOf = Integer.valueOf(c0joq2.LIZ);
                } else {
                    numValueOf = null;
                }
                kv("memory_level", numValueOf);
                C0JOQ c0joq3 = c0joq;
                if (c0joq3 != null) {
                    numValueOf2 = Integer.valueOf(c0joq3.LIZIZ);
                } else {
                    numValueOf2 = null;
                }
                kv("memory_used", numValueOf2);
                ServiceUsage serviceUsage2 = serviceUsageClone;
                if (serviceUsage2 != null) {
                    numValueOf3 = Integer.valueOf(serviceUsage2.getDetectCount());
                } else {
                    numValueOf3 = null;
                }
                kv("detect_count", numValueOf3);
                ServiceUsage serviceUsage3 = serviceUsageClone;
                if (serviceUsage3 != null) {
                    numValueOf4 = Integer.valueOf(serviceUsage3.getSensitiveCount());
                } else {
                    numValueOf4 = null;
                }
                kv("sensitive_count", numValueOf4);
                AppInfo appInfo2 = appInfo;
                if (appInfo2 != null && (schemeInfo3 = appInfo2.getSchemeInfo()) != null) {
                    schema = schemeInfo3.toSchema();
                } else {
                    schema = null;
                }
                kv("schema", schema);
                DetectionResultRecord detectionResultRecord = detectionResultRecordClone;
                if (detectionResultRecord != null && detectionResultRecord.isEmpty()) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                kv("result", str3);
                kv("page_url", str);
                C475360Idn c475360Idn3 = c475360Idn2;
                if (c475360Idn3 != null) {
                    sensitiveErrorCode = c475360Idn3.a;
                } else {
                    sensitiveErrorCode = null;
                }
                if (sensitiveErrorCode == SensitiveErrorCode.SUCCESS) {
                    kv("success", 1);
                } else {
                    kv("success", 0);
                    kv("error_domain", "Security");
                }
                C475360Idn c475360Idn4 = c475360Idn2;
                if (c475360Idn4 != null && (sensitiveErrorCode2 = c475360Idn4.a) != null) {
                    numValueOf5 = Integer.valueOf(sensitiveErrorCode2.getCode());
                } else {
                    numValueOf5 = null;
                }
                kv("error_code", numValueOf5);
                C475360Idn c475360Idn5 = c475360Idn2;
                if (c475360Idn5 != null) {
                    str4 = c475360Idn5.b;
                } else {
                    str4 = null;
                }
                kv("error_msg", str4);
                C475360Idn c475360Idn6 = c475360Idn2;
                if (c475360Idn6 != null) {
                    list = c475360Idn6.c;
                }
                kv("error_stacks", list);
                kv("current_version", config.LIZJ);
                kv("unisus_version", UnisusIniter.getUnisusVersion());
                kv("business_scene", "sensitive_word");
            }
        });
        builder2.flush();
        if ((detectionResultRecordClone == null || detectionResultRecordClone.isEmpty()) && hyperLinks == null) {
            builder = null;
        } else {
            EcoCoreEvent.Companion companion = EcoCoreEvent.Companion;
            if (appInfo != null) {
                schemeInfo2 = appInfo.getSchemeInfo();
                metaInfo2 = appInfo.getMetaInfo();
            } else {
                schemeInfo2 = null;
                metaInfo2 = null;
            }
            builder = companion.builder("mp_page_consistency_detection", null, schemeInfo2, metaInfo2);
            detectionResultRecordClone = detectionResultRecordClone;
            final JSONArray jSONArray2 = jSONArray;
            builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0JOP
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                public final void lazyParams() {
                    Integer numValueOf;
                    String hitWords;
                    kv("source", "user_view");
                    ServiceUsage serviceUsage = serviceUsageClone;
                    Long lValueOf = null;
                    if (serviceUsage != null) {
                        numValueOf = Integer.valueOf(serviceUsage.getTextFromValue());
                    } else {
                        numValueOf = null;
                    }
                    kv("text_from", numValueOf);
                    DetectionResultRecord detectionResultRecord = detectionResultRecordClone;
                    if (detectionResultRecord != null) {
                        hitWords = detectionResultRecord.getHitWords();
                    } else {
                        hitWords = null;
                    }
                    kv("hit_word_list", hitWords);
                    kv("word_context", jSONArray2);
                    kv("user_id", config.LIZ);
                    kv("device_info", jSONObject);
                    kv("page_url", str);
                    kv("extract_duration", num);
                    ServiceUsage serviceUsage2 = serviceUsageClone;
                    if (serviceUsage2 != null) {
                        lValueOf = Long.valueOf(serviceUsage2.getDetectDuration());
                    }
                    kv("detect_duration", lValueOf);
                    String str3 = str2;
                    if (str3 == null) {
                        str3 = "";
                    }
                    kv(MiPushMessage.KEY_EXTRA, str3);
                    kv("current_version", config.LIZJ);
                    kv("business_scene", "sensitive_word");
                    DetectionResultRecord detectionResultRecord2 = detectionResultRecordClone;
                    int i2 = 0;
                    if (detectionResultRecord2 != null && detectionResultRecord2.LIZIZ) {
                        i2 = 1;
                    }
                    kv("anomaly_popup", Integer.valueOf(i2));
                    kv("hyper_link", hyperLinks);
                }
            });
        }
        InternalDetectCallback internalDetectCallback = (InternalDetectCallback) aLambdaS18S2400000_11.l3;
        if (internalDetectCallback != null) {
            internalDetectCallback.onResult(builder, detectionResultRecordClone.getTableIds());
        }
        ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).q.clear();
        ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).r.clear();
        ((SensitiveServiceImpl) aLambdaS18S2400000_11.l5).p = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S2400000_11 aLambdaS18S2400000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AbsentValue<Integer>.Value<Integer> value = ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).absentValue.getValue();
        if (value == null) {
            StopLossService.StopLossWaiter stopLossWaiter = (StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4;
            stopLossWaiter.inWait = true;
            stopLossWaiter.setTriggerType((StopLossService.TriggerType) aLambdaS18S2400000_11.l3);
            ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).setStrategy((AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2);
            AbsStopLossStrategyModel absStopLossStrategyModel = (AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2;
            if (absStopLossStrategyModel instanceof LineUpNewStrategyModel) {
                BdpAppContext appContext = ((StopLossService) aLambdaS18S2400000_11.l5).getAppContext();
                StopLossService.StopLossType stopLossType = StopLossService.StopLossType.LINEUP;
                ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).setStopLossPage(new StopLossViewPage(appContext, new StopLossViewPage.StopLossViewPageConfig(stopLossType, (StopLossService.TriggerType) aLambdaS18S2400000_11.l3, Random.Default.nextInt(((LineUpNewStrategyModel) ((AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2)).getLineUpTimeDown(), ((LineUpNewStrategyModel) ((AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2)).getLineUpTimeUp() + 1), ((LineUpNewStrategyModel) ((AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2)).getLineUpTips(), "", ((StopLossService) aLambdaS18S2400000_11.l5).getAppContext().getAppInfo().getIcon(), aLambdaS18S2400000_11.s1)));
                ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).setStopLossType(stopLossType);
                ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).lineUpStartTime = System.currentTimeMillis();
            } else if (absStopLossStrategyModel instanceof BlockStrategyModel) {
                BdpAppContext appContext2 = ((StopLossService) aLambdaS18S2400000_11.l5).getAppContext();
                StopLossService.StopLossType stopLossType2 = StopLossService.StopLossType.BLOCK;
                ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).setStopLossPage(new StopLossViewPage(appContext2, new StopLossViewPage.StopLossViewPageConfig(stopLossType2, (StopLossService.TriggerType) aLambdaS18S2400000_11.l3, 0, ((BlockStrategyModel) ((AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2)).getTitle(), ((BlockStrategyModel) ((AbsStopLossStrategyModel) aLambdaS18S2400000_11.l2)).getDetailDesc(), ((StopLossService) aLambdaS18S2400000_11.l5).getAppContext().getAppInfo().getIcon(), aLambdaS18S2400000_11.s1)));
                ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).setStopLossType(stopLossType2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waitIfPageNeedLineUp suspend pageUrl: ");
            sb.append(aLambdaS18S2400000_11.s0);
            BdpLogger.i("StopLossService", StringBuilderCache.release(sb));
            StopLossViewPage stopLossPage = ((StopLossService.StopLossWaiter) aLambdaS18S2400000_11.l4).getStopLossPage();
            if (stopLossPage != null) {
                stopLossPage.showWithRemoveLoadingView();
                return Unit.INSTANCE;
            }
            return null;
        }
        return value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS18S2400000_11(String str, String str2, String str3, Function4<? super String, ? super String, ? super Boolean, ? super String, Unit> function4, Function0<Unit> function0, Function0<Unit> function02, Function1<? super ApiCallbackData, Unit> function1) {
        super(2);
        this.$t = function1;
        this.s0 = str;
        this.s1 = str2;
        this.l5 = str3;
        this.l2 = function4;
        this.l3 = function0;
        this.l4 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S2400000_11(SensitiveServiceImpl sensitiveServiceImpl, Integer num, String str, AppInfo appInfo, String str2, InternalDetectCallback internalDetectCallback, int i) {
        super(2);
        this.$t = i;
        this.l5 = sensitiveServiceImpl;
        this.l4 = num;
        this.s0 = str;
        this.l2 = appInfo;
        this.s1 = str2;
        this.l3 = internalDetectCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S2400000_11(StopLossService.StopLossWaiter stopLossWaiter, StopLossService.TriggerType triggerType, AbsStopLossStrategyModel absStopLossStrategyModel, StopLossService stopLossService, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l4 = stopLossWaiter;
        this.l3 = triggerType;
        this.l2 = absStopLossStrategyModel;
        this.l5 = stopLossService;
        this.s1 = str;
        this.s0 = str2;
    }
}
