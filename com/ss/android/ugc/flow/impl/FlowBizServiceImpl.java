package com.ss.android.ugc.flow.impl;

import X.C00C9;
import X.C00ET;
import X.C010P;
import X.C011H;
import X.C1298260jmP;
import X.C165200dT;
import X.C165300dU;
import X.C165500dW;
import X.C165600dX;
import X.C165700dY;
import X.C165900da;
import X.C166000db;
import X.C166200dd;
import X.C166400df;
import X.C166500dg;
import X.C222500mi;
import X.C222600mj;
import X.C2249521CuR;
import X.C363701Mq;
import X.C815390Vry;
import X.C817090Vui;
import X.C817760Vvn;
import X.C944810aaK;
import X.C965610b7s;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.sessionlist.IFlowSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.flow.api.FlowShowImCellExperiment;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.api.SendMessageParam;
import com.ss.android.ugc.flow.api.ab.FlowSamplingReportEventConfig;
import com.ss.android.ugc.flow.api.auth.BizResponse;
import com.ss.android.ugc.flow.api.auth.FlowAuthData;
import com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthHelper;
import com.ss.android.ugc.flow.impl.feed.FeedFlowModule;
import com.ss.android.ugc.flow.impl.im.FlowLocalSession;
import com.ss.android.ugc.flow.impl.model.FlowBizCellModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FeedFlowControllerInfo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS17S2400000_48;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS54S0100100_28;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FlowBizServiceImpl implements IFlowBizService {
    public static volatile FlowBizServiceImpl LJIILIIL;
    public Job LIZLLL;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flow_session_service", 1);
    public final IIMBusinessSessionService LIZIZ = IMBusinessSessionService.createIIMBusinessSessionServicebyMonsterPlugin(false);
    public List<? extends BaseCellModel> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final String LJIIJ = "{}";
    public final String LJIIJJI = "flow_current_user_banned";
    public final Keva LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flow_auth_test", 1);

    public static FlowBizServiceImpl LJJ() {
        if (LJIILIIL == null) {
            synchronized (FlowBizServiceImpl.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new FlowBizServiceImpl();
                }
            }
        }
        return LJIILIIL;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final int getBottomSheetDialogTheme() {
        return R.style.__res_0x7f1207b2;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final FlowInitDemandTask LJIIIZ() {
        return FlowInitDemandTask.a;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LIZLLL() {
        boolean z = C165200dT.LIZ;
        return C165200dT.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LJIIIIZZ() {
        if (C166200dd.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final C815390Vry LJIIZILJ() {
        return new C815390Vry();
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean enableChatPageViewPreloadOpt() {
        if (C222500mi.LIZ == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean enableFlowCellTop() {
        boolean z = C222600mj.LIZ;
        return C222600mj.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean enablePreSilentAuthAndLaunch() {
        boolean z = C165500dW.LIZ;
        return C165500dW.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean forceClearSilentAuthKeva() {
        boolean z = C165700dY.LIZ;
        return C165700dY.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final long getFlowSilentAuthExpireTaskCD() {
        int i = C011H.LIZIZ;
        return C011H.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final Pair<String, BizResponse> getPreCacheLaunchResult() {
        FlowAwemeAuthHelper.LIZ.getClass();
        return FlowAwemeAuthHelper.LJ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean isFlowSilentAuthExpireDowngrade() {
        boolean z = C165600dX.LIZ;
        return C165600dX.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean isFlowSilentAuthParallelOptDowngrade() {
        boolean z = C165900da.LIZ;
        return C165900da.LIZ;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void markPluginAlreadySilentAuth() {
        this.LJ.set(true);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final FlowSamplingReportEventConfig samplingReportEventConfig() {
        FlowSamplingReportEventConfig flowSamplingReportEventConfig = C965610b7s.LIZIZ;
        if (flowSamplingReportEventConfig == null) {
            return C965610b7s.LIZ;
        }
        return flowSamplingReportEventConfig;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LIZIZ() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(IFlowPluginService.Companion.getPLUGIN_NAME());
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void cancelPreSilentAuthAndLaunch() {
        Job job = this.LIZLLL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void clearPreCacheLaunchResult() {
        FlowAwemeAuthHelper.LIZ.getClass();
        FlowAwemeAuthHelper.LJ = null;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean enableCloseFrequentlyReportEvent() {
        FlowSamplingReportEventConfig flowSamplingReportEventConfig = C965610b7s.LIZIZ;
        if (flowSamplingReportEventConfig == null) {
            flowSamplingReportEventConfig = C965610b7s.LIZ;
        }
        return flowSamplingReportEventConfig.getEnableCloseFrequentlyReportEvent();
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean isFlowEnableSilentAuth() {
        int i = C165300dU.LIZ;
        if (C165300dU.LIZ == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean isFlowPluginReady() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginLoaded(IFlowPluginService.Companion.getPLUGIN_NAME());
    }

    public static IFlowBizService LJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFlowBizService.class, false);
        if (serviceFromMap != null) {
            return (IFlowBizService) serviceFromMap;
        }
        return LJJ();
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LIZ() {
        if (FlowShowImCellExperiment.INSTANCE.isShow() && LJIIL()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LJIIL() {
        boolean z = C166000db.LIZ;
        if (C166000db.LIZ && IFlowBizService.Companion.get().isConformCommonSetting()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void clearMemoryPreheatAuthData() {
        FlowAwemeAuthHelper.LIZ.getClass();
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        FlowAwemeAuthHelper.LIZLLL.remove(curSecUserId);
        FlowAwemeAuthHelper.LIZJ.remove(curSecUserId);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean enableCreatorIdBugfix() {
        if (ABManager.getInstance().getIntValue(true, "flow_fix_filter_creator_id", 31744, 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean fixTimeStamp() {
        if (ABManager.getInstance().getIntValue(true, "flow_fix_entrance_timestamp", 31744, 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final Drawable getDefaultAvatar() {
        IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
        if (iFlowPluginService != null) {
            return iFlowPluginService.getDefaultAvatar();
        }
        return null;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void recordClickEntranceFlagIfNeed() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJIJ() {
        if (this.LJ.get()) {
            return;
        }
        this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FlowBizServiceImpl$preSilentAuthAndLaunch$1(null), 3, null);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean isDoingPreSilentAuthTask() {
        CompletableDeferred<Boolean> completableDeferred;
        FlowAwemeAuthHelper.LIZ.getClass();
        boolean z = false;
        if (FlowAwemeAuthHelper.LIZIZ != null && ((completableDeferred = FlowAwemeAuthHelper.LIZIZ) == null || !completableDeferred.isCompleted())) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isDoingPreSilentAuthTask] doing = ");
        sb.append(z);
        ALog.i("FlowAwemeAuthHelper", StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean isConformCommonSetting() {
        boolean z;
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        boolean zIsFoldDevice = FoldCommonServiceImpl.LJFF().isFoldDevice();
        if (Build.VERSION.SDK_INT >= 28) {
            z = true;
        } else {
            z = false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        if (zIsPad || zIsFoldDevice || !z || !zBooleanValue) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.im.service.model.IMContact, com.ss.android.ugc.flow.impl.FlowBizServiceImpl$getFlowBotInfoForSharePanel$1$1] */
    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final FlowBizServiceImpl$getFlowBotInfoForSharePanel$1$1 LJFF() {
        final BaseCellModel baseCellModel;
        List<BaseCellModel> flowCellList;
        Map.Entry entryLIZJ = IMExtKt.LIZJ(this.LIZIZ.getConversation(20001, IIMBusinessSessionService.Source.FLOW));
        Long flowLastTimestamp = null;
        if (entryLIZJ == null || (baseCellModel = (BaseCellModel) entryLIZJ.getValue()) == null || Intrinsics.areEqual(baseCellModel.isDelete(), Boolean.TRUE)) {
            baseCellModel = null;
        }
        if (baseCellModel != null) {
            ALog.i("FlowBizServiceImpl", "getFlowBotInfoForSharePanel use im cell");
        } else {
            IFlowSessionService iFlowSessionService = (IFlowSessionService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowSessionService.class));
            if (iFlowSessionService != null && (flowCellList = iFlowSessionService.getFlowCellList()) != null && (baseCellModel = (BaseCellModel) CollectionsKt___CollectionsKt.firstOrNull((List) flowCellList)) != null) {
                ALog.i("FlowBizServiceImpl", "getFlowBotInfoForSharePanel use session cell");
            } else {
                baseCellModel = (BaseCellModel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ);
                if (baseCellModel != null) {
                    ALog.i("FlowBizServiceImpl", "getFlowBotInfoForSharePanel use fake cell");
                } else {
                    ALog.i("FlowBizServiceImpl", "getFlowBotInfoForSharePanel with no cell");
                    return null;
                }
            }
        }
        ?? r4 = new IMContact() { // from class: com.ss.android.ugc.flow.impl.FlowBizServiceImpl$getFlowBotInfoForSharePanel$1$1
            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getDisplayName() {
                String title = baseCellModel.getTitle();
                if (title == null) {
                    return "豆包";
                }
                return title;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getNickName() {
                String title = baseCellModel.getTitle();
                if (title == null) {
                    return "豆包";
                }
                return title;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getSecUid() {
                String uid = baseCellModel.getUid();
                if (uid == null) {
                    return "";
                }
                return uid;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public String getUserName() {
                String title = baseCellModel.getTitle();
                if (title == null) {
                    return "豆包";
                }
                return title;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public String toUidString() {
                String uid = baseCellModel.getUid();
                if (uid == null) {
                    return "";
                }
                return uid;
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public boolean isStickTop() {
                this.LIZIZ.tryLoadStickTopKevaData();
                IIMBusinessSessionService iIMBusinessSessionService = this.LIZIZ;
                String conversationId = baseCellModel.getConversationId();
                if (conversationId == null) {
                    conversationId = "";
                }
                return iIMBusinessSessionService.isBusinessSessionTop(conversationId, baseCellModel);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
            public UrlModel getDisplayAvatar() {
                String strRelease;
                UrlModel urlModel = new UrlModel();
                AppImageUri avatar = baseCellModel.getAvatar();
                if (avatar == null || (strRelease = avatar.LIZJ()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("res://");
                    sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
                    sb.append('/');
                    sb.append(R.drawable.__res_0x7f080736);
                    strRelease = StringBuilderCache.release(sb);
                }
                urlModel.setUri(strRelease);
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strRelease));
                return urlModel;
            }
        };
        String conversationId = baseCellModel.getConversationId();
        if (conversationId == null) {
            IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
            if (iFlowPluginService != null) {
                conversationId = iFlowPluginService.getDefaultConversationId();
            } else {
                conversationId = null;
            }
        }
        r4.putExtra("cvs_id", conversationId);
        Long timestamp = baseCellModel.getTimestamp();
        if (timestamp != null) {
            flowLastTimestamp = Long.valueOf(timestamp.longValue() / 1000);
        } else {
            IFlowPluginService iFlowPluginService2 = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
            if (iFlowPluginService2 != null) {
                flowLastTimestamp = iFlowPluginService2.getFlowLastTimestamp();
            }
        }
        r4.putExtra("timestamp", flowLastTimestamp);
        r4.setUserSource(IMContact.UserSource.Flow);
        return r4;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI() {
        /*
            r7 = this;
            boolean r1 = X.C166200dd.LIZ
            r5 = 0
            r0 = 1
            if (r1 != r0) goto L92
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r5)
            com.ss.android.ugc.flow.api.IFlowPluginService$Companion r0 = com.ss.android.ugc.flow.api.IFlowPluginService.Companion
            java.lang.String r0 = r0.getPLUGIN_NAME()
            boolean r6 = r1.checkPluginInstalled(r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L98
            com.ss.aweme.paas.CallScope r0 = new com.ss.aweme.paas.CallScope
            r0.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            r0.getCallResult()
            boolean r0 = r7.LJIIL()
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L80
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5c
            com.bytedance.keva.Keva r2 = r7.LJIIL     // Catch: java.lang.Throwable -> L5c
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r1 = r0.getCurSecUserId()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = r7.LJIIJ     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = r2.getString(r1, r0)     // Catch: java.lang.Throwable -> L5c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = r7.LJIIJJI     // Catch: java.lang.Throwable -> L5c
            boolean r0 = r3.optBoolean(r0, r5)     // Catch: java.lang.Throwable -> L5c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L5c
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L5c
            goto L6f
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.flo.im.FlowBizServiceImpl"
            java.lang.String r2 = "isCurrentUserBanned"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L6f:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L78
            r2 = r1
        L78:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 != 0) goto L98
        L80:
            boolean r0 = X.C222700mk.LIZ
            if (r0 == 0) goto L98
            boolean r0 = X.C363701Mq.LIZ()
            if (r0 != 0) goto L98
            r1 = 1
        L8b:
            boolean r0 = X.C165200dT.LIZ
            if (r0 == 0) goto L93
            if (r1 == 0) goto L92
        L91:
            r5 = 1
        L92:
            return r5
        L93:
            if (r6 == 0) goto L92
            if (r1 == 0) goto L92
            goto L91
        L98:
            r1 = 0
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.flow.impl.FlowBizServiceImpl.LJIJJLI():boolean");
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final Object awaitPreSilentAuthTask(Continuation<? super Boolean> continuation) {
        boolean z;
        FlowAwemeAuthHelper.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[awaitPreSilentAuthTask] silentAuthTask is null = ");
        if (FlowAwemeAuthHelper.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("FlowAwemeAuthHelper", StringBuilderCache.release(sb));
        CompletableDeferred<Boolean> completableDeferred = FlowAwemeAuthHelper.LIZIZ;
        if (completableDeferred != null) {
            Object objAwait = completableDeferred.await(continuation);
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            return objAwait;
        }
        return null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.flow.impl.FlowBizServiceImpl$recordClickEntranceFlagIfNeed$1", f = "FlowBizServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.flow.impl.FlowBizServiceImpl$recordClickEntranceFlagIfNeed$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlowBizServiceImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Keva keva = FlowBizServiceImpl.this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_click_entrance_");
                sb.append(AccountProxyService.userService().getCurUserId());
                if (!keva.contains(StringBuilderCache.release(sb))) {
                    Keva keva2 = FlowBizServiceImpl.this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key_click_entrance_");
                    sb2.append(AccountProxyService.userService().getCurUserId());
                    keva2.storeBoolean(StringBuilderCache.release(sb2), true);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final FlowAuthData getPreheatAuthData(String secUserId) {
        long jLongValue;
        Long authExpireTs;
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        FlowAwemeAuthHelper.LIZ.getClass();
        FlowAuthData flowAuthData = FlowAwemeAuthHelper.LIZLLL.get(secUserId);
        if (flowAuthData != null && (authExpireTs = flowAuthData.getAuthExpireTs()) != null) {
            jLongValue = authExpireTs.longValue();
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = jLongValue - System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getPreheatAuthData] authExpireTs = ");
        sb.append(jLongValue);
        sb.append(", expireAfter = ");
        sb.append(jCurrentTimeMillis);
        ALog.i("FlowAwemeAuthHelper", StringBuilderCache.release(sb));
        if ((jLongValue <= 0 || jCurrentTimeMillis > 0) && flowAuthData != null) {
            return flowAuthData;
        }
        return null;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJIIJJI(Context context) {
        Map.Entry entryLIZJ;
        ALog.d("FlowBizServiceImpl", "#loadOnDemand");
        boolean z = false;
        if (!this.LIZ.getBoolean("has_refresh", false)) {
            this.LIZ.erase("flow_im_cell");
            this.LIZ.storeBoolean("has_refresh", true);
            ALog.i("FlowBizServiceImpl", "loadOnDemand: refresh");
        }
        String string = this.LIZ.getString("flow_im_cell", "");
        Object value = null;
        if (StringExtKt.isNotNullOrEmpty(string)) {
            ALog.i("FlowBizServiceImpl", "#loadOnDemand#fakeLoad");
            IFlowBizService.Companion companion = IFlowBizService.Companion;
            boolean zEnablePreSilentAuthAndLaunch = companion.get().enablePreSilentAuthAndLaunch();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadOnDemand#fakeLoad enablePreSilentAuth = ");
            sb.append(zEnablePreSilentAuthAndLaunch);
            ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
            if (zEnablePreSilentAuthAndLaunch) {
                companion.get().LJIJ();
            }
            if (C165200dT.LIZ) {
                Map.Entry entryLIZJ2 = IMExtKt.LIZJ(this.LIZIZ.getConversation(20001, IIMBusinessSessionService.Source.FLOW));
                if (entryLIZJ2 != null) {
                    value = entryLIZJ2.getValue();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("flow decoupling entrance and plugin #loadOnDemand#fakeLoad imCell exists: ");
                if (value != null) {
                    z = true;
                }
                sb2.append(z);
                ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb2));
                if (value == null) {
                    Intrinsics.checkNotNull(string);
                    LJJI(context, string);
                    return;
                }
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate(), null, new FlowBizServiceImpl$loadOnDemand$1(this, context, string, null), 2, null);
            return;
        }
        ALog.i("FlowBizServiceImpl", "#loadOnDemand#realLoad");
        if ((CollectionsKt__CollectionsJVMKt.listOf("local_test").contains(AppContextManager.INSTANCE.getChannel()) || C166400df.LIZ) && ((entryLIZJ = IMExtKt.LIZJ(this.LIZIZ.getConversation(20001, IIMBusinessSessionService.Source.FLOW))) == null || entryLIZJ.getValue() == null)) {
            ALog.i("FlowBizServiceImpl", "#fakeLoadForNewUser");
            FlowLocalSession flowLocalSession = new FlowLocalSession(new ALambdaS973S0100000_36(context, 41));
            if (flowLocalSession.LJFF()) {
                ALog.i("FlowBizServiceImpl", "not display");
            } else {
                IIMBusinessSessionService iIMBusinessSessionService = this.LIZIZ;
                FlowBizCellModel flowBizCellModel = new FlowBizCellModel(20001, "mock_doubao_uid", "mock_123_local_session", Long.valueOf(System.currentTimeMillis()), null);
                flowLocalSession.LIZ(flowBizCellModel);
                flowBizCellModel.setAvatar(AppImageUri.parse(R.drawable.__res_0x7f080736));
                flowBizCellModel.setTitle(C817760Vvn.LJFF(R.string.__res_0x7f1130d5));
                flowBizCellModel.setHint(C817760Vvn.LJFF(R.string.__res_0x7f1130d3));
                flowBizCellModel.setLabelName(C817760Vvn.LJFF(R.string.__res_0x7f1130d4));
                IIMBusinessSessionService.DefaultImpls.addConversations$default(iIMBusinessSessionService, CollectionsKt__CollectionsKt.mutableListOf(flowBizCellModel), null, 2, null);
            }
        }
        IFlowBizService.DefaultImpls.doFlowInit$default(this, "loadOnDemand#realLoad", false, false, null, 14, null);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final FeedFlowModule LJIILJJIL(int i, int i2) {
        return new FeedFlowModule(i);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final int LJIILLIIL(QModel qModel, String str) {
        return C817090Vui.LIZIZ(qModel, str);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final Object LJIJI(Context context, ViewGroup viewGroup) {
        return C817090Vui.LIZ(context);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LJIILIIL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int[] iArr = C010P.LIZ;
        int awemeType = aweme.getAwemeType();
        int[] iArr2 = C010P.LIZ;
        if (iArr2 == null || !ArraysKt___ArraysKt.contains(iArr2, awemeType)) {
            return false;
        }
        String[] strArr = C00C9.LIZ;
        String[] strArr2 = C00C9.LIZ;
        if (strArr2 == null || !ArraysKt___ArraysKt.contains(strArr2, eventType)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJI(Context context, Bundle bundle) {
        String defaultConversationId;
        Intrinsics.checkNotNullParameter(context, "context");
        IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
        if (iFlowPluginService != null && (defaultConversationId = iFlowPluginService.getDefaultConversationId()) != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FlowBizServiceImpl$showChatFragment$1$1(defaultConversationId, null), 3, null);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//flow/chat");
        if (bundle == null) {
            bundle = new Bundle();
        }
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJIILL(Context context, Function0<Unit> callback) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C165200dT.LIZ) {
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
                boolValueOf = Boolean.valueOf(iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(IFlowPluginService.Companion.getPLUGIN_NAME()));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                callback.invoke();
                if (!this.LJII) {
                    LJJIFFI(this.LJIIIIZZ, this.LJIIIZ, true, this.LJI);
                    this.LJII = true;
                    return;
                }
                return;
            }
            if (context != null) {
                ToastUtils.showToast(context, R.string.__res_0x7f1130d2);
            }
            if (this.LJFF) {
                ALog.i("FlowBizServiceImpl", "[activeLoadFlowPlugin] already loading plugin, return");
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.LJFF = true;
                PluginExtKt.LIZ(new ALambdaS54S0100100_28(this, jElapsedRealtime, 5));
            }
            LJJIFFI(0, 0L, false, false);
            this.LJIIIIZZ++;
            return;
        }
        callback.invoke();
        if (this.LJII) {
            return;
        }
        LJJIFFI(this.LJIIIIZZ, this.LJIIIZ, true, this.LJI);
        this.LJII = true;
    }

    public final void LJJI(Context context, String flowImCellDataFromKeva) {
        ALog.d("FlowBizServiceImpl", "#fakeLoad");
        FlowLocalSession flowLocalSession = new FlowLocalSession(new ALambdaS623S0200000_48(this, context, 7));
        Intrinsics.checkNotNullParameter(flowImCellDataFromKeva, "flowImCellDataFromKeva");
        if (StringExtKt.isNotNullOrEmpty(flowImCellDataFromKeva)) {
            FlowBizCellModel flowBizCellModel = (FlowBizCellModel) GsonUtil.fromJson(flowImCellDataFromKeva, FlowBizCellModel.class);
            Intrinsics.checkNotNull(flowBizCellModel);
            flowLocalSession.LIZ(flowBizCellModel);
            if (flowBizCellModel != null) {
                this.LIZJ = CollectionsKt__CollectionsKt.mutableListOf(flowBizCellModel);
                if (flowLocalSession.LJFF()) {
                    ALog.i("FlowBizServiceImpl", "not display");
                } else {
                    IIMBusinessSessionService.DefaultImpls.addConversations$default(this.LIZIZ, CollectionsKt__CollectionsKt.mutableListOf(flowBizCellModel), null, 2, null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final boolean LJ(Aweme aweme, String enterFrom) {
        boolean z;
        boolean z2;
        FeedFlowControllerInfo feedFlowControllerInfo;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        boolean z3 = true;
        if (C00ET.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showShareCell forceShow: enterFrom = ");
            sb.append(enterFrom);
            ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
            FlowInitDemandTask flowInitDemandTask = FlowInitDemandTask.a;
            flowInitDemandTask.getClass();
            if (!FlowInitDemandTask.c) {
                flowInitDemandTask.run(AppContextManager.INSTANCE.getApplicationContext());
            }
            return true;
        }
        if (aweme != null && (feedFlowControllerInfo = aweme.feedFlowControllerInfo) != null && feedFlowControllerInfo.showFlow) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZ = LIZ();
        if (C166500dg.LIZ && IFlowBizService.Companion.get().isConformCommonSetting()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!zLIZ || !z2 || !z || !AccountProxyService.userService().isLogin()) {
            z3 = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showShareCell ");
        sb2.append(z3);
        sb2.append(": enterFrom = ");
        sb2.append(enterFrom);
        sb2.append(" enableIm = ");
        sb2.append(zLIZ);
        sb2.append(", enableShare = ");
        sb2.append(z2);
        sb2.append(", serverCheck = ");
        sb2.append(z);
        ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb2));
        if (z3) {
            FlowInitDemandTask flowInitDemandTask2 = FlowInitDemandTask.a;
            flowInitDemandTask2.getClass();
            if (!FlowInitDemandTask.c) {
                flowInitDemandTask2.run(AppContextManager.INSTANCE.getApplicationContext());
            }
        }
        return z3;
    }

    public static void LJJII(IMContact iMContact, Function1 function1, boolean z) {
        String cvsIdKey;
        int i;
        C2249521CuR c2249521CuR = new C2249521CuR();
        IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
        String str = null;
        if (iFlowPluginService != null) {
            cvsIdKey = iFlowPluginService.getCvsIdKey();
        } else {
            cvsIdKey = null;
        }
        Object extra = iMContact.getExtra(cvsIdKey);
        if (extra instanceof String) {
            str = (String) extra;
        }
        c2249521CuR.LIZ = str;
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        c2249521CuR.LIZIZ = Integer.valueOf(i);
        function1.invoke(c2249521CuR);
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJIIJ(String from, String enterMethod, String fromItemId) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(fromItemId, "fromItemId");
        IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
        if (iFlowPluginService != null) {
            iFlowPluginService.setRedDotScene(from);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//flow/chat");
        Bundle bundle = new Bundle();
        bundle.putString("argPreviousPage", from);
        bundle.putString("previous_page", from);
        bundle.putString("enter_method", enterMethod);
        bundle.putString("enter_chat_method", enterMethod);
        bundle.putString("item_id", fromItemId);
        bundle.putLong("enter_session", System.currentTimeMillis());
        bundle.putBoolean("clear_aweme_local_message", true);
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }

    public static void LJJIFFI(int i, long j, boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("plugin_ready", z);
        bundle.putBoolean("has_active_load", z2);
        bundle.putLong("plugin_active_cost", j);
        bundle.putInt("plugin_valid_click_count", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flow_entrance_status", bundle, "com.ss.android.ugc.flow.impl.FlowBizServiceImpl", "com.ss.android.ugc.flow.impl.FlowBizServiceImpl", "mobEntrancePluginStatus", "(ZZJI)V", "0");
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LIZJ(Context context, SharePackage sharePackage, IMContact imContact, Function1<? super C2249521CuR, Unit> callback) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = sharePackage.getExtras().getString("enter_from");
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = sharePackage.getExtras().getString("enter_method");
        if (string2 != null) {
            str = string2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage sharePackage:");
        sb.append(sharePackage);
        sb.append(" callback:");
        sb.append(callback);
        sb.append(" enterFrom:");
        sb.append(string);
        sb.append(" enterMethod:");
        sb.append(str);
        ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
        LJIILL(context, new ALambdaS17S2400000_48(this, (FlowBizServiceImpl) sharePackage, (SharePackage) imContact, (IMContact) string, str, (String) callback, (Function1<? super C2249521CuR, Unit>) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJII(final String enterFrom, final boolean z, boolean z2, final Function2<? super IFlowPluginService, ? super Bundle, Unit> function2) throws JSONException {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init enterFrom: ");
        sb.append(enterFrom);
        sb.append(", sync: ");
        sb.append(z);
        sb.append(", forceInit: ");
        sb.append(z2);
        ALog.i("FlowInit", StringBuilderCache.release(sb));
        if (!z2) {
            if (!AccountProxyService.userService().isLogin()) {
                ALog.i("FlowInit", "enableInit isLogin = false");
                return;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = Boolean.TRUE;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                ALog.i("FlowInit", "enableInit isSupportedApp = false");
                return;
            }
            if (!IFlowBizService.Companion.get().LJIIL()) {
                ALog.i("FlowInit", "enableInit isFlowEnable = false");
                return;
            } else {
                if (C363701Mq.LIZ()) {
                    ALog.i("FlowInit", "enableInit needDowngrade = true");
                    return;
                }
                C944810aaK.LIZIZ("flow_enabled", ProfileManager.VERSION);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", ProfileManager.VERSION);
                ApmAgent.monitorEvent("flow_enabled", jSONObject, null, null);
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final boolean zIsReady = com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.isReady(IFlowPluginService.Companion.getPLUGIN_NAME());
        if (z) {
            C1298260jmP.LIZ(enterFrom, z, function2, jElapsedRealtime, (IFlowPluginService) BuildersKt__BuildersKt.runBlocking$default(null, new FlowInit$doInit$service$1(null), 1, null));
        } else {
            PluginExtKt.LIZ(new Function1<IFlowPluginService, Unit>() { // from class: com.ss.android.ugc.flow.impl.FlowInit$doInit$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IFlowPluginService iFlowPluginService) {
                    C1298260jmP.LIZ(enterFrom, z, function2, jElapsedRealtime, iFlowPluginService);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.flow.api.IFlowBizService
    public final void LJIJJ(final String text, final IMContact imContact, final String enterFrom, final String enterMethod, final Function1<? super C2249521CuR, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage text:");
        sb.append(text);
        sb.append(" callback:");
        sb.append(callback);
        sb.append(" enterFrom:");
        sb.append(enterFrom);
        sb.append(" enterMethod:");
        sb.append(enterMethod);
        ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
        LJII("share#sendMessage", false, false, new ALambdaS965S0100000_28(new Function0<Unit>() { // from class: com.ss.android.ugc.flow.impl.FlowBizServiceImpl$sendMessage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
                if (iFlowPluginService != null) {
                    iFlowPluginService.sendMessage(new SendMessageParam(enterFrom, enterMethod, "", null, text, "share", new ALambdaS270S0300000_48(this, (FlowBizServiceImpl) imContact, (IMContact) callback, (Function1<? super C2249521CuR, Unit>) 26)));
                }
                return Unit.INSTANCE;
            }
        }, (Function0<Unit>) 52));
    }
}
