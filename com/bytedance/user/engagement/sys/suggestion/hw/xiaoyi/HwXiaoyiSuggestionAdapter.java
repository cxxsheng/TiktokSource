package com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi;

import X.AbstractC404640Fn1;
import X.C0HI4;
import X.C0I00;
import X.C0I03;
import X.C0I0D;
import X.C0I0E;
import X.C0I0H;
import X.C0I0K;
import X.C0I0O;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463470Hzi;
import X.C463480Hzj;
import X.C463640Hzz;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.exception.DataInvalidException;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter;
import com.bytedance.user.engagement.sys.suggestion.model.DonateType;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.kit.awareness.Awareness;
import com.huawei.hms.kit.awareness.DonateClient;
import com.huawei.hms.kit.awareness.donate.ServiceOpenIdResponse;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class HwXiaoyiSuggestionAdapter implements C0I03 {
    public static final HwXiaoyiSuggestionAdapter INSTANCE = new HwXiaoyiSuggestionAdapter();

    @Override // X.C0I03
    public SysSuggestionService.SuggestionType getSuggestionType() {
        return SysSuggestionService.SuggestionType.HW_XIAOYI;
    }

    @Override // X.C0I03
    public void init() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.C0I03
    public boolean isAvailable() {
        if (!C0HI4.LJIIIIZZ()) {
            C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", "[isAvailable]not available because cur is not harmony device");
            return false;
        }
        return C463470Hzi.LIZ(this);
    }

    @Override // X.C0I03
    public C463480Hzj getDeviceToken(boolean z) {
        return (C463480Hzj) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(z, null), 1, null);
    }

    @Override // X.C0I03
    public void initDeviceToken(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C0I03
    public boolean isServiceEnable(String serviceName) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return false;
    }

    @Override // X.C0I03
    public void sendEventToSDK(AbstractC404640Fn1 event) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.C0I03
    public void setFeatureProvider(C0I0K provider) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // X.C0I03
    public void setServiceCardLifecycleCallback(C0I0D lifecycleCallback) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(lifecycleCallback, "lifecycleCallback");
    }

    private final C0I00 donationEventDataInternal(JSONObject jSONObject) {
        C463080Hz5.LJ("HwXiaoyiSuggestionAdapter", "[donationEventDataInternal]return true because cur is not implement hw xiaoyi event donation");
        return new C0I00(false, getSuggestionType(), null, null, null, 103, "not implement", null, 156);
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$getDeviceToken$1", f = "HwXiaoyiSuggestionAdapter.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$getDeviceToken$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C463480Hzj>, Object> {
        public final /* synthetic */ boolean $refreshToken;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$refreshToken = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$refreshToken, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C463480Hzj> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                HwXiaoyiSuggestionAdapter hwXiaoyiSuggestionAdapter = HwXiaoyiSuggestionAdapter.INSTANCE;
                boolean z = this.$refreshToken;
                this.label = 1;
                obj = hwXiaoyiSuggestionAdapter.getDeviceTokenInternal(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$donation$2", f = "HwXiaoyiSuggestionAdapter.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$donation$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0I0E $callback;
        public final /* synthetic */ Map<String, String> $eventExtraParam;
        public final /* synthetic */ JSONObject $itemSuggestionObj;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JSONObject jSONObject, Map<String, String> map, C0I0E c0i0e, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$itemSuggestionObj = jSONObject;
            this.$eventExtraParam = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$itemSuggestionObj, this.$eventExtraParam, null, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                HwXiaoyiSuggestionAdapter hwXiaoyiSuggestionAdapter = HwXiaoyiSuggestionAdapter.INSTANCE;
                JSONObject itemSuggestionObj = this.$itemSuggestionObj;
                Intrinsics.checkNotNullExpressionValue(itemSuggestionObj, "itemSuggestionObj");
                this.label = 1;
                obj = hwXiaoyiSuggestionAdapter.shareIntentInternal(itemSuggestionObj, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0I00 c0i00 = (C0I00) obj;
            C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[donation]shareIntentResult:", c0i00));
            c0i00.LJII = this.$eventExtraParam;
            HwXiaoyiSuggestionAdapter.INSTANCE.handleResult(c0i00, null);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$getDeviceTokenInternal$2", f = "HwXiaoyiSuggestionAdapter.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter$getDeviceTokenInternal$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2429822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C463480Hzj>, Object> {
        public final /* synthetic */ Ref.BooleanRef $updateToken;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2429822(Ref.BooleanRef booleanRef, Continuation<? super C2429822> continuation) {
            super(2, continuation);
            this.$updateToken = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2429822(this.$updateToken, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C463480Hzj> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef = this.$updateToken;
                this.L$0 = booleanRef;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                Task<ServiceOpenIdResponse> serviceOpenId = Awareness.getDonateClient(C463110Hz8.LIZIZ()).setAgreePrivacy(true).getServiceOpenId(booleanRef.element);
                serviceOpenId.addOnSuccessListener(new OnSuccessListener() { // from class: X.0I13
                    @Override // com.huawei.hmf.tasks.OnSuccessListener
                    public final void onSuccess(Object obj2) {
                        String sid = ((ServiceOpenIdResponse) obj2).getSidStatus().getSid();
                        C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[getDeviceTokenInternal]sid:", sid));
                        CancellableContinuation<C463480Hzj> cancellableContinuation = cancellableContinuationImpl;
                        C463480Hzj c463480Hzj = new C463480Hzj(HwXiaoyiSuggestionAdapter.INSTANCE.getSuggestionType(), true, sid, null, 8);
                        Result.m1866constructorimpl(c463480Hzj);
                        cancellableContinuation.resumeWith(c463480Hzj);
                    }
                });
                serviceOpenId.addOnFailureListener(new OnFailureListener() { // from class: X.0I12
                    @Override // com.huawei.hmf.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        C463080Hz5.LIZIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[getDeviceTokenInternal]error when get sid:", exc));
                        CancellableContinuation<C463480Hzj> cancellableContinuation = cancellableContinuationImpl;
                        C463480Hzj c463480Hzj = new C463480Hzj(HwXiaoyiSuggestionAdapter.INSTANCE.getSuggestionType(), false, null, String.valueOf(exc.getLocalizedMessage()), 4);
                        Result.m1866constructorimpl(c463480Hzj);
                        cancellableContinuation.resumeWith(c463480Hzj);
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    private final boolean updateForceUpdateDeviceToken(boolean z) throws JSONException {
        if (!z) {
            return false;
        }
        String strLJLIIL = SettingsServiceImpl.LIZ.LIZ().LJLIIL();
        if (!TextUtils.isEmpty(strLJLIIL)) {
            JSONArray jSONArray = new JSONArray(strLJLIIL);
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                Object obj = jSONArray.get(i);
                if (obj != null) {
                    JSONObject jSONObject = (JSONObject) obj;
                    int iOptInt = jSONObject.optInt("suggestion_type", SysSuggestionService.SuggestionType.Unknown.getValue());
                    String strOptString = jSONObject.optString("token", "");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[updateForceUpdateDeviceToken]get last token,suggestionTypeValue:");
                    sb.append(iOptInt);
                    sb.append(",token:");
                    sb.append((Object) strOptString);
                    C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", StringBuilderCache.release(sb));
                    if (iOptInt == SysSuggestionService.SuggestionType.HW_XIAOYI.getValue() && !TextUtils.isEmpty(strOptString)) {
                        return z;
                    }
                    i = i2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            }
        }
        return false;
    }

    @Override // X.C0I03
    public void clearPicCache(String featureName, List<String> list) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
    }

    @Override // X.C0I03
    public String convertUriWithCardInfo(ServiceCard card, String uriString) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        return "";
    }

    @Override // X.C0I03
    public void dispatchCardClick(Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public final void handleResult(C0I00 c0i00, C0I0E c0i0e) throws JSONException {
        C463640Hzz.a.LJJ(c0i00);
        if (c0i00.LIZ) {
            if (c0i0e != null) {
                c0i0e.onSuccess();
            }
        } else {
            if (c0i0e == null) {
                return;
            }
            c0i0e.onFailure();
        }
    }

    public final Object getDeviceTokenInternal(boolean z, Continuation<? super C463480Hzj> continuation) {
        C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", "[getDeviceTokenInternal]");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = updateForceUpdateDeviceToken(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getDeviceTokenInternal]update forceUpdateDeviceToken from ");
        sb.append(z);
        sb.append(" to ");
        sb.append(booleanRef.element);
        C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", StringBuilderCache.release(sb));
        return TimeoutKt.withTimeout(5000L, new C2429822(booleanRef, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0I0E] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.bytedance.user.engagement.sys.suggestion.hw.xiaoyi.HwXiaoyiSuggestionAdapter] */
    @Override // X.C0I03
    public void donation(JSONArray data, C0I0E c0i0e) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        HwXiaoyiSuggestionAdapter arrayList = new ArrayList();
        C0I0E length = data.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(JSONArrayProtectorUtils.getJSONObject(data, i));
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02ZV
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(JSONObjectProtectorUtils.getInt((JSONObject) t2, "priority")), Integer.valueOf(JSONObjectProtectorUtils.getInt((JSONObject) t3, "priority")));
                }
            });
        }
        C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[donation]donation data is :", arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JSONObject itemSuggestionObj = (JSONObject) it.next();
            try {
                length = c0i0e;
                arrayList = this;
                String string = JSONObjectProtectorUtils.getString(itemSuggestionObj, "data_type");
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data_type", string));
                if (!TextUtils.equals(string, "intent")) {
                    if (TextUtils.equals(string, "event")) {
                        Intrinsics.checkNotNullExpressionValue(itemSuggestionObj, "itemSuggestionObj");
                        C0I00 c0i00DonationEventDataInternal = arrayList.donationEventDataInternal(itemSuggestionObj);
                        C463080Hz5.LIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[donation]donationEventDataInternal:", c0i00DonationEventDataInternal));
                        c0i00DonationEventDataInternal.LJII = mapMapOf;
                        arrayList.handleResult(c0i00DonationEventDataInternal, length);
                    } else {
                        C463080Hz5.LIZIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[donation]donation failed because dataType is invalid:", string));
                        arrayList.handleResult(new C0I00(false, arrayList.getSuggestionType(), null, null, itemSuggestionObj.optString("identifier"), 101, "invalid data type", mapMapOf, 12), length);
                    }
                } else {
                    BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass2(itemSuggestionObj, mapMapOf, length, null), 1, null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.hw.xia.HwXiaoyiSuggestionAdapter", "donation", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("HwXiaoyiSuggestionAdapter", "[donation]error when donation ", th);
                SysSuggestionService.SuggestionType suggestionType = arrayList.getSuggestionType();
                String strOptString = itemSuggestionObj.optString("identifier");
                String localizedMessage = th.getLocalizedMessage();
                Intrinsics.checkNotNullExpressionValue(localizedMessage, "e.localizedMessage");
                arrayList.handleResult(new C0I00(false, suggestionType, null, null, strOptString, 103, localizedMessage, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data_type", itemSuggestionObj.optString("data_type"))), 12), length);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.util.List] */
    public final Object shareIntentInternal(JSONObject jSONObject, Continuation<? super C0I00> continuation) {
        Context contextLIZIZ = C463110Hz8.LIZIZ();
        C0I0O c0i0o = (C0I0O) GsonUtils.LIZ(C0I0O.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        DonateClient agreePrivacy = Awareness.getDonateClient(contextLIZIZ).setAgreePrivacy(true);
        if (c0i0o == null) {
            return new C0I00(false, getSuggestionType(), null, null, null, 101, "empty insightIntent", null, 156);
        }
        try {
            c0i0o.LIZ();
            if (c0i0o.LIZJ() == DonateType.INSERT) {
                return TimeoutKt.withTimeout(5000L, new HwXiaoyiSuggestionAdapter$shareIntentInternal$2$1(agreePrivacy, c0i0o, null), continuation);
            }
            if (c0i0o.LIZJ() == DonateType.DELETE) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = CollectionsKt__CollectionsKt.emptyList();
                if (!TextUtils.isEmpty(c0i0o.LIZLLL())) {
                    objectRef.element = StringsKt__StringsKt.split$default((CharSequence) c0i0o.LIZLLL(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                }
                return TimeoutKt.withTimeout(5000L, new HwXiaoyiSuggestionAdapter$shareIntentInternal$2$2(objectRef, agreePrivacy, c0i0o, null), continuation);
            }
            return new C0I00(false, INSTANCE.getSuggestionType(), null, c0i0o.LJ(), c0i0o.LIZLLL(), 101, Intrinsics.stringPlus("invalid donate type:", c0i0o.LIZJ()), null, 132);
        } catch (DataInvalidException e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.hw.xia.HwXiaoyiSuggestionAdapter", "shareIntentInternal", "com/bytedance/user/engagement/common/exception/DataInvalidException", ProfileManager.VERSION);
            C463080Hz5.LIZIZ("HwXiaoyiSuggestionAdapter", Intrinsics.stringPlus("[shareIntentInternal]share intent failed because insightIntent is invalid:", e));
            return new C0I00(false, INSTANCE.getSuggestionType(), null, c0i0o.LJ(), c0i0o.LIZLLL(), 101, e.toErrorReason(), null, 132);
        }
    }

    @Override // X.C0I03
    public void convertPicUrlToUri(String featureName, String url, C0I0H callback) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C0I03
    public void updateCardUIData(ServiceCard serviceCard, JSONObject uiData, boolean z) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
    }
}
