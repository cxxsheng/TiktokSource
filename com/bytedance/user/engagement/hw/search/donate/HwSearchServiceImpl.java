package com.bytedance.user.engagement.hw.search.donate;

import X.C440780HAb;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463140HzB;
import X.C463490Hzk;
import X.C463550Hzq;
import Y.ARunnableS8S1110000_10;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl;
import com.bytedance.user.engagement.hw.search.donate.model.ServerCommandType;
import com.bytedance.user.engagement.hw.search.donate.service.impl.HwFusionSearchServiceImpl;
import com.bytedance.user.engagement.hw.search.donate.service.impl.HwSearchDonationHistoryServiceImpl;
import com.bytedance.user.engagement.hw.search.donate.service.impl.SearchIndexDataRequestServiceImpl;
import com.bytedance.user.engagement.service.HwSearchService;
import com.ss.android.common.util.ToolUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class HwSearchServiceImpl implements HwSearchService, OnDataUpdateListener {
    public static boolean mHasDonated;
    public static final HwSearchServiceImpl INSTANCE = new HwSearchServiceImpl();
    public static final AtomicBoolean mHasInitEd = new AtomicBoolean(false);

    @Override // com.bytedance.user.engagement.service.HwSearchService
    public void init() {
        if (mHasInitEd.getAndSet(true)) {
            return;
        }
        if (!ToolUtils.isMainProcess(C463110Hz8.LIZIZ())) {
            C463080Hz5.LIZ("HwSearchService", "[init]cur is not main process,do nothing");
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2429811(null), 3, null);
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl$init$1", f = "HwSearchServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl$init$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2429811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2429811(Continuation<? super C2429811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HwSearchServiceImpl.this.new C2429811(continuation);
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
                C463080Hz5.LIZ("HwSearchService", "[init]");
                if (!SettingsServiceImpl.LIZ.LIZIZ().LJLLL()) {
                    C463080Hz5.LIZ("HwSearchService", "[init]not register sync business because  enableHwSearchDonation is false");
                    return Unit.INSTANCE;
                }
                if (!HwFusionSearchServiceImpl.LIZ.LJFF()) {
                    C463080Hz5.LIZ("HwSearchService", "[donate]not register sync business because cur device not support hw search");
                    return Unit.INSTANCE;
                }
                C463080Hz5.LIZ("HwSearchService", "[init]register sync business");
                SyncBiz.Builder builder = new SyncBiz.Builder(1831L);
                builder.addOnUpdateListener(HwSearchServiceImpl.this);
                SyncSDK.registerBusiness(builder.build());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl$donate$1", f = "HwSearchServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl$donate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $forceRequest;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$forceRequest = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$forceRequest, continuation);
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
                if (!SettingsServiceImpl.LIZ.LIZIZ().LJLLL()) {
                    C463080Hz5.LIZ("HwSearchService", "[donate]do nothing because  settings of enableHwSearchDonation is false");
                    return Unit.INSTANCE;
                }
                if (!HwFusionSearchServiceImpl.LIZ.LJFF()) {
                    C463080Hz5.LIZ("HwSearchService", "[donate]do nothing because cur device not support hw search");
                    return Unit.INSTANCE;
                }
                HwSearchDonationHistoryServiceImpl hwSearchDonationHistoryServiceImpl = HwSearchDonationHistoryServiceImpl.LIZ;
                if (!HwSearchDonationHistoryServiceImpl.LIZLLL().LIZJ()) {
                    C463080Hz5.LJ("HwSearchDonationHistoryServiceImpl", "[deleteAllExpirationIndexData]do nothing because settings of  autoDeleteExpiredHwSearchData is false");
                } else {
                    C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", "[deleteAllExpirationIndexData]start delete");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SQLiteDatabase sQLiteDatabaseLJ = hwSearchDonationHistoryServiceImpl.LJ();
                    if (!sQLiteDatabaseLJ.isOpen()) {
                        C463080Hz5.LJ("HwSearchDonationHistoryServiceImpl", "[deleteAllExpirationIndexData]db is not open,insert failed");
                    } else {
                        try {
                            hwSearchDonationHistoryServiceImpl.LIZIZ(sQLiteDatabaseLJ, jCurrentTimeMillis);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.hws", "delalexp11indd", "java/lang/Throwable", ProfileManager.VERSION);
                            C463080Hz5.LIZIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]error when deleteAllExpirationIndexData:", th.getLocalizedMessage()));
                        }
                    }
                }
                SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(this.$forceRequest, null, "request_server");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
    public void onDataUpdate(ISyncClient.Data data) throws JSONException {
        final ServerCommandType serverCommandType;
        if (data != null) {
            byte[] bArr = data.data;
            Intrinsics.checkNotNullExpressionValue(bArr, "it.data");
            String str = new String(bArr, Charsets.UTF_8);
            C463080Hz5.LIZ("HwSearchService", Intrinsics.stringPlus("[onSyncDataUpdate]syncData is ", str));
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("command_type", -1);
            final String strOptString = jSONObject.optString("unique_identifier");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("effective_brand");
            final String strOptString2 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
            ServerCommandType.Companion.getClass();
            ServerCommandType[] serverCommandTypeArrValues = ServerCommandType.values();
            int length = serverCommandTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    serverCommandType = serverCommandTypeArrValues[i];
                    i++;
                    if (serverCommandType.getValue() == iOptInt) {
                        break;
                    }
                } else {
                    serverCommandType = ServerCommandType.Unknown;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onSyncDataUpdate]serverCommandType:");
            sb.append(serverCommandType);
            sb.append(",effectiveBrand:");
            sb.append(jSONArrayOptJSONArray);
            sb.append(",uniqueIdentifier:");
            sb.append((Object) strOptString);
            sb.append(",extra:");
            sb.append((Object) strOptString2);
            C463080Hz5.LIZ("HwSearchService", StringBuilderCache.release(sb));
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                int i2 = 0;
                while (i2 < length2) {
                    int i3 = i2 + 1;
                    Object obj = jSONArrayOptJSONArray.get(i2);
                    if (obj != null) {
                        String BRAND = Build.BRAND;
                        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = BRAND.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        if (TextUtils.equals((String) obj, lowerCase)) {
                            C463080Hz5.LIZ("HwSearchService", "[onSyncDataUpdate]brand match");
                        } else {
                            i2 = i3;
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onSyncDataUpdate]cur device is not match match effectiveBrandArray ,do nothing,cur brand is ");
                String BRAND2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND2, "BRAND");
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = BRAND2.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                sb2.append(lowerCase2);
                sb2.append(",effectiveBrandArray is ");
                sb2.append(jSONArrayOptJSONArray);
                C463080Hz5.LJ("HwSearchService", StringBuilderCache.release(sb2));
                return;
            }
            C440780HAb.LIZIZ().LIZJ(new Runnable() { // from class: X.0Hzv
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    HwSearchServiceImpl.m642onDataUpdate$lambda2$lambda1(serverCommandType, strOptString, strOptString2);
                }
            }, 0L);
        }
    }

    @Override // com.bytedance.user.engagement.service.HwSearchService
    public void donate(C463140HzB deviceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        C463110Hz8 c463110Hz8 = C463110Hz8.LIZ;
        if (!ToolUtils.isMainProcess(C463110Hz8.LIZIZ())) {
            C463080Hz5.LIZ("HwSearchService", "[donate]cur is not main process,do nothing");
            return;
        }
        C463080Hz5.LIZ("HwSearchService", "start donate");
        c463110Hz8.LJFF(deviceInfo);
        if (mHasDonated && !z) {
            C463080Hz5.LIZ("HwSearchService", "not donate because mHasDonated is true and  forceRequest is false");
        } else {
            mHasDonated = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(z, null), 2, null);
        }
    }

    /* renamed from: onDataUpdate$lambda-2$lambda-1, reason: not valid java name */
    public static final void m642onDataUpdate$lambda2$lambda1(ServerCommandType serverCommandType, String uniqueIdentifier, String extra) throws JSONException {
        Intrinsics.checkNotNullParameter(serverCommandType, "$serverCommandType");
        int i = C463550Hzq.LIZ[serverCommandType.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                C463080Hz5.LJ("HwSearchService", "[onSyncDataUpdate]unknown serverCommandType,do nothing");
                return;
            }
            HwFusionSearchServiceImpl hwFusionSearchServiceImpl = HwFusionSearchServiceImpl.LIZ;
            Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "uniqueIdentifier");
            Intrinsics.checkNotNullExpressionValue(extra, "extra");
            hwFusionSearchServiceImpl.LIZLLL(serverCommandType, uniqueIdentifier, extra);
            return;
        }
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(true, null, "server_command_request_server");
    }

    @Override // com.bytedance.user.engagement.service.HwSearchService
    public void onItemClickEd(String schema, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemClickEd,schema：");
        sb.append(schema);
        sb.append(" inInstallFromSearch:");
        sb.append(z);
        sb.append(" extraParams:");
        sb.append(jSONObject);
        C463080Hz5.LIZ("HwSearchService", StringBuilderCache.release(sb));
        C440780HAb.LIZIZ().LIZJ(new ARunnableS8S1110000_10(schema, jSONObject, z, 0), 0L);
    }

    /* renamed from: onItemClickEd$lambda-0, reason: not valid java name */
    public static final void m643onItemClickEd$lambda0(JSONObject jSONObject, String schema, boolean z) throws JSONException {
        String queryParameter;
        Uri uri;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(schema, "$schema");
        String str = "";
        try {
            uri = Uri.parse(schema);
            queryParameter = uri.getQueryParameter("gd_label");
        } catch (Throwable th) {
            th = th;
            queryParameter = "";
        }
        if (queryParameter != null) {
            try {
                queryParameter2 = uri.getQueryParameter("item_id");
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.hws1", "oitcled$", "java/lang/Throwable", ProfileManager.VERSION);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("error_msg", Intrinsics.stringPlus("error when parse params:", th.getLocalizedMessage()));
                C463490Hzk.a.onClickEvent(str, queryParameter, z, schema, jSONObject);
                return;
            }
            if (queryParameter2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            str = queryParameter2;
            C463490Hzk.a.onClickEvent(str, queryParameter, z, schema, jSONObject);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
