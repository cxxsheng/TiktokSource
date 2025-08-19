package com.ss.android.ugc.aweme.pizza_impl.data;

import X.C1790080wZf;
import X.C1790350wa6;
import X.C1790570waS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzConfigKevaHelper;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaConfigMigrateToKevaAB;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataLocalSource$fetchData$3", f = "PzConfigDataLocalSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzConfigDataLocalSource$fetchData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $dataHash;
    public final /* synthetic */ String $domain;
    public final /* synthetic */ Ref.ObjectRef<String> $domainConfigStr;
    public final /* synthetic */ Ref.ObjectRef<C1790350wa6> $domainModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzConfigDataLocalSource$fetchData$3(String str, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<C1790350wa6> objectRef3, Continuation<? super PzConfigDataLocalSource$fetchData$3> continuation) {
        super(2, continuation);
        this.$domain = str;
        this.$domainConfigStr = objectRef;
        this.$dataHash = objectRef2;
        this.$domainModel = objectRef3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzConfigDataLocalSource$fetchData$3(this.$domain, this.$domainConfigStr, this.$dataHash, this.$domainModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ConcurrentHashMap<String, Integer> concurrentHashMap = PzConfigKevaHelper.LIZ;
            String domainName = this.$domain;
            String content = this.$domainConfigStr.element;
            String hash = this.$dataHash.element;
            C1790350wa6 c1790350wa6 = this.$domainModel.element;
            if (c1790350wa6 != null) {
                i = c1790350wa6.LJIIIZ;
            } else {
                i = -1;
            }
            Intrinsics.checkNotNullParameter(domainName, "domainName");
            if (content != null && content.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && hash != null && hash.length() != 0) {
                ConcurrentHashMap<String, Integer> concurrentHashMap2 = PzConfigKevaHelper.LIZ;
                concurrentHashMap2.put(domainName, 0);
                if (!PizzaConfigMigrateToKevaAB.LIZ()) {
                    C1790570waS c1790570waS = C1790570waS.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("canMigrate: false, domainName: ");
                    sb.append(domainName);
                    sb.append(", experiment is not enable");
                    c1790570waS.LIZJ("Local", StringBuilderCache.release(sb));
                } else if (PzConfigKevaHelper.LIZ(domainName)) {
                    C1790570waS c1790570waS2 = C1790570waS.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("canMigrate: false, domainName: ");
                    sb2.append(domainName);
                    sb2.append(", has migrated to keva");
                    c1790570waS2.LIZJ("Local", StringBuilderCache.release(sb2));
                } else if (!SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(i))) {
                    C1790570waS c1790570waS3 = C1790570waS.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("canMigrate: false, domainName: ");
                    sb3.append(domainName);
                    sb3.append(", dataSource is ");
                    sb3.append(i);
                    c1790570waS3.LIZJ("Local", StringBuilderCache.release(sb3));
                } else {
                    concurrentHashMap2.put(domainName, 1);
                    try {
                        Intrinsics.checkNotNullParameter(content, "content");
                        PzKevaManager.LIZ().storeString(C1790080wZf.LIZIZ(domainName, "config_content"), content);
                        Intrinsics.checkNotNullParameter(hash, "hash");
                        PzKevaManager.LIZ().storeString(C1790080wZf.LIZIZ(domainName, "config_hash"), hash);
                        String str = (String) ((ConcurrentHashMap) PzConfigKevaHelper.LIZIZ.getValue()).get(domainName);
                        String strLIZ = C1790080wZf.LIZ(domainName);
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        if (Intrinsics.areEqual(hash, strLIZ) && (str == null || str.length() == 0 || Intrinsics.areEqual(str, strLIZ))) {
                            concurrentHashMap2.put(domainName, 2);
                            C1790570waS.LIZ.LIZJ("Local", "migrateConfigDataToKeva success, domain: " + domainName + ", dataBaseHash: " + hash + ", kevaHash: " + strLIZ + ", serverHash: " + str);
                        } else {
                            concurrentHashMap2.put(domainName, 3);
                            PzConfigKevaHelper.LIZIZ(domainName + " 域配置表迁移到 Keva 失败: 数据一致性校验失败domain: " + domainName + ", dataBaseHash: " + hash + ", kevaHash: " + strLIZ + ", serverHash: " + str);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.kev.PzConfigKevaHelper", "migrateConfigDataToKeva", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        PzConfigKevaHelper.LIZ.put(domainName, 3);
                        PzConfigKevaHelper.LIZIZ(domainName + " 域配置表迁移到 Keva 失败: " + thM1869exceptionOrNullimpl.getMessage());
                        C1790570waS.LIZ.LIZ("Local", "migrateConfigDataToKeva failed, domainName: " + domainName + ", " + thM1869exceptionOrNullimpl.getMessage());
                    }
                    Integer num = PzConfigKevaHelper.LIZ.get(domainName);
                    if (num != null && num.intValue() == 2) {
                        PzKevaManager.LIZ().storeBoolean(C1790080wZf.LIZIZ(domainName, "has_config_table_migrated_to_keva_new"), true);
                        C1790570waS.LIZ.LIZJ("Local", "migrateConfigDataToKeva success, domain: ".concat(domainName));
                        PzConfigKevaHelper.LIZIZ(domainName.concat(" 域配置表迁移到 Keva 成功"));
                    }
                }
            } else {
                C1790570waS.LIZ.LIZJ("Local", "canMigrate: false, domainName: " + domainName + ", originConfig is null");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
