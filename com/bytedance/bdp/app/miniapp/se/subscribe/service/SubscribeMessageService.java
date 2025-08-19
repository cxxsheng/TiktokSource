package com.bytedance.bdp.app.miniapp.se.subscribe.service;

import X.C1796620wkD;
import X.C1801750wsU;
import X.C1801790wsY;
import X.C1801820wsb;
import X.C1801830wsc;
import X.C1801890wsi;
import X.C1801910wsk;
import X.C1I70;
import X.C404980FnZ;
import X.C476280IfH;
import X.C476290IfI;
import X.C476300IfJ;
import X.C476310IfK;
import X.C476320IfL;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$ReminderStatus;
import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$ReminderType;
import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$TimesType;
import com.bytedance.bdp.app.miniapp.se.subscribe.data.SubscribeMessageCache;
import com.bytedance.bdp.app.miniapp.se.subscribe.data.SubscribeResultModel;
import com.bytedance.bdp.app.miniapp.se.subscribe.entity.SubscribeMsgError;
import com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSubscribeRequester;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SubscribeMessageService extends ContextService<BdpAppContext> {
    public static final C1796620wkD Companion = new Object() { // from class: X.0wkD
    };
    public static final Lazy<String> schemaPrefix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(175));
    public final Lazy a;
    public final Lazy b;
    public final AtomicInteger c;
    public final AtomicBoolean canShowEducateTip;
    public final Lazy d;
    public final Lazy e;
    public final LinkedBlockingQueue<C1801820wsb> subscribeInfoListeners;

    public final void cleanCache() {
        getSubscribeCache().LJIIIIZZ();
    }

    public final SubscribeMessageCache getSubscribeCache() {
        return (SubscribeMessageCache) this.b.getValue();
    }

    public final boolean hasSubscribeMessageCache() {
        SubscribeMessageCache subscribeCache = getSubscribeCache();
        return ((StorageService) subscribeCache.LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, subscribeCache.LIZIZ()).LIZ;
    }

    public final boolean isMainSwitchOn() {
        if (getAskedTemplateInfo().isEmpty()) {
            return false;
        }
        return getSubscribeCache().LJI();
    }

    public final boolean hasInitSubscribeCache() {
        if (!((StorageService) getSubscribeCache().LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, "Subscribe_Message_cache_init").LIZ) {
            this.c.getAndSet(0);
        } else if (this.c.get() == 2) {
            return true;
        }
        return false;
    }

    public final List<C1801750wsU> getAskedTemplateInfo() throws InterruptedException {
        initCacheSync();
        SubscribeMessageCache subscribeCache = getSubscribeCache();
        if (((StorageService) subscribeCache.LIZIZ.getValue()).getStorage(StorageService.StorageType.InnerUser, subscribeCache.LIZIZ()).LIZ) {
            SubscribeMessageCache subscribeCache2 = getSubscribeCache();
            Set setLJ = subscribeCache2.LJ(subscribeCache2.LIZ());
            ArrayList arrayList = new ArrayList();
            Iterator it = setLJ.iterator();
            while (it.hasNext()) {
                C1801750wsU c1801750wsULIZLLL = subscribeCache2.LIZLLL((String) it.next());
                if (c1801750wsULIZLLL != null) {
                    arrayList.add(c1801750wsULIZLLL);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean initCacheSync() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            if (hasInitSubscribeCache()) {
                booleanRef.element = true;
            } else {
                if (!((HostInfoService) getAppContext().getService(HostInfoService.class)).getCacheHostAppUserInfo().isLogin()) {
                    return false;
                }
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                C1801820wsb c1801820wsb = new C1801820wsb() { // from class: X.0wsd
                    @Override // X.C1801820wsb
                    public final void LIZ(SubscribeMsgError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        countDownLatch.countDown();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null);
                    }

                    @Override // X.C1801820wsb
                    public final void LIZIZ(boolean z, List<C1801750wsU> list, C1801790wsY c1801790wsY) {
                        booleanRef.element = true;
                        countDownLatch.countDown();
                    }
                };
                if (this.c.get() == 0) {
                    requestTemplateInfo(true, "Init", null, null);
                    this.subscribeInfoListeners.add(c1801820wsb);
                } else {
                    this.subscribeInfoListeners.add(c1801820wsb);
                }
                countDownLatch.await();
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sub.se.sub28", "incasy", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return booleanRef.element;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeMessageService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 227));
        this.subscribeInfoListeners = new LinkedBlockingQueue<>();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 119));
        this.c = new AtomicInteger(0);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 117));
        this.canShowEducateTip = new AtomicBoolean(true);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 118));
    }

    public final void requestSubscribe(JSONArray templateIds, final ExtendDataFetchListener<Map<String, SubscribeResultModel>, SubscribeMsgError> callback) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger subscribe, templateIds:");
        sb.append(templateIds);
        BdpLogger.i("SubscribeMessageService", StringBuilderCache.release(sb));
        final ALambdaS309S0300000_35 aLambdaS309S0300000_35 = new ALambdaS309S0300000_35(templateIds, (JSONArray) this, (SubscribeMessageService) callback, (ExtendDataFetchListener<Map<String, SubscribeResultModel>, SubscribeMsgError>) 5);
        if (((HostInfoService) getAppContext().getService(HostInfoService.class)).getCacheHostAppUserInfo().isLogin()) {
            aLambdaS309S0300000_35.invoke();
        } else {
            ((HostService) getAppContext().getService(HostService.class)).loginHostApp(new HostService.HostAppLoginListener() { // from class: X.0wrj
                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginUnSupport() {
                    this.getSubscribeCache().LJIIIIZZ();
                    callback.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, "login unsupported"));
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginWhenBackground() {
                    this.getSubscribeCache().LJIIIIZZ();
                    callback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.LOGIN_DENY, "login when background", (String) null));
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginSuccess(BdpUserInfo userInfo) {
                    Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                    aLambdaS309S0300000_35.invoke();
                }

                @Override // com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService.HostAppLoginListener
                public final void onLoginFail(String failReason) {
                    Intrinsics.checkNotNullParameter(failReason, "failReason");
                    this.getSubscribeCache().LJIIIIZZ();
                    callback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.LOGIN_DENY, (SubscribeMsgError) null));
                }
            });
        }
    }

    public final void requestSpecificTemplateInfo(final List<String> list, final C1801820wsb c1801820wsb) {
        Object next;
        Long lLJFF = null;
        if (hasInitSubscribeCache()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C1801750wsU c1801750wsULIZLLL = getSubscribeCache().LIZLLL((String) it.next());
                if (c1801750wsULIZLLL != null) {
                    arrayList.add(c1801750wsULIZLLL);
                }
            }
            if (arrayList.size() != list.size()) {
                requestTemplateInfo(false, "Subscribe", list, c1801820wsb);
                return;
            }
            boolean zLJI = getSubscribeCache().LJI();
            SubscribeMessageCache subscribeCache = getSubscribeCache();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((C1801750wsU) next).LIZJ() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1801750wsU c1801750wsU = (C1801750wsU) next;
            if (c1801750wsU != null) {
                lLJFF = c1801750wsU.LJFF();
            }
            c1801820wsb.LIZIZ(zLJI, arrayList, subscribeCache.LIZJ(lLJFF));
            return;
        }
        if (this.c.get() == 1) {
            this.subscribeInfoListeners.add(new C1801820wsb(list, this, c1801820wsb) { // from class: X.0wsW
                public final /* synthetic */ List<String> LIZIZ;
                public final /* synthetic */ SubscribeMessageService LIZJ;
                public final /* synthetic */ C1801820wsb LIZLLL;

                @Override // X.C1801820wsb
                public final void LIZ(SubscribeMsgError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.LIZJ.subscribeInfoListeners.add(this.LIZLLL);
                    this.LIZJ.requestTemplateInfo(true, "Subscribe", this.LIZIZ, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(list);
                    this.LIZIZ = list;
                    this.LIZJ = this;
                    this.LIZLLL = c1801820wsb;
                }

                @Override // X.C1801820wsb
                public final void LIZIZ(boolean z, List<C1801750wsU> list2, C1801790wsY c1801790wsY) {
                    if (list2 != null && list2.size() == this.LIZIZ.size()) {
                        this.LIZLLL.LIZIZ(z, list2, c1801790wsY);
                    } else {
                        this.LIZJ.requestTemplateInfo(false, "Subscribe", this.LIZIZ, this.LIZLLL);
                    }
                }
            });
        } else {
            this.subscribeInfoListeners.add(c1801820wsb);
            requestTemplateInfo(true, "Subscribe", list, null);
        }
    }

    public final void onFail(C1801820wsb c1801820wsb, SubscribeMsgError subscribeMsgError, boolean z) {
        if (c1801820wsb != null) {
            c1801820wsb.LIZ(subscribeMsgError);
        }
        if (z) {
            this.c.getAndSet(0);
        }
        while (this.subscribeInfoListeners.peek() != null) {
            C1801820wsb c1801820wsbPoll = this.subscribeInfoListeners.poll();
            if (c1801820wsbPoll != null) {
                c1801820wsbPoll.LIZ(subscribeMsgError);
            }
        }
    }

    public final void requestTemplateInfo(final boolean z, String str, final List<String> list, final C1801820wsb c1801820wsb) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request template info, isCompleteInfo: ");
        sb.append(z);
        sb.append(", from:");
        sb.append(str);
        sb.append(", templateToListen:");
        sb.append(list);
        BdpLogger.i("SubscribeMessageService", StringBuilderCache.release(sb));
        if (z) {
            this.c.getAndSet(1);
            IBdpService service = BdpManager.getInst().getService(BdpBulletService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(BdpBulletService::class.java)");
            String schema = (String) this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(schema, "schema");
            BdpBulletService.DefaultImpls.preloadAndPrefetch$default((BdpBulletService) service, "SubscribeMessageService", 0, schema, null, 10, null);
        }
        AbsSubscribeRequester absSubscribeRequester = (AbsSubscribeRequester) this.a.getValue();
        C476280IfH c476280IfH = new C476280IfH(z, str);
        c476280IfH.LIZJ = list;
        absSubscribeRequester.LIZ(new C476320IfL(c476280IfH)).map(new Function2<Flow, NetResult<C1801890wsi>, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService.requestTemplateInfo.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x01cc  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x01e3  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01ee  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0248  */
            /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.StringBuilder] */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r27, com.bytedance.bdp.appbase.netapi.base.NetResult<X.C1801890wsi> r28) {
                /*
                    Method dump skipped, instructions count: 616
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService.AnonymousClass2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).start();
    }

    public final List<C1801750wsU> filterTemplates(boolean z, List<C1801750wsU> list, Map<String, SubscribeResultModel> map, ExtendDataFetchListener<Map<String, SubscribeResultModel>, SubscribeMsgError> extendDataFetchListener) {
        boolean z2;
        ArrayList arrayList;
        SubscribeResultModel.RejectReason rejectReason = null;
        if (!z) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SubscribeMessageService", "mainSwitch off");
            }
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.MAIN_SWITCH_OFF, (SubscribeMsgError) null));
            return null;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((C1801750wsU) it.next()).LJII()) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("SubscribeMessageService", "template invalid");
                    }
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.TEMPLATE_INVALID, (SubscribeMsgError) null));
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Long lLJI = ((C1801750wsU) it2.next()).LJI();
            if (lLJI != null) {
                arrayList2.add(lLJI);
            }
        }
        if (CollectionsKt___CollectionsKt.toSet(arrayList2).size() <= 1) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                Long lLJFF = ((C1801750wsU) it3.next()).LJFF();
                if (lLJFF != null) {
                    arrayList3.add(lLJFF);
                }
            }
            if (CollectionsKt___CollectionsKt.toSet(arrayList3).size() <= 1) {
                ArrayList arrayList4 = new ArrayList();
                for (C1801750wsU c1801750wsU : list) {
                    if (Intrinsics.areEqual(c1801750wsU.LIZIZ(), Boolean.TRUE)) {
                        Long lLIZ = c1801750wsU.LIZ();
                        if (lLIZ != null && lLIZ.longValue() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        String strLIZJ = c1801750wsU.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        String strLIZJ2 = c1801750wsU.LIZJ();
                        if (strLIZJ2 == null) {
                            strLIZJ2 = "";
                        }
                        if (!z2) {
                            rejectReason = SubscribeResultModel.RejectReason.SWITCH;
                        }
                        List<C1801830wsc> listLIZLLL = c1801750wsU.LIZLLL();
                        if (listLIZLLL != null) {
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj : listLIZLLL) {
                                Long lLIZ2 = ((C1801830wsc) obj).LIZ();
                                long status = SubscribeMessageConstant$ReminderStatus.NOT_USED.getStatus();
                                if (lLIZ2 == null || lLIZ2.longValue() != status) {
                                    arrayList5.add(obj);
                                }
                            }
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                            Iterator it4 = arrayList5.iterator();
                            while (it4.hasNext()) {
                                C1801830wsc c1801830wsc = (C1801830wsc) it4.next();
                                JSONObject jSONObject = new JSONObject();
                                JsonUtils.Companion companion = JsonUtils.Companion;
                                C1I70 c1i70 = SubscribeMessageConstant$ReminderType.Companion;
                                Long lLIZIZ = c1801830wsc.LIZIZ();
                                c1i70.getClass();
                                companion.safePutObj(jSONObject, "reminderType", C1I70.LIZ(lLIZIZ));
                                C1801910wsk c1801910wsk = SubscribeMessageConstant$ReminderStatus.Companion;
                                Long lLIZ3 = c1801830wsc.LIZ();
                                c1801910wsk.getClass();
                                companion.safePutObj(jSONObject, "reminderStatus", C1801910wsk.LIZ(lLIZ3));
                                arrayList.add(jSONObject);
                            }
                        } else {
                            arrayList = null;
                        }
                        map.put(strLIZJ, new SubscribeResultModel(strLIZJ2, z2, rejectReason, true, new JSONArray((Collection) arrayList)));
                    } else {
                        arrayList4.add(c1801750wsU);
                    }
                    rejectReason = null;
                }
                return arrayList4;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("SubscribeMessageService", "template type not the same");
        }
        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.TEMPLATE_TYPE_MIXED, (SubscribeMsgError) null));
        return null;
    }

    public final void requestSubscribeAuth(List<C1801750wsU> list, C1801790wsY c1801790wsY, final List<C1801750wsU> list2, final Map<String, SubscribeResultModel> map, final ExtendDataFetchListener<Map<String, SubscribeResultModel>, SubscribeMsgError> extendDataFetchListener) {
        final String desc;
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.Companion companion = JsonUtils.Companion;
        companion.safePutObj(jSONObject, "tpl_data", list);
        companion.safePutObj(jSONObject, "dialog_data", c1801790wsY);
        companion.safePutObj(jSONObject, "enable_educate_tip", Boolean.valueOf(this.canShowEducateTip.get()));
        companion.safePutObj(jSONObject, "privacy_configured", Boolean.valueOf(((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).get().privacyConfigured));
        sandboxJsonObject.put("subscribe_entity", jSONObject);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(MiniAppPermissions.SUBSCRIBE_MESSAGE);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName("requestSubscribeMessage");
        builder.setExtraData(sandboxJsonObject);
        AppPermissionRequest appPermissionRequest = new AppPermissionRequest(listListOf, builder.build());
        Long lLIZ = c1801790wsY.LIZ();
        SubscribeMessageConstant$TimesType subscribeMessageConstant$TimesType = SubscribeMessageConstant$TimesType.PERMANENT;
        long type = subscribeMessageConstant$TimesType.getType();
        if (lLIZ != null && lLIZ.longValue() == type) {
            desc = subscribeMessageConstant$TimesType.getDesc();
        } else {
            desc = SubscribeMessageConstant$TimesType.ONCE.getDesc();
        }
        if (!NetUtil.isNetworkAvailable(getAppContext().getApplicationContext())) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_NETWORK_DISABLED, null));
        } else {
            ((AuthorizeManager) this.d.getValue()).requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: X.0wkC
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("internal auth error", null));
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onDenied(AppPermissionResult result) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(result, "result");
                    SandboxJsonObject sandboxJsonObject2 = result.extraData;
                    if (sandboxJsonObject2 == null) {
                        InnerEventHelper.mpNotifyAuthReject(this.LIZ.getAppContext(), desc);
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("result data null", null));
                        return;
                    }
                    Object obj = sandboxJsonObject2.get("user_subscriptions");
                    if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            try {
                                Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), it.next().toString(), (Class<Object>) C404980FnZ.class);
                                if (objFromJson != null) {
                                    arrayList2.add(objFromJson);
                                }
                            } catch (JsonSyntaxException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sub.se.SubscribeMessageService$requestSubscribeAuth$2", "onDenied", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                BdpLogger.e("AppAuthorizeCallback", "cast subscribe action result fail", e);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Object obj2 = sandboxJsonObject2.get("educate_tips_show");
                            if (!(obj2 instanceof Boolean)) {
                                obj2 = null;
                            }
                            if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                                this.LIZ.canShowEducateTip.getAndSet(false);
                            }
                            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.AUTH_DENY, (SubscribeMsgError) null));
                            SubscribeMessageService subscribeMessageService = this.LIZ;
                            List<C1801750wsU> list3 = list2;
                            Map<String, SubscribeResultModel> map2 = map;
                            C1796620wkD c1796620wkD = SubscribeMessageService.Companion;
                            subscribeMessageService.uploadSubscribe(true, arrayList2, list3, map2, null);
                            return;
                        }
                    }
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("result data null", null));
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onGranted(AppPermissionResult result) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(result, "result");
                    SandboxJsonObject sandboxJsonObject2 = result.extraData;
                    Object obj = null;
                    if (sandboxJsonObject2 == null) {
                        InnerEventHelper.mpNotifyAuthAllow(this.LIZ.getAppContext(), desc);
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("result data null", null));
                        return;
                    }
                    Object obj2 = sandboxJsonObject2.get("user_subscriptions");
                    if ((obj2 instanceof ArrayList) && (arrayList = (ArrayList) obj2) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            try {
                                Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), it.next().toString(), (Class<Object>) C404980FnZ.class);
                                if (objFromJson != null) {
                                    arrayList2.add(objFromJson);
                                }
                            } catch (JsonSyntaxException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sub.se.SubscribeMessageService$requestSubscribeAuth$2", "onGranted", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                BdpLogger.e("AppAuthorizeCallback", "cast subscribe action result fail", e);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Object obj3 = sandboxJsonObject2.get("educate_tips_show");
                            if (obj3 instanceof Boolean) {
                                obj = obj3;
                            }
                            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                                this.LIZ.canShowEducateTip.getAndSet(false);
                            }
                            this.LIZ.uploadSubscribe(true, arrayList2, list2, map, extendDataFetchListener);
                            return;
                        }
                    }
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("result data null", null));
                }
            }, null);
        }
    }

    public final void uploadSubscribe(final boolean z, List<C404980FnZ> list, final List<C1801750wsU> list2, final Map<String, SubscribeResultModel> map, final ExtendDataFetchListener<Map<String, SubscribeResultModel>, SubscribeMsgError> extendDataFetchListener) {
        long j;
        long j2;
        Object next;
        if ((list == null || list.isEmpty()) && map.isEmpty()) {
            return;
        }
        Collection<SubscribeResultModel> collectionValues = map.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        for (SubscribeResultModel subscribeResultModel : collectionValues) {
            String str = subscribeResultModel.LIZ;
            if (subscribeResultModel.LIZIZ) {
                j = 1;
            } else {
                j = 0;
            }
            List<C1801830wsc> listLIZLLL = null;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (StringsKt__StringsJVMKt.equals$default(((C1801750wsU) next).LIZJ(), subscribeResultModel.LIZ, false, 2, null)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1801750wsU c1801750wsU = (C1801750wsU) next;
                if (c1801750wsU != null) {
                    listLIZLLL = c1801750wsU.LIZLLL();
                }
            }
            if (subscribeResultModel.LIZLLL) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            arrayList.add(new C404980FnZ(str, Long.valueOf(j), Long.valueOf(j2), listLIZLLL, Boolean.TRUE));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (list != null) {
            mutableList.addAll(list);
        }
        AbsSubscribeRequester absSubscribeRequester = (AbsSubscribeRequester) this.a.getValue();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it2 = mutableList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(JsonUtils.Companion.safeToJsonObj(GsonProtectorUtils.toJson(new Gson(), it2.next())));
        }
        absSubscribeRequester.LIZIZ(new C476310IfK(new C476290IfI(arrayList2))).map(new Function2<Flow, NetResult<C476300IfJ>, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService.uploadSubscribe.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x01ff  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r25, com.bytedance.bdp.appbase.netapi.base.NetResult<X.C476300IfJ> r26) {
                /*
                    Method dump skipped, instructions count: 544
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService.C2428282.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).start();
    }

    public final void onSuccess(C1801820wsb c1801820wsb, boolean z, boolean z2, List<C1801750wsU> list, List<C1801790wsY> list2) {
        ArrayList arrayList;
        C1801790wsY c1801790wsY;
        C1801790wsY c1801790wsYPrevious;
        Long lLJFF;
        C1801750wsU c1801750wsU;
        ArrayList arrayList2;
        C1801790wsY c1801790wsY2;
        C1801790wsY c1801790wsYPrevious2;
        Long lLJFF2;
        C1801750wsU c1801750wsU2;
        if (c1801820wsb != null) {
            List<String> list3 = c1801820wsb.LIZ;
            if (list3 != null && !list3.isEmpty() && list != null) {
                arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (CollectionsKt___CollectionsKt.contains(list3, ((C1801750wsU) obj).LIZJ())) {
                        arrayList2.add(obj);
                    }
                }
            } else {
                arrayList2 = null;
            }
            if (list3 != null && !list3.isEmpty() && list2 != null) {
                ListIterator<C1801790wsY> listIterator = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        c1801790wsYPrevious2 = listIterator.previous();
                        Long lLIZ = c1801790wsYPrevious2.LIZ();
                        if (arrayList2 != null && (c1801750wsU2 = (C1801750wsU) CollectionsKt___CollectionsKt.last((List) arrayList2)) != null) {
                            lLJFF2 = c1801750wsU2.LJFF();
                        } else {
                            lLJFF2 = null;
                        }
                        if (Intrinsics.areEqual(lLIZ, lLJFF2)) {
                            break;
                        }
                    } else {
                        c1801790wsYPrevious2 = null;
                        break;
                    }
                }
                c1801790wsY2 = c1801790wsYPrevious2;
            } else {
                c1801790wsY2 = null;
            }
            c1801820wsb.LIZIZ(z2, arrayList2, c1801790wsY2);
        }
        if (z) {
            this.c.getAndSet(2);
            getSubscribeCache().LJIIJ("Subscribe_Message_cache_init", Boolean.TRUE);
        }
        while (this.subscribeInfoListeners.peek() != null) {
            C1801820wsb c1801820wsbPoll = this.subscribeInfoListeners.poll();
            if (c1801820wsbPoll != null) {
                List<String> list4 = c1801820wsbPoll.LIZ;
                if (list4 != null && !list4.isEmpty() && list != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (CollectionsKt___CollectionsKt.contains(list4, ((C1801750wsU) obj2).LIZJ())) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (list4 != null && !list4.isEmpty() && list2 != null) {
                    ListIterator<C1801790wsY> listIterator2 = list2.listIterator(list2.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            c1801790wsYPrevious = listIterator2.previous();
                            Long lLIZ2 = c1801790wsYPrevious.LIZ();
                            if (arrayList != null && (c1801750wsU = (C1801750wsU) CollectionsKt___CollectionsKt.last((List) arrayList)) != null) {
                                lLJFF = c1801750wsU.LJFF();
                            } else {
                                lLJFF = null;
                            }
                            if (Intrinsics.areEqual(lLIZ2, lLJFF)) {
                                break;
                            }
                        } else {
                            c1801790wsYPrevious = null;
                            break;
                        }
                    }
                    c1801790wsY = c1801790wsYPrevious;
                } else {
                    c1801790wsY = null;
                }
                c1801820wsbPoll.LIZIZ(z2, arrayList, c1801790wsY);
            }
        }
    }
}
