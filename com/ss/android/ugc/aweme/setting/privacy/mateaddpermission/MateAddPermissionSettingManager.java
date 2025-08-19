package com.ss.android.ugc.aweme.setting.privacy.mateaddpermission;

import X.C19362310iI;
import X.C373360Edf;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class MateAddPermissionSettingManager {
    public static final MateAddPermissionSettingManager LIZ = new MateAddPermissionSettingManager();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static Job LJ;
    public static Integer LJFF;

    public static MutableStateFlow LIZJ() {
        return (MutableStateFlow) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        if (C19362310iI.LIZIZ.LJIIIIZZ() && SettingsManager.getInstance().getBooleanValue("enable_privacy_setting_mate_add_permission", true)) {
            return true;
        }
        return false;
    }

    public static List LIZIZ() {
        List list = (List) LIZLLL.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C373360Edf) obj).LIZ != -1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(324));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(326));
        LIZJ = lazy;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(325));
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) lazy.getValue(), null, null, new AnonymousClass1(null), 3, null);
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager.2
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MateAddPermissionSettingManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 1 && i != 2 && i != 3) {
                    return;
                }
                MateAddPermissionSettingManager mateAddPermissionSettingManager = MateAddPermissionSettingManager.LIZ;
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) MateAddPermissionSettingManager.LIZJ.getValue(), null, null, new MateAddPermissionSettingManager$2$onAccountResult$1(null), 3, null);
            }
        });
    }

    public static void LJ(String str) {
        RelationLog.i("MateAddPermissionSettingManager", str);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager$1", f = "MateAddPermissionSettingManager.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MateAddPermissionSettingManager mateAddPermissionSettingManager = MateAddPermissionSettingManager.LIZ;
                MutableStateFlow mutableStateFlowLIZJ = MateAddPermissionSettingManager.LIZJ();
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Edc
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int iIntValue = ((Number) obj2).intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("storeState: state=");
                        sb.append(iIntValue);
                        RelationLog.i("MateAddPermissionSettingKeva", StringBuilderCache.release(sb));
                        C373350Ede.LIZ().storeInt("key_permission_state", iIntValue);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlowLIZJ.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public static void LIZ(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeToPermission: permission=");
        sb.append(i);
        sb.append(", needRequest=");
        sb.append(z);
        LJ(StringBuilderCache.release(sb));
        if (LJFF == null) {
            LJFF = (Integer) LIZJ().getValue();
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZJ.getValue(), null, null, new MateAddPermissionSettingManager$changeToPermission$1(i, z, null), 3, null);
    }
}
