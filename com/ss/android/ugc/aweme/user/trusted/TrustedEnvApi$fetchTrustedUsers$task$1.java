package com.ss.android.ugc.aweme.user.trusted;

import X.C01H9;
import X.C0VE0;
import X.C0VE1;
import X.C0VE2;
import X.C0VE3;
import X.C0VE4;
import X.C795410V2a;
import X.InterfaceC793810UyG;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.user.trusted.TrustedEnvApi$fetchTrustedUsers$task$1", f = "TrustedEnvApi.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TrustedEnvApi$fetchTrustedUsers$task$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dTicket;
    public final /* synthetic */ int $lastLoginMethod;
    public final /* synthetic */ long $lastLoginTime;
    public final /* synthetic */ String $lastThirdPartyPlatform;
    public final /* synthetic */ TrustedEnvApi$fetchTrustedUsers$providerAdapter$1 $providerAdapter;
    public final /* synthetic */ String $secUid;
    public final /* synthetic */ TaskCompletionSource<C0VE2> $source;
    public final /* synthetic */ List<C795410V2a> $trustedUserList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustedEnvApi$fetchTrustedUsers$task$1(String str, String str2, int i, long j, String str3, List<C795410V2a> list, TrustedEnvApi$fetchTrustedUsers$providerAdapter$1 trustedEnvApi$fetchTrustedUsers$providerAdapter$1, TaskCompletionSource<C0VE2> taskCompletionSource, Continuation<? super TrustedEnvApi$fetchTrustedUsers$task$1> continuation) {
        super(2, continuation);
        this.$secUid = str;
        this.$dTicket = str2;
        this.$lastLoginMethod = i;
        this.$lastLoginTime = j;
        this.$lastThirdPartyPlatform = str3;
        this.$trustedUserList = list;
        this.$providerAdapter = trustedEnvApi$fetchTrustedUsers$providerAdapter$1;
        this.$source = taskCompletionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrustedEnvApi$fetchTrustedUsers$task$1(this.$secUid, this.$dTicket, this.$lastLoginMethod, this.$lastLoginTime, this.$lastThirdPartyPlatform, this.$trustedUserList, this.$providerAdapter, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0V2Z] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C0VE0> listLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ArrayList arrayList = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
            if (interfaceC793810UyG != 0) {
                ?? r6 = new C01H9(Boxing.boxInt(this.$lastLoginMethod), Boxing.boxLong(this.$lastLoginTime), this.$secUid, this.$dTicket, this.$lastThirdPartyPlatform, GsonUtil.toJson(this.$trustedUserList)) { // from class: X.0V2Z
                    public final String LIZ;
                    public final String LIZIZ;
                    public final Integer LIZJ;
                    public final Long LIZLLL;
                    public final String LJ;
                    public final String LJFF;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C0V2Z)) {
                            return false;
                        }
                        C0V2Z c0v2z = (C0V2Z) obj2;
                        return Intrinsics.areEqual(this.LIZ, c0v2z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v2z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0v2z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0v2z.LIZLLL) && Intrinsics.areEqual(this.LJ, c0v2z.LJ) && Intrinsics.areEqual(this.LJFF, c0v2z.LJFF);
                    }

                    public final int hashCode() {
                        String str = this.LIZ;
                        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
                        Integer num = this.LIZJ;
                        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                        Long l = this.LIZLLL;
                        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
                        String str2 = this.LJ;
                        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                        String str3 = this.LJFF;
                        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FetchTrustUsersParams(secUid=");
                        sb.append(this.LIZ);
                        sb.append(", dTicket=");
                        sb.append(this.LIZIZ);
                        sb.append(", lastLoginMethod=");
                        sb.append(this.LIZJ);
                        sb.append(", lastLoginTime=");
                        sb.append(this.LIZLLL);
                        sb.append(", lastThirdPartyPlatform=");
                        sb.append(this.LJ);
                        sb.append(", trustUserList=");
                        sb.append(this.LJFF);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.C01H9
                    public final Map<String, String> toMap() {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str = this.LIZ;
                        if (str != null) {
                            linkedHashMap.put("last_sec_user_id", str);
                        }
                        String str2 = this.LIZIZ;
                        if (str2 != null) {
                            linkedHashMap.put("d_ticket", str2);
                        }
                        Integer num = this.LIZJ;
                        if (num != null) {
                            linkedHashMap.put("last_login_way", String.valueOf(num.intValue()));
                        }
                        Long l = this.LIZLLL;
                        if (l != null) {
                            linkedHashMap.put("last_login_time", String.valueOf(l.longValue()));
                        }
                        String str3 = this.LJ;
                        if (str3 != null) {
                            linkedHashMap.put("last_login_platform", str3);
                        }
                        String str4 = this.LJFF;
                        if (str4 != null) {
                            linkedHashMap.put("last_login_list", str4);
                        }
                        return linkedHashMap;
                    }

                    {
                        Intrinsics.checkNotNullParameter(dTicket, "dTicket");
                        this.LIZ = str;
                        this.LIZIZ = dTicket;
                        this.LIZJ = num;
                        this.LIZLLL = l;
                        this.LJ = str;
                        this.LJFF = str;
                    }
                };
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-tt-request-tag", BDNetworkTagManager.getInstance().buildBDNetworkTag(this.$providerAdapter).second));
                this.label = 1;
                obj = interfaceC793810UyG.LJI(r6, mapMapOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$source.LIZLLL(new Exception("trust users fetch error."));
            return Unit.INSTANCE;
        }
        C0VE1 c0ve1 = (C0VE1) obj;
        if (c0ve1 != null && c0ve1.LIZJ()) {
            TaskCompletionSource<C0VE2> taskCompletionSource = this.$source;
            String strLIZIZ = c0ve1.LIZIZ();
            C0VE3 c0ve3LIZ = c0ve1.LIZ();
            if (c0ve3LIZ != null && (listLIZ = c0ve3LIZ.LIZ()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                for (C0VE0 c0ve0 : listLIZ) {
                    arrayList.add(new TrustUserResponseModel(c0ve0.LIZJ(), c0ve0.LIZIZ(), c0ve0.LIZLLL(), c0ve0.LIZ()));
                }
            }
            taskCompletionSource.trySetResult(new C0VE2(strLIZIZ, new C0VE4(arrayList)));
        } else {
            this.$source.LIZLLL(new Exception("trust users fetch error."));
        }
        return Unit.INSTANCE;
    }
}
