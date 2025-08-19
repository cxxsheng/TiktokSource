package com.bytedance.bdp.app.miniapp.se.security.sensitive;

import X.C0JOQ;
import X.C0JOR;
import X.C0JOS;
import X.C0JOU;
import X.C0JOV;
import X.C0JOY;
import X.C475360Idn;
import X.C477850Iho;
import X.C477860Ihp;
import X.C495420JOf;
import X.InterfaceC475130IdQ;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.DetectionCallback;
import com.bytedance.bdp.app.miniapp.business.security.DetectionResultRecord;
import com.bytedance.bdp.app.miniapp.business.security.FrodoRulesManager;
import com.bytedance.bdp.app.miniapp.business.security.InternalDetectCallback;
import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.app.miniapp.business.security.ServiceUsage;
import com.bytedance.bdp.app.miniapp.business.security.Status;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.MultiOptional;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveServiceHelper;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveSettings;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveTextFrom;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsSecurityRequester;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.security.ISecurityService;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.zip.GZIPInputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS18S2400000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS38S0102000_11;
import kotlin.jvm.internal.ALambdaS40S0300100_11;
import kotlin.jvm.internal.ALambdaS51S2200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS94S0100100_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SensitiveServiceImpl implements SensitiveService {

    /* renamed from: t, reason: collision with root package name */
    public static final Regex f7426t = new Regex("(?:[1-9]\\d{5}(18|19|([23]\\d))\\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx])|(?:[1-9]\\d{5}\\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\\d{3})");
    public static final Regex u = new Regex("[1-9]\\d{3}\\s?(?:(\\d{4}\\x20?){3})\\d{0,3}");
    public static final Regex v = new Regex("(?:[0-9A-Fa-f]{2}[:-]){5}(?:[0-9A-Fa-f]{2})");
    public static final Regex w = new Regex("1[3-9]\\d{9}");
    public static final Regex x = new Regex("[a-zA-Z0-9_.-]+@[a-zA-Z0-9_-]+\\.");
    public static final Regex y = new Regex("0\\d{2,3}-\\d{4}[ -]?\\d{3,4}");
    public static final Regex z = new Regex("(?:市|自治州|地区|盟|区划).+?(?:区|市|县|旗|镇|乡)(?:.+?(?:街|路|弄|厦|楼|栋|座|幢|单元|号|室|户)){1,2}[u4e00-u9fa5]*?(\\d{1,5})?");
    public final Lazy a = LazyKt__LazyJVMKt.lazy((SensitiveServiceImpl$application$2) new Function0<Application>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$application$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
    });
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(174));
    public final AbsSecurityRequester c = new AbsSecurityRequester();
    public final Object d = new Object();
    public final Object e = new Object();
    public final Lazy f;
    public final Lazy g;
    public Status h;
    public int i;
    public boolean j;
    public C0JOR k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7427m;
    public final Lazy n;
    public C0JOQ o;
    public C475360Idn p;
    public final DetectionResultRecord q;
    public final ServiceUsage r;
    public final CountDownLatch s;

    public final File LJFF() {
        return (File) this.n.getValue();
    }

    public final ISecurityService LJIIIIZZ() {
        return (ISecurityService) this.f.getValue();
    }

    public final SensitiveSettings LJIIIZ() {
        return (SensitiveSettings) this.g.getValue();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final boolean isServiceEnable() {
        return LJIIIZ().getEnableDetection();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final JSONObject getWordFileInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", LJI().LIZLLL);
        jSONObject.put("md5", LJI().LJ);
        return jSONObject;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void preloadService() {
        loadServiceIfNeed().start();
        BdpLogger.i("SensitiveManager", "preloadSensitiveService");
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void updateCorpus() {
        if (LIZIZ(Status.CREATING)) {
            BdpLogger.i("SensitiveManager", "服务还在初始化，不做增量更新");
        } else {
            LJIIL().start();
        }
    }

    public final void LJIILL() {
        BdpAppKVService bdpAppKVService = (BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class);
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
        SharedPreferences.Editor editorEdit = bdpAppKVService.getProcessSafeSp((Context) value, "sensitive_manager").edit();
        editorEdit.putString("sensitive_config", LJI().toString());
        editorEdit.apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String[] LJII() {
        /*
            r7 = this;
            java.io.File r1 = r7.LJFF()
            X.0JOe r0 = new java.io.FilenameFilter() { // from class: X.0JOe
                static {
                    /*
                        X.0JOe r0 = new X.0JOe
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0JOe) X.0JOe.LIZ X.0JOe
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C495410JOe.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C495410JOe.<init>():void");
                }

                @Override // java.io.FilenameFilter
                public final boolean accept(java.io.File r5, java.lang.String r6) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "name"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                        r3 = 2
                        r2 = 0
                        java.lang.String r1 = "bdp_word_file_prefix_v1_"
                        r0 = 0
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r1, r0, r3, r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C495410JOe.accept(java.io.File, java.lang.String):boolean");
                }
            }
            java.io.File[] r6 = r1.listFiles(r0)
            r5 = 0
            r4 = 0
            if (r6 == 0) goto L33
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r6.length
            r3.<init>(r0)
            int r2 = r6.length
            r1 = 0
        L16:
            if (r1 >= r2) goto L24
            r0 = r6[r1]
            java.lang.String r0 = r0.getAbsolutePath()
            r3.add(r0)
            int r1 = r1 + 1
            goto L16
        L24:
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r3)
            if (r1 == 0) goto L33
            java.lang.String[] r0 = new java.lang.String[r4]
            java.lang.Object[] r3 = r1.toArray(r0)
            java.lang.String[] r3 = (java.lang.String[]) r3
            goto L34
        L33:
            r3 = r5
        L34:
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filePaths count: "
            r1.append(r0)
            if (r3 == 0) goto L47
            int r0 = r3.length
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L47:
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r4] = r0
            java.lang.String r0 = "SensitiveManager"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl.LJII():java.lang.String[]");
    }

    public SensitiveServiceImpl() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 226));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SensitiveSettings>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$settings$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SensitiveSettings invoke() {
                JSONObject settingJson;
                SensitiveSettings sensitiveSettings;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_sensitive_detect");
                BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
                if (bdpHostSettingService != null) {
                    settingJson = bdpHostSettingService.getSettingJson("bdp_client_ai_lite_ab");
                } else {
                    settingJson = null;
                }
                if (settings != null) {
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject = settings.optJSONObject("regex_map");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(key);
                            if (jSONArrayOptJSONArray != null) {
                                ArrayList arrayList = new ArrayList();
                                int length = jSONArrayOptJSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    arrayList.add(jSONArrayOptJSONArray.get(i).toString());
                                }
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                map.put(key, arrayList);
                            }
                        }
                    }
                    if (settings.optInt("sensitive_word_detection_enable", 1) == 1 || (settingJson != null && settingJson.optBoolean("sensitive_word_detection_enable"))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (settings.optInt("sensitive_word_mask_enable", 0) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (settings.optInt("sensitive_word_enable_check_before_page_leave", 1) == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    byte bOptInt = (byte) settings.optInt("sensitive_word_enable_exempt_word", 1);
                    byte bOptInt2 = (byte) settings.optInt("sensitive_word_enable_pure_alpha_match", 1);
                    byte bOptInt3 = (byte) settings.optInt("sensitive_word_enable_full_word_match", 0);
                    byte bOptInt4 = (byte) settings.optInt("sensitive_word_enable_url_filter", 1);
                    byte bOptInt5 = (byte) settings.optInt("sensitive_word_enable_use_new_delete_method", 1);
                    byte bOptInt6 = (byte) settings.optInt("sensitive_word_enable_compound_word", 1);
                    String strOptString = settings.optString("sensitive_word_corpus_min_version");
                    if (settings.optInt("enable_text_desensitization", 0) == 1 || (settingJson != null && settingJson.optBoolean("enable_text_desensitization"))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (settings.optInt("enable_hyper_link", 0) == 1 || (settingJson != null && settingJson.optBoolean("enable_hyper_link"))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(CORPUS_MIN_VERSION)");
                    sensitiveSettings = new SensitiveSettings(z2, z4, z3, bOptInt, bOptInt2, bOptInt3, bOptInt4, bOptInt5, bOptInt6, strOptString, z6, z5, map, 512);
                    JSONArray jSONArrayOptJSONArray2 = settings.optJSONArray("sensitive_word_exempt_mp_list");
                    if (jSONArrayOptJSONArray2 != null) {
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            String string = jSONArrayOptJSONArray2.get(i2).toString();
                            if (!StringsKt__StringsKt.isBlank(string)) {
                                sensitiveSettings.getExemptMicroApps().add(string);
                            }
                        }
                    }
                } else {
                    sensitiveSettings = new SensitiveSettings(false, false, false, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (String) null, false, false, (HashMap) null, 16383);
                }
                SensitiveServiceHelper.INSTANCE.setSettings(sensitiveSettings);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sensitive settings: ");
                sb.append(sensitiveSettings);
                BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
                return sensitiveSettings;
            }
        });
        this.h = Status.NOT_CREATE;
        this.i = -1;
        this.l = true;
        this.f7427m = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(173));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 225));
        this.q = new DetectionResultRecord();
        this.r = new ServiceUsage(0, 0, false, false, 0L);
        this.s = new CountDownLatch(1);
    }

    public final Chain<C0JOS> LJIIL() {
        final String str = "requestCorpusConfigNew";
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        final String str2 = LJI().LIZLLL;
        final C0JOV c0jov = new C0JOV(0);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCorpusConfigNew");
        sb.append(": start");
        chainCreate.trace(StringBuilderCache.release(sb));
        chainCreate.lock(this.d);
        Chain chainJoin = chainCreate.join(new ALambdaS230S1100000_11("requestCorpusConfigNew", this, 54)).join(new ALambdaS172S0400000_11(objectRef, (Ref.ObjectRef<NetResult<C495420JOf>>) this, (SensitiveServiceImpl) longRef, (Ref.LongRef) c0jov, (C0JOV) 18)).join(new ALambdaS331S0300000_11(this, (SensitiveServiceImpl) c0jov, (C0JOV) objectRef, (Ref.ObjectRef<NetResult<C495420JOf>>) 22));
        chainJoin.unlock(this.d);
        return chainJoin.certain(new Function3<Flow, C0JOS, Throwable, C0JOS>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$requestCorpusConfigNew$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ X.C0JOS invoke(com.bytedance.bdp.appbase.chain.Flow r16, X.C0JOS r17, java.lang.Throwable r18) throws com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$requestCorpusConfigNew$4.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).nullJoin(new Function2<Flow, C0JOS, Chain<C0JOS>>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$requestCorpusConfigNew$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.bytedance.bdp.appbase.chain.Chain<X.C0JOS> invoke(com.bytedance.bdp.appbase.chain.Flow r18, X.C0JOS r19) throws com.bytedance.bdp.appbase.chain.Event {
                /*
                    Method dump skipped, instructions count: 294
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$requestCorpusConfigNew$5.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0JOR LJI() {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl.LJI():X.0JOR");
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final Chain<Unit> loadServiceIfNeed() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!isServiceEnable()) {
            BdpLogger.w("SensitiveManager", "settings not enable, cancel");
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        if (LJIIIIZZ().isReady()) {
            if (LJIIJJI(LJI().LIZJ)) {
                return Chain.Companion.simple(Unit.INSTANCE);
            }
            BdpLogger.i("SensitiveManager", "使用的资源版本过低，准备释放");
            LJIIIIZZ().releaseACTrie();
            LJIILIIL(Status.NOT_CREATE);
            C0JOR c0jorLJI = LJI();
            c0jorLJI.getClass();
            c0jorLJI.LIZJ = "";
        }
        Status status = Status.DESTROYED;
        if (LIZIZ(status)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current status is ");
            sb.append(status);
            sb.append(", refuse to init service!");
            BdpLogger.w("SensitiveManager", StringBuilderCache.release(sb));
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadServiceIfNeed");
        sb2.append(": check resources ready");
        chainCreate.trace(StringBuilderCache.release(sb2));
        chainCreate.lock(this.e);
        Chain<N> map = chainCreate.map(new ALambdaS230S1100000_11(this, "loadServiceIfNeed", 53));
        map.postOnIO();
        MultiOptional multiOptionalAsMulti = map.asMulti();
        multiOptionalAsMulti.autoPost();
        Chain chainCombine = multiOptionalAsMulti.appendJoin(new ALambdaS948S0100000_11(this, 173)).appendJoin(new ALambdaS948S0100000_11(this, 174)).combine(AFLambdaS424S0000000_11.get$arr$(77));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadServiceIfNeed");
        sb3.append(": build AC start");
        chainCombine.trace(StringBuilderCache.release(sb3));
        Chain map2 = chainCombine.map(new ALambdaS94S0100100_11(this, jCurrentTimeMillis, 3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("loadServiceIfNeed");
        sb4.append(": build AC end");
        map2.trace(StringBuilderCache.release(sb4));
        map2.unlock(this.e);
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 175);
        return map2.catchJava(ErrorCodeEvent.class, new ICnCall() { // from class: X.0HoZ
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final boolean LIZIZ(Status status) {
        boolean z2;
        synchronized (this) {
            if (this.h != status) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        return z2;
    }

    public final boolean LJIIJ(String str) {
        if (isServiceEnable() && !LIZIZ(Status.DESTROYED) && !LJIIIZ().getExemptMicroApps().contains(str)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final boolean isServiceEnableForThis(String str) {
        if (str == null || str.length() == 0 || !LJIIJ(str) || !LJI().LIZ(str)) {
            return false;
        }
        return true;
    }

    public final void LIZ(ArrayList<String> arrayList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear except: ");
        sb.append(arrayList);
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        File[] fileArrListFiles = LJFF().listFiles(new FilenameFilter() { // from class: X.0JOd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String name) {
                Intrinsics.checkNotNullExpressionValue(name, "name");
                return StringsKt__StringsJVMKt.startsWith$default(name, "bdp_word_file_prefix_v1_", false, 2, null);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!arrayList.contains(file.getName())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delete: ");
                    sb2.append(file.getName());
                    BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb2));
                    IOUtils.delete(file);
                }
            }
        }
    }

    public final boolean LJIIJJI(String str) {
        boolean z2;
        boolean z3;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        if (str.compareTo(LJIIIZ().getCorpusMinVersion()) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zIsCorpusVersionValid = FrodoRulesManager.INSTANCE.isCorpusVersionValid(str);
        if (z2 && zIsCorpusVersionValid) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" vs ");
        sb.append(LJIIIZ().getCorpusMinVersion());
        sb.append(": (");
        sb.append(z2);
        sb.append(", ");
        sb.append(zIsCorpusVersionValid);
        sb.append(") -> ");
        sb.append(z3);
        BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        return z3;
    }

    public final void LJIILIIL(Status status) {
        boolean z2;
        synchronized (this) {
            Status status2 = this.h;
            int i = C0JOU.LIZ[status2.ordinal()];
            if (i == 1 ? !(status == Status.CREATING || status == Status.DESTROYED) : !(i == 2 || (i == 3 && (status == Status.DESTROYED || status == Status.NOT_CREATE)))) {
                status = null;
            }
            if (status != null) {
                this.h = status;
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setServiceStatus [");
            sb.append(status2);
            sb.append("] -> [");
            sb.append(status);
            sb.append("]: ");
            sb.append(z2);
            BdpLogger.i("SensitiveManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final String desensitizeText(String str) {
        boolean z2;
        String text = str;
        Intrinsics.checkNotNullParameter(text, "text");
        if (!LJIIIZ().LJIIL) {
            return text;
        }
        try {
            Regex[] regexArr = {f7426t, u, v};
            for (int i = 0; i < 3; i++) {
                for (MatchResult matchResult : Regex.findAll$default(regexArr[i], text, 0, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = matchResult.getValue().substring(0, 6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append(StringsKt__StringsJVMKt.repeat("*", matchResult.getValue().length() - 7));
                    sb.append(StringsKt___StringsKt.last(matchResult.getValue()));
                    text = StringsKt__StringsJVMKt.replace$default(text, matchResult.getValue(), StringBuilderCache.release(sb), false, 4, (Object) null);
                }
            }
            for (MatchResult matchResult2 : Regex.findAll$default(w, text, 0, 2, null)) {
                text = StringsKt__StringsJVMKt.replace$default(text, matchResult2.getValue(), StringsKt__StringsKt.replaceRange((CharSequence) matchResult2.getValue(), 3, 7, (CharSequence) "****").toString(), false, 4, (Object) null);
            }
            for (MatchResult matchResult3 : Regex.findAll$default(x, text, 0, 2, null)) {
                String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(matchResult3.getValue(), '@', (String) null, 2, (Object) null);
                StringBuilder sb2 = StringBuilderCache.get();
                char cFirst = StringsKt___StringsKt.first(strSubstringBefore$default);
                String strRepeat = StringsKt__StringsJVMKt.repeat("*", strSubstringBefore$default.length() - 1);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(cFirst);
                sb3.append(strRepeat);
                sb2.append(StringBuilderCache.release(sb3));
                sb2.append('@');
                sb2.append(StringsKt__StringsKt.substringAfter$default(matchResult3.getValue(), '@', (String) null, 2, (Object) null));
                text = StringsKt__StringsJVMKt.replace$default(text, matchResult3.getValue(), StringBuilderCache.release(sb2), false, 4, (Object) null);
            }
            for (MatchResult matchResult4 : Regex.findAll$default(y, text, 0, 2, null)) {
                String strSubstringBefore$default2 = StringsKt__StringsKt.substringBefore$default(matchResult4.getValue(), '-', (String) null, 2, (Object) null);
                String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(matchResult4.getValue(), '-', (String) null, 2, (Object) null);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strSubstringBefore$default2);
                sb4.append('-');
                String strSubstring2 = strSubstringAfter$default.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb4.append(strSubstring2);
                sb4.append(StringsKt__StringsJVMKt.repeat("*", strSubstringAfter$default.length() - 3));
                text = StringsKt__StringsJVMKt.replace$default(text, matchResult4.getValue(), StringBuilderCache.release(sb4), false, 4, (Object) null);
            }
            for (MatchResult matchResult5 : Regex.findAll$default(z, text, 0, 2, null)) {
                String value = matchResult5.getValue();
                int length = value.length();
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        char cCharAt = value.charAt(i2);
                        if (cCharAt != 24066 && cCharAt != 21439 && cCharAt != 21306 && cCharAt != 26071 && cCharAt != 38215 && cCharAt != 20065) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                int i3 = i2 + 1;
                int iMin = Math.min(matchResult5.getValue().length() - i3, 50);
                text = StringsKt__StringsJVMKt.replace$default(text, matchResult5.getValue(), StringsKt__StringsKt.replaceRange((CharSequence) matchResult5.getValue(), i3, i3 + iMin, (CharSequence) StringsKt__StringsJVMKt.repeat("*", iMin)).toString(), false, 4, (Object) null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return text;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.sec.sen6.sen8", "des10te", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return text;
        }
    }

    public final Chain LJIILJJIL(String str, ArrayList arrayList) {
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncDownloadCorpusFiles");
        sb.append(": start");
        chainCreate.trace(StringBuilderCache.release(sb));
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS51S2200000_11(this, (SensitiveServiceImpl) "syncDownloadCorpusFiles", (String) arrayList, (ArrayList<C0JOY>) str, (String) 8));
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final String decrypt(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            if (str2.length() < 16) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(StringsKt__StringsJVMKt.repeat("0", 16 - str2.length()));
                str2 = StringBuilderCache.release(sb);
            }
            return SafetyUtil.AESDecrypt(str2, str2, str);
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void onMemoryWarning(int i, int i2) {
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMemoryWarning (");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(')');
        chainCreate.trace(StringBuilderCache.release(sb));
        chainCreate.postOnIO();
        chainCreate.map(new ALambdaS38S0102000_11(i, this, i2, 1)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void maskSensitiveWords(List<String> texts, InterfaceC475130IdQ<C477850Iho> callback) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isServiceEnable() && !LIZIZ(Status.DESTROYED)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Chain<Unit> chainLoadServiceIfNeed = loadServiceIfNeed();
            chainLoadServiceIfNeed.runOnIO();
            chainLoadServiceIfNeed.trace("maskSensitiveWords");
            chainLoadServiceIfNeed.map(new ALambdaS40S0300100_11((List) texts, (List<String>) callback, (InterfaceC475130IdQ<C477860Ihp>) jCurrentTimeMillis, (long) this, (SensitiveServiceImpl) 2)).catchCancel(new ALambdaS587S0200000_11((InterfaceC475130IdQ) callback, (InterfaceC475130IdQ<C477860Ihp>) this, (SensitiveServiceImpl) 75)).start();
            return;
        }
        callback.LIZ(null, "service not enabled", false);
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public static boolean LIZJ(File file, String str) {
        ?? r3 = 0;
        if (!file.exists() || !file.isFile() || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        File file2 = new File(str);
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        file2.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(fileInputStream);
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = gZIPInputStream.read(bArr);
                    if (i >= 0) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileInputStream.close();
                        fileOutputStream.close();
                        try {
                            fileInputStream.close();
                            fileOutputStream.close();
                            r3 = 1;
                            return true;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.sen8", "dec3gz", "java/io/IOException", ProfileManager.VERSION);
                            Object[] objArr = new Object[1];
                            objArr[r3] = e;
                            BdpLogger.e("SensitiveManager", objArr);
                            return r3;
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.sec.sen6.sen8", "dec3gz", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SensitiveManager", e2);
                try {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return false;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.sec.sen6.sen8", "dec3gz", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("SensitiveManager", e3);
                    return false;
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                fileOutputStream.close();
                throw th;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.sec.sen6.sen8", "dec3gz", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("SensitiveManager", e4);
                throw th;
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void detectSensitiveWords(List<String> texts, InterfaceC475130IdQ<C477860Ihp> callback) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isServiceEnable() && !LIZIZ(Status.DESTROYED)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Chain<Unit> chainLoadServiceIfNeed = loadServiceIfNeed();
            chainLoadServiceIfNeed.runOnIO();
            chainLoadServiceIfNeed.trace("detectSensitiveWords");
            chainLoadServiceIfNeed.map(new ALambdaS40S0300100_11((List) texts, (List<String>) callback, (InterfaceC475130IdQ<C477860Ihp>) jCurrentTimeMillis, (long) this, (SensitiveServiceImpl) 1)).catchCancel(new ALambdaS587S0200000_11((InterfaceC475130IdQ) callback, (InterfaceC475130IdQ<C477860Ihp>) this, (SensitiveServiceImpl) 74)).start();
            return;
        }
        callback.LIZ(null, "service not enabled", false);
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void updateSalt(String encryptedSalt, String userId) {
        boolean z2;
        String str;
        if (encryptedSalt != null && !StringsKt__StringsKt.isBlank(encryptedSalt)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && userId != null && !StringsKt__StringsKt.isBlank(userId)) {
            String str2 = LJI().LJI;
            if (str2 == null || StringsKt__StringsKt.isBlank(str2) || (str = LJI().LIZ) == null || StringsKt__StringsKt.isBlank(str) || !Intrinsics.areEqual(LJI().LJI, encryptedSalt) || !Intrinsics.areEqual(LJI().LIZ, userId)) {
                C0JOR c0jorLJI = LJI();
                c0jorLJI.getClass();
                Intrinsics.checkNotNullParameter(encryptedSalt, "encryptedSalt");
                Intrinsics.checkNotNullParameter(userId, "userId");
                c0jorLJI.LJI = encryptedSalt;
                c0jorLJI.LIZ = userId;
                this.s.countDown();
                LJIILL();
            }
            BdpLogger.i("SensitiveManager", "updateSalt end");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("empty value: [");
        sb.append(encryptedSalt);
        sb.append(", ");
        sb.append(userId);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("『敏感词检测』服务端返回结果有问题: ");
        sb2.append(strRelease);
        BdpLogger.e("SensitiveManager", StringBuilderCache.release(sb2));
    }

    public static void LIZLLL(JSONArray jSONArray, HashMap map, String str) throws JSONException {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object value = jSONArray.get(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("[\"");
            sb.append(i);
            sb.append("\"]");
            String strRelease = StringBuilderCache.release(sb);
            if (value instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                LIZLLL((JSONArray) value, map, strRelease);
            } else if (value instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                LJ(strRelease, map, (JSONObject) value);
            } else {
                map.put(strRelease, value.toString());
            }
        }
    }

    public static void LJ(String str, HashMap map, JSONObject jSONObject) throws JSONException {
        String string;
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String newKey = itKeys.next();
            Object value = jSONObject.opt(newKey);
            if (str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("[\"");
                sb.append(newKey);
                sb.append("\"]");
                newKey = StringBuilderCache.release(sb);
            }
            if (value instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                Intrinsics.checkNotNullExpressionValue(newKey, "newKey");
                LIZLLL((JSONArray) value, map, newKey);
            } else if (value instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                Intrinsics.checkNotNullExpressionValue(newKey, "newKey");
                LJ(newKey, map, (JSONObject) value);
            } else {
                Intrinsics.checkNotNullExpressionValue(newKey, "newKey");
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                map.put(newKey, string);
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void detectSensitiveWords(final JSONObject rawWords, final String appId, final DetectionCallback callback) {
        Intrinsics.checkNotNullParameter(rawWords, "rawWords");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LJIIJ(appId)) {
            callback.onFail("not enabled");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Chain<Unit> chainLoadServiceIfNeed = loadServiceIfNeed();
        chainLoadServiceIfNeed.runOnIO();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectSensitiveWords for ");
        sb.append(appId);
        chainLoadServiceIfNeed.trace(StringBuilderCache.release(sb));
        chainLoadServiceIfNeed.map(new Function2<Flow, Unit, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl.detectSensitiveWords.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Unit unit) throws JSONException {
                Flow map = flow;
                Unit it = unit;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                if (!SensitiveServiceImpl.this.LJI().LIZ(appId)) {
                    DetectionCallback detectionCallback = callback;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not enabled for ");
                    sb2.append(appId);
                    detectionCallback.onFail(StringBuilderCache.release(sb2));
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    HashMap map2 = new HashMap();
                    SensitiveServiceImpl sensitiveServiceImpl = SensitiveServiceImpl.this;
                    JSONObject jSONObject = rawWords;
                    sensitiveServiceImpl.getClass();
                    SensitiveServiceImpl.LJ("", map2, jSONObject);
                    try {
                        ArrayList<UnisusSecuritySearchResult> arrayList = new ArrayList<>();
                        Iterator it2 = map2.entrySet().iterator();
                        boolean z2 = false;
                        while (it2.hasNext()) {
                            String str = (String) ((Map.Entry) it2.next()).getValue();
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                ArrayList<UnisusSecuritySearchResult> arrayListDetectSensitiveWords = SensitiveServiceImpl.this.LJIIIIZZ().detectSensitiveWords(str);
                                if (!arrayListDetectSensitiveWords.isEmpty()) {
                                    SensitiveServiceImpl.this.q.LIZ(SensitiveTextFrom.PAGE, str, arrayListDetectSensitiveWords);
                                    arrayList.addAll(arrayListDetectSensitiveWords);
                                    z2 = true;
                                }
                            }
                        }
                        System.currentTimeMillis();
                        callback.LIZ(z2, arrayList, null);
                        SensitiveServiceImpl.this.r.increment(z2, true, false, System.currentTimeMillis() - jCurrentTimeMillis2);
                        SensitiveServiceImpl.this.j = true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.SensitiveServiceImpl$detectSensitiveWords$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        callback.onFail(String.valueOf(e.getMessage()));
                    }
                }
                return Unit.INSTANCE;
            }
        }).catchCancel(new ALambdaS587S0200000_11(callback, this, 73)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void detectAndMaskSensitiveWords(final String rawText, final List<String> regexCombo, final boolean z2, final DetectionCallback callback) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(regexCombo, "regexCombo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isServiceEnable()) {
            callback.onFail("not enabled");
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Chain<Unit> chainLoadServiceIfNeed = loadServiceIfNeed();
        chainLoadServiceIfNeed.runOnIO();
        chainLoadServiceIfNeed.trace("detectAndMaskSensitiveWords");
        chainLoadServiceIfNeed.map(new Function2<Flow, Unit, Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl.detectAndMaskSensitiveWords.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Not initialized variable reg: 5, insn: 0x012e: IGET (r1 I:com.bytedance.bdp.app.miniapp.business.security.DetectionCallback) = (r5 I:com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$detectAndMaskSensitiveWords$1) (LINE:34013486) com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl.detectAndMaskSensitiveWords.1.$callback com.bytedance.bdp.app.miniapp.business.security.DetectionCallback, block:B:58:0x0123 */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00b3 A[Catch: Exception -> 0x0122, LOOP:1: B:34:0x00ad->B:36:0x00b3, LOOP_END, TryCatch #0 {Exception -> 0x0122, blocks: (B:3:0x0012, B:5:0x0020, B:7:0x0024, B:8:0x002d, B:10:0x0033, B:17:0x0040, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:23:0x006e, B:24:0x0072, B:26:0x0080, B:32:0x0091, B:33:0x0095, B:34:0x00ad, B:36:0x00b3, B:37:0x00c2, B:38:0x00c6, B:40:0x00cc, B:42:0x00d4, B:44:0x00da, B:45:0x00e9, B:47:0x00f0, B:50:0x00f6, B:52:0x00ff, B:53:0x0103, B:54:0x0111), top: B:61:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00cc A[Catch: Exception -> 0x0122, TryCatch #0 {Exception -> 0x0122, blocks: (B:3:0x0012, B:5:0x0020, B:7:0x0024, B:8:0x002d, B:10:0x0033, B:17:0x0040, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:23:0x006e, B:24:0x0072, B:26:0x0080, B:32:0x0091, B:33:0x0095, B:34:0x00ad, B:36:0x00b3, B:37:0x00c2, B:38:0x00c6, B:40:0x00cc, B:42:0x00d4, B:44:0x00da, B:45:0x00e9, B:47:0x00f0, B:50:0x00f6, B:52:0x00ff, B:53:0x0103, B:54:0x0111), top: B:61:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00f0 A[Catch: Exception -> 0x0122, TryCatch #0 {Exception -> 0x0122, blocks: (B:3:0x0012, B:5:0x0020, B:7:0x0024, B:8:0x002d, B:10:0x0033, B:17:0x0040, B:18:0x0047, B:19:0x0054, B:21:0x005a, B:23:0x006e, B:24:0x0072, B:26:0x0080, B:32:0x0091, B:33:0x0095, B:34:0x00ad, B:36:0x00b3, B:37:0x00c2, B:38:0x00c6, B:40:0x00cc, B:42:0x00d4, B:44:0x00da, B:45:0x00e9, B:47:0x00f0, B:50:0x00f6, B:52:0x00ff, B:53:0x0103, B:54:0x0111), top: B:61:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
            /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl$detectAndMaskSensitiveWords$1] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r20, kotlin.Unit r21) {
                /*
                    Method dump skipped, instructions count: 318
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).catchCancel(new ALambdaS587S0200000_11(callback, this, 72)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SensitiveService
    public final void detectAndReportDetectionResults(AppInfo appInfo, Policy policy, String str, String str2, Integer num, InternalDetectCallback internalDetectCallback) {
        String appId;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String strOptString = null;
        if (appInfo != null && (appId = appInfo.getAppId()) != null && appId.length() != 0 && LJIIJ(appId) && LJI().LIZ(appId)) {
            if (policy != null && (jSONObject = policy.LJI) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("sensitive_word")) != null) {
                strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_EXTRA);
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detectAndReportDetectionResults for ");
            sb.append(appId);
            sb.append(" (");
            sb.append(str);
            sb.append(')');
            chainCreate.trace(StringBuilderCache.release(sb));
            chainCreate.join(new ALambdaS230S1100000_11(str2, this, 52)).map(new ALambdaS18S2400000_11(this, num, str, appInfo, strOptString, internalDetectCallback, 0)).start();
            return;
        }
        if (internalDetectCallback != null) {
            internalDetectCallback.onResult(null, null);
        }
    }
}
