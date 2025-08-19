package com.tt.miniapp.trust.order;

import O.O;
import X.C2227871C1m;
import X.C2227881C1n;
import X.C2227891C1o;
import X.C2227911C1q;
import X.C2227941C1t;
import X.C2227961C1v;
import X.C2227971C1w;
import X.C474850Icy;
import X.C478710IjC;
import X.C478720IjD;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCanComment;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsCanCommentOrderList;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS461S0000000_47;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OrderCommentConfig {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OrderCommentConifg";
    public static final String SP_NAME = "order_comment_config";
    public static final Lazy<Application> applicationContext$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(820));
    public static final Lazy<SharedPreferences> getSp$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(140));
    public static final Lazy<Companion.SettingModel> settingsConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(141));

    public static final class Companion {
        public final void clearAllRecord() {
            getGetSp().edit().clear().apply();
        }

        public final Application getApplicationContext() {
            return OrderCommentConfig.applicationContext$delegate.getValue();
        }

        public final SharedPreferences getGetSp() {
            SharedPreferences value = OrderCommentConfig.getSp$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-getSp>(...)");
            return value;
        }

        public final SettingModel getSettingsConfig() {
            return OrderCommentConfig.settingsConfig$delegate.getValue();
        }

        public static final class OrderInfoRecord {
            public final long timeStamp;

            public OrderInfoRecord(long j) {
                this.timeStamp = j;
            }
        }

        public final void removeRecord(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            getGetSp().edit().remove(appId).apply();
        }

        private final UserInfoRecord getUserInfoRecord(String str) {
            String string = getGetSp().getString(str, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            try {
                Intrinsics.checkNotNull(string);
                JSONObject jSONObject = new JSONObject(string);
                return new UserInfoRecord(jSONObject.optInt("count"), jSONObject.optLong("timeStamp"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.tru.ord.ord8", "gusirec", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e(OrderCommentConfig.TAG, th);
                return null;
            }
        }

        public final void recordOrderCommentUserInfoIfNeed(String str) throws JSONException {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String uid = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str).userId;
            if (TextUtils.isEmpty(uid)) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(uid, "uid");
            UserInfoRecord userInfoRecord = getUserInfoRecord(uid);
            if (userInfoRecord != null) {
                OrderCommentConfig.Companion.recordOrderCommentUserInfo(uid, userInfoRecord.count + 1, userInfoRecord.timeStamp);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            OrderCommentConfig.Companion.recordOrderCommentUserInfo(uid, 1, System.currentTimeMillis() / 1000);
        }

        public static final class UserInfoRecord {
            public final int count;
            public final long timeStamp;

            public UserInfoRecord(int i, long j) {
                this.count = i;
                this.timeStamp = j;
            }
        }

        /* loaded from: classes4.dex */
        public static final class CommentInfo {
            public final long orderSystem;
            public final String title;

            public CommentInfo(String title, long j) {
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
                this.orderSystem = j;
            }
        }

        private final boolean canOrderHasCommentCard(long j, long j2) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j3 = 3600;
            long j4 = 24;
            if (jCurrentTimeMillis - j >= getSettingsConfig().orderWithIn * j3 * j4) {
                return false;
            }
            if (j2 != -1 && jCurrentTimeMillis - j2 <= getSettingsConfig().orderTimes * j3 * j4) {
                return false;
            }
            return true;
        }

        private final void recordOrderCommentOrderInfo(String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timeStamp", System.currentTimeMillis() / 1000);
            SharedPreferences.Editor editorEdit = getGetSp().edit();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("--");
            sb.append(str2);
            editorEdit.putString(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        }

        private final OrderInfoRecord getOrderInfoRecord(String str, String str2) {
            SharedPreferences getSp = getGetSp();
            new StringBuilder();
            String string = getSp.getString(O.C(str, "--", str2), "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            try {
                Intrinsics.checkNotNull(string);
                return new OrderInfoRecord(new JSONObject(string).optLong("timeStamp"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.tru.ord.ord8", "gordirec", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e(OrderCommentConfig.TAG, th);
                return null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x009c A[PHI: r2
          0x009c: PHI (r2v4 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String) binds: [B:35:0x009a, B:33:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ab A[PHI: r2
          0x00ab: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:35:0x009a, B:37:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.tt.miniapp.trust.order.OrderCommentConfig.Companion.CommentInfo getCanCommentOrder(com.bytedance.bdp.appbase.context.BdpAppContext r13, java.lang.String r14) throws org.json.JSONException, java.lang.InterruptedException {
            /*
                r12 = this;
                java.lang.String r0 = "bdpAppContext"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                com.bytedance.bdp.appbase.core.IAppInfo r0 = r13.getAppInfo()
                java.lang.String r5 = r0.getAppId()
                com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
                java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService> r0 = com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService.class
                com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
                com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService r0 = (com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService) r0
                com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo r0 = r0.getUserInfo(r5)
                java.lang.String r4 = r0.userId
                boolean r0 = android.text.TextUtils.isEmpty(r5)
                r11 = 0
                if (r0 != 0) goto Lb6
                boolean r0 = android.text.TextUtils.isEmpty(r4)
                if (r0 != 0) goto Lb6
                java.lang.String r0 = "uid"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                com.tt.miniapp.trust.order.OrderCommentConfig$Companion$UserInfoRecord r0 = r12.getUserInfoRecord(r4)
                if (r0 == 0) goto L44
                com.tt.miniapp.trust.order.OrderCommentConfig$Companion r3 = com.tt.miniapp.trust.order.OrderCommentConfig.Companion
                int r2 = r0.count
                long r0 = r0.timeStamp
                boolean r0 = r3.canUserHasCommentCard(r4, r2, r0)
                if (r0 != 0) goto L44
                return r11
            L44:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                java.util.List r10 = r12.getCanCommentOrderIdCandidate(r5, r4, r14)
                int r1 = r10.size()
                r0 = 3
                int r9 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
                if (r9 != 0) goto L57
                return r11
            L57:
                r8 = 0
            L58:
                if (r8 >= r9) goto Lb6
                java.lang.Object r7 = r10.get(r8)
                X.1C1o r7 = (X.C2227891C1o) r7
                X.1C1p r0 = r7.LIZ
                if (r0 == 0) goto Lb4
                java.lang.String r6 = r0.LIZ
            L66:
                boolean r0 = android.text.TextUtils.isEmpty(r6)
                if (r0 != 0) goto Lb1
                X.1C1u r0 = r7.LIZIZ
                if (r0 == 0) goto Lb1
                java.lang.Long r0 = r0.LIZIZ
                if (r0 == 0) goto Lb1
                com.tt.miniapp.trust.order.OrderCommentConfig$Companion r4 = com.tt.miniapp.trust.order.OrderCommentConfig.Companion
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                long r2 = r0.longValue()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                com.tt.miniapp.trust.order.OrderCommentConfig$Companion$OrderInfoRecord r0 = r4.getOrderInfoRecord(r5, r6)
                if (r0 == 0) goto Lae
                long r0 = r0.timeStamp
            L88:
                boolean r0 = r4.canOrderHasCommentCard(r2, r0)
                if (r0 == 0) goto Lb1
                com.tt.miniapp.trust.order.OrderCommentConfig$Companion$CommentInfo r3 = new com.tt.miniapp.trust.order.OrderCommentConfig$Companion$CommentInfo
                X.1C1p r0 = r7.LIZ
                if (r0 == 0) goto L98
                java.lang.String r2 = r0.LIZIZ
                if (r2 != 0) goto L9c
            L98:
                java.lang.String r2 = ""
                if (r0 == 0) goto Lab
            L9c:
                java.lang.Long r0 = r0.LIZJ
                if (r0 == 0) goto Lab
                long r0 = r0.longValue()
            La4:
                r3.<init>(r2, r0)
                r4.recordOrderCommentOrderInfo(r5, r6)
                return r3
            Lab:
                r0 = 0
                goto La4
            Lae:
                r0 = -1
                goto L88
            Lb1:
                int r8 = r8 + 1
                goto L58
            Lb4:
                r6 = r11
                goto L66
            Lb6:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.trust.order.OrderCommentConfig.Companion.getCanCommentOrder(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String):com.tt.miniapp.trust.order.OrderCommentConfig$Companion$CommentInfo");
        }

        private final boolean canUserHasCommentCard(String str, int i, long j) throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jCurrentTimeMillis - j > getSettingsConfig().userInterval * 3600 * 24) {
                recordOrderCommentUserInfo(str, 0, jCurrentTimeMillis);
            } else if (getSettingsConfig().userTimes <= i) {
                return false;
            }
            return true;
        }

        private final void recordOrderCommentUserInfo(String str, int i, long j) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", i);
            jSONObject.put("timeStamp", j);
            getGetSp().edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.CountDownLatch] */
        /* JADX WARN: Type inference failed for: r0v14, types: [T, java.util.concurrent.CountDownLatch] */
        private final List<C2227891C1o> getCanCommentOrderIdCandidate(String str, String str2, final String str3) throws InterruptedException {
            ArrayList arrayList = new ArrayList();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new CountDownLatch(0);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (!TextUtils.isEmpty(str3)) {
                objectRef.element = new CountDownLatch(1);
                C2227871C1m c2227871C1m = new C2227871C1m();
                c2227871C1m.LIZIZ = str;
                c2227871C1m.LIZ = str3;
                c2227871C1m.LIZJ = Long.valueOf(Long.parseLong(str2));
                Chain<NetResult<C2227961C1v>> chainLIZ = new AbsCanComment().LIZ(new C2227881C1n(c2227871C1m));
                chainLIZ.runOnIO();
                Chain<N> map = chainLIZ.map(new Function2<Flow, NetResult<C2227961C1v>, Unit>() { // from class: com.tt.miniapp.trust.order.OrderCommentConfig$Companion$getCanCommentOrderIdCandidate$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.1C1o] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, NetResult<C2227961C1v> netResult) throws JSONException {
                        Flow map2 = flow;
                        NetResult<C2227961C1v> result = netResult;
                        Intrinsics.checkNotNullParameter(map2, "$this$map");
                        Intrinsics.checkNotNullParameter(result, "result");
                        C2227961C1v c2227961C1v = result.data;
                        if (c2227961C1v != null && Intrinsics.areEqual(c2227961C1v.LIZ, Boolean.TRUE)) {
                            objectRef2.element = new C2227891C1o(new JSONObject());
                            C2227891C1o c2227891C1o = objectRef2.element;
                            if (c2227891C1o != null) {
                                JSONObject jSONObjectPut = new JSONObject().put("out_order_no", str3).put(MiPushMessage.KEY_TITLE, c2227961C1v.LIZJ).put("order_system", c2227961C1v.LIZLLL);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\"out_or…stem\", model.ordersystem)");
                                c2227891C1o.LIZ = C2227911C1q.LIZ(jSONObjectPut);
                            }
                            C2227891C1o c2227891C1o2 = objectRef2.element;
                            if (c2227891C1o2 != null) {
                                JSONObject jSONObjectPut2 = new JSONObject().put("can_comment", true).put("can_comment_time", c2227961C1v.LIZIZ);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject().put(\"can_co…e\", model.cancommenttime)");
                                c2227891C1o2.LIZIZ = C2227941C1t.LIZ(jSONObjectPut2);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                final AFLambdaS461S0000000_47 aFLambdaS461S0000000_47 = AFLambdaS461S0000000_47.get$arr$(2);
                map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.trust.order.OrderCommentConfig$Companion$getCanCommentOrderIdCandidate$$inlined$catch$1
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final R call(Throwable param, Flow flow) {
                        Function2 function2 = aFLambdaS461S0000000_47;
                        Intrinsics.checkNotNullExpressionValue(flow, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return (R) function2.invoke(flow, param);
                    }
                }).certain(new ALambdaS998S0100000_11(objectRef, (Ref.ObjectRef<C474850Icy>) 85)).start();
            }
            C478720IjD c478720IjD = new C478720IjD();
            c478720IjD.LIZ = str;
            c478720IjD.LIZIZ = Long.valueOf(Long.parseLong(str2));
            c478720IjD.LIZJ = Boolean.TRUE;
            Chain<NetResult<C2227971C1w>> chainLIZ2 = new AbsCanCommentOrderList().LIZ(new C478710IjC(c478720IjD));
            chainLIZ2.runOnIO();
            Chain<N> map2 = chainLIZ2.map(new ALambdaS983S0100000_47(arrayList, (ArrayList<C2227891C1o>) 18));
            final AFLambdaS461S0000000_47 aFLambdaS461S0000000_472 = AFLambdaS461S0000000_47.get$arr$(3);
            map2.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.trust.order.OrderCommentConfig$Companion$getCanCommentOrderIdCandidate$$inlined$catch$2
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final R call(Throwable param, Flow flow) {
                    Function2 function2 = aFLambdaS461S0000000_472;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return (R) function2.invoke(flow, param);
                }
            }).getOrNull();
            try {
                ((CountDownLatch) objectRef.element).await(500L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tru.ord.ord8", "gcancom1ordidcan10", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(OrderCommentConfig.TAG, e);
            }
            T t2 = objectRef2.element;
            if (t2 != 0) {
                Intrinsics.checkNotNull(t2);
                arrayList.add(0, t2);
            }
            return arrayList;
        }

        public static final class SettingModel {
            public final long orderTimes;
            public final long orderWithIn;
            public final long userInterval;
            public final long userTimes;

            public SettingModel(long j, long j2, long j3, long j4) {
                this.userInterval = j;
                this.userTimes = j2;
                this.orderWithIn = j3;
                this.orderTimes = j4;
            }
        }
    }
}
