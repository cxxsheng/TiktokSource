package kotlin.jvm.internal;

import X.C0VCP;
import X.C0VE2;
import X.C0VE4;
import X.C0W5K;
import X.C0W6I;
import X.C800360VLb;
import X.C947440aeZ;
import X.InterfaceC774620UKb;
import X.InterfaceC774630UKc;
import X.InterfaceC787010UnI;
import android.os.Bundle;
import android.widget.LinearLayout;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnv2;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class ALambdaS31S0500000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0500000_19 aLambdaS31S0500000_19, Object obj) {
        InterfaceC774620UKb interfaceC774620UKb;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        T t2 = ((Ref.ObjectRef) aLambdaS31S0500000_19.l4).element;
        if (t2 != 0) {
            C947440aeZ.LIZ(t2);
            ((Ref.ObjectRef) aLambdaS31S0500000_19.l4).element = null;
        }
        T t3 = ((Ref.ObjectRef) aLambdaS31S0500000_19.l1).element;
        if (t3 != 0) {
            C947440aeZ.LIZ(t3);
            ((Ref.ObjectRef) aLambdaS31S0500000_19.l1).element = null;
        }
        if (zBooleanValue && (interfaceC774620UKb = (InterfaceC774620UKb) ((Ref.ObjectRef) aLambdaS31S0500000_19.l0).element) != null) {
            interfaceC774620UKb.LIZLLL(null, "{\"type\":\"tuple\",\"class\":\"[int32]\",\"fields\":{\"0\":{\"type\":\"primitive\",\"class\":\"int32\"}}}", "stop");
        }
        ((Function1) aLambdaS31S0500000_19.l2).invoke(AFLambdaS377S0000000_19.get$arr$(122));
        ((Function1) aLambdaS31S0500000_19.l3).invoke(AFLambdaS377S0000000_19.get$arr$(123));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0500000_19 aLambdaS31S0500000_19, Object obj) {
        if (((Number) obj).intValue() == 1) {
            PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(((Map) aLambdaS31S0500000_19.l0).values()));
            PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
            LinearLayout linearLayout = (LinearLayout) aLambdaS31S0500000_19.l4;
            pushSettingHelper.getClass();
            PushSettingHelper.LJIIJ(linearLayout, 1);
            C0W6I c0w6i = (C0W6I) aLambdaS31S0500000_19.l1;
            if (c0w6i != null) {
                c0w6i.sendRequest("receive_push_range", Integer.valueOf(((PushSettingHelper.ReceiveType) aLambdaS31S0500000_19.l3).getValue()));
            }
            C0W5K c0w5k = (C0W5K) aLambdaS31S0500000_19.l2;
            if (c0w5k != null) {
                c0w5k.sendRequest(new Object[0]);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS31S0500000_19 aLambdaS31S0500000_19, Object obj) {
        if (((Number) obj).intValue() == 1) {
            PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(((Map) aLambdaS31S0500000_19.l0).values()));
            PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
            LinearLayout linearLayout = (LinearLayout) aLambdaS31S0500000_19.l4;
            pushSettingHelper.getClass();
            PushSettingHelper.LJIIJ(linearLayout, 1);
            C0W6I c0w6i = (C0W6I) aLambdaS31S0500000_19.l1;
            if (c0w6i != null) {
                c0w6i.sendRequest("receive_push_range", Integer.valueOf(((PushSettingHelper.ReceiveType) aLambdaS31S0500000_19.l3).getValue()));
            }
            C0W5K c0w5k = (C0W5K) aLambdaS31S0500000_19.l2;
            if (c0w5k != null) {
                c0w5k.sendRequest(new Object[0]);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:3:0x0002, B:4:0x000a, B:6:0x0013, B:8:0x001b, B:10:0x0032, B:14:0x0040, B:16:0x004d, B:18:0x0053, B:20:0x005b, B:21:0x0063, B:23:0x006d, B:24:0x0075, B:30:0x0081, B:36:0x00b2, B:38:0x00bf, B:32:0x0087, B:34:0x0094, B:35:0x00a5, B:39:0x00d1, B:41:0x00ea), top: B:46:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:3:0x0002, B:4:0x000a, B:6:0x0013, B:8:0x001b, B:10:0x0032, B:14:0x0040, B:16:0x004d, B:18:0x0053, B:20:0x005b, B:21:0x0063, B:23:0x006d, B:24:0x0075, B:30:0x0081, B:36:0x00b2, B:38:0x00bf, B:32:0x0087, B:34:0x0094, B:35:0x00a5, B:39:0x00d1, B:41:0x00ea), top: B:46:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:3:0x0002, B:4:0x000a, B:6:0x0013, B:8:0x001b, B:10:0x0032, B:14:0x0040, B:16:0x004d, B:18:0x0053, B:20:0x005b, B:21:0x0063, B:23:0x006d, B:24:0x0075, B:30:0x0081, B:36:0x00b2, B:38:0x00bf, B:32:0x0087, B:34:0x0094, B:35:0x00a5, B:39:0x00d1, B:41:0x00ea), top: B:46:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:3:0x0002, B:4:0x000a, B:6:0x0013, B:8:0x001b, B:10:0x0032, B:14:0x0040, B:16:0x004d, B:18:0x0053, B:20:0x005b, B:21:0x0063, B:23:0x006d, B:24:0x0075, B:30:0x0081, B:36:0x00b2, B:38:0x00bf, B:32:0x0087, B:34:0x0094, B:35:0x00a5, B:39:0x00d1, B:41:0x00ea), top: B:46:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS31S0500000_19 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS31S0500000_19.invoke$0(kotlin.jvm.internal.ALambdaS31S0500000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0500000_19 aLambdaS31S0500000_19, Object obj) {
        Integer numValueOf;
        List<TrustUserResponseModel> listLIZ;
        List<TrustUserResponseModel> listTake;
        boolean z;
        C0VE4 c0ve4LIZ;
        List<TrustUserResponseModel> listLIZ2;
        C0VE2 c0ve2 = (C0VE2) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fetched data size: ");
        C0VE4 c0ve4LIZ2 = null;
        if (c0ve2 != null && (c0ve4LIZ = c0ve2.LIZ()) != null && (listLIZ2 = c0ve4LIZ.LIZ()) != null) {
            numValueOf = Integer.valueOf(listLIZ2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb));
        if (c0ve2 != null) {
            c0ve4LIZ2 = c0ve2.LIZ();
        }
        if (c0ve4LIZ2 != null && (listLIZ = c0ve2.LIZ().LIZ()) != null && !listLIZ.isEmpty()) {
            if (TrustedEnv2.LIZ) {
                listTake = c0ve2.LIZ().LIZ();
            } else {
                listTake = CollectionsKt___CollectionsKt.take(c0ve2.LIZ().LIZ(), 1);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showMultiTrustedUser is ");
            sb2.append(TrustedEnv2.LIZ);
            AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("trustedUserList is ");
            sb3.append(listTake);
            AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb3));
            for (TrustUserResponseModel trustUserResponseModel : listTake) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("record fetched, username: ");
                sb4.append(trustUserResponseModel.LJ());
                sb4.append(", sec_uid: ");
                sb4.append(trustUserResponseModel.LIZLLL());
                AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("D-ticket match: ");
                if (C800360VLb.LIZIZ(trustUserResponseModel.LIZLLL()).length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                sb5.append(z);
                AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb5));
            }
            List list = (List) aLambdaS31S0500000_19.l4;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listTake) {
                TrustUserResponseModel trustUserResponseModel2 = (TrustUserResponseModel) obj2;
                if (trustUserResponseModel2.LJII()) {
                    Lazy lazy = TrustedEnvStrategyExperiment.LIZ;
                    String strLIZLLL = trustUserResponseModel2.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    if (!TrustedEnvStrategyExperiment.LIZIZ(strLIZLLL) && !CollectionsKt___CollectionsKt.contains(list, trustUserResponseModel2.LIZLLL())) {
                        arrayList.add(obj2);
                    }
                }
            }
            AccountIntegratedMobUtils.LJI(arrayList.size(), false, false, false);
            AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "end", TrustedEnv2.LIZIZ, ((List) aLambdaS31S0500000_19.l4).size(), (Integer) null, arrayList.size(), false, 128));
            if (arrayList.isEmpty()) {
                ((Function1) aLambdaS31S0500000_19.l3).invoke((BaseAccountFlowFragment) aLambdaS31S0500000_19.l0);
            } else {
                ((Function1) aLambdaS31S0500000_19.l3).invoke(TrustedEnv2.LIZ((Bundle) aLambdaS31S0500000_19.l1, arrayList, (List) aLambdaS31S0500000_19.l2));
            }
        } else {
            AccountIntegratedMobUtils.LJI(0, false, false, false);
            ((Function1) aLambdaS31S0500000_19.l3).invoke((BaseAccountFlowFragment) aLambdaS31S0500000_19.l0);
            AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("TrustEnvLoginMethod", "end", TrustedEnv2.LIZIZ, ((List) aLambdaS31S0500000_19.l4).size(), (Integer) null, 0, false, 128));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0500000_19(Function1 function1, Function1<? super BaseAccountFlowFragment, Unit> function12, BaseAccountFlowFragment baseAccountFlowFragment, List<String> list, Bundle bundle, List<? extends BaseLoginMethod> list2) {
        super(1);
        this.$t = list2;
        this.l3 = function1;
        this.l0 = function12;
        this.l4 = baseAccountFlowFragment;
        this.l1 = list;
        this.l2 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0500000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<Object> objectRef2, Ref.ObjectRef<Object> objectRef3, Ref.ObjectRef<InterfaceC774630UKc> objectRef4, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l4 = objectRef;
        this.l1 = objectRef2;
        this.l0 = objectRef3;
        this.l2 = objectRef4;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0500000_19(InterfaceC787010UnI interfaceC787010UnI, Aweme aweme, HunterLiveContainer hunterLiveContainer, JavaOnlyMap javaOnlyMap, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC787010UnI;
        this.l1 = aweme;
        this.l4 = hunterLiveContainer;
        this.l3 = javaOnlyMap;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0500000_19(Map map, Map<PushSettingHelper.ReceiveType, ? extends LinearLayout> map2, LinearLayout linearLayout, C0W6I c0w6i, PushSettingHelper.ReceiveType receiveType, C0W5K c0w5k) {
        super(1);
        this.$t = c0w5k;
        this.l0 = map;
        this.l4 = map2;
        this.l1 = linearLayout;
        this.l3 = c0w6i;
        this.l2 = receiveType;
    }
}
