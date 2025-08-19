package kotlin.jvm.internal;

import X.C08C9;
import X.C324890Chg;
import X.C345210DYm;
import X.C345260DYr;
import X.C345270DYs;
import Y.ACListenerS243S0200000_7;
import android.app.Activity;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.utils.OpenThirdPlatformUtil;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS169S0400000_7 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS169S0400000_7 aLambdaS169S0400000_7, Object obj, Object obj2) {
        Object obj3;
        IAction iActionAsSlcAction;
        IAction iAction;
        Object obj4;
        Map<String, Object> data;
        String str = (String) obj;
        Map mapEmptyMap = (Map) obj2;
        Map map = (Map) aLambdaS169S0400000_7.l1;
        if (map != null && (obj3 = map.get(str)) != null && (iActionAsSlcAction = IActionKt.asSlcAction(obj3)) != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) aLambdaS169S0400000_7.l0);
            Object obj5 = null;
            if (!(iActionAsSlcAction instanceof SlcCommonAction)) {
                iAction = null;
            } else {
                iAction = iActionAsSlcAction;
            }
            SlcCommonAction slcCommonAction = (SlcCommonAction) iAction;
            if (slcCommonAction != null && (data = slcCommonAction.getData()) != null) {
                obj4 = data.get("monitor_id");
            } else {
                obj4 = null;
            }
            if (obj4 instanceof String) {
                obj5 = obj4;
            }
            String str2 = (String) obj5;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            mutableMap.putAll(mapEmptyMap);
            ((ActionContext) aLambdaS169S0400000_7.l3).LIZ(iActionAsSlcAction, (ActionUIContext) aLambdaS169S0400000_7.l2, C324890Chg.LIZ(str, "_", str2, mutableMap));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, android.os.Message, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS169S0400000_7 r6, java.lang.Object r7, java.lang.Object r8) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            android.os.Message r7 = (android.os.Message) r7
            java.lang.Number r8 = (java.lang.Number) r8
            r8.intValue()
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.os.Handler r0 = r7.getTarget()
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L92
            java.lang.Object r0 = r6.l3
            com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2 r0 = (com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2) r0
            r0.getClass()
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 0
            r0 = 28
            if (r1 >= r0) goto L64
            int r1 = r7.what
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto L2c
            r0 = 100
            if (r1 != r0) goto L92
        L2c:
            java.lang.Object r0 = r6.l2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            r0.element = r7
            java.lang.Object r2 = r6.l3
            com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2 r2 = (com.bytedance.android.ec.core.anchorv3.PdpMessageOptWorkerV2) r2
            java.lang.Object r0 = r6.l1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            android.os.Message r0 = (android.os.Message) r0
            r2.LJIILL = r0
            if (r0 == 0) goto L4a
            long r0 = r0.getWhen()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L4a:
            r2.LJIILLIIL = r3
        L4c:
            java.lang.Object r1 = r6.l0
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
            int r0 = r1.element
            int r0 = r0 + 1
            r1.element = r0
            java.lang.Object r0 = r6.l2
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            if (r0 == 0) goto L5f
            r4 = 1
        L5f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L64:
            r0 = 35
            if (r1 >= r0) goto L92
            int r1 = r7.what
            r0 = 159(0x9f, float:2.23E-43)
            if (r1 != r0) goto L92
            java.lang.reflect.Field r0 = com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker.LJFF
            java.lang.Object r0 = X.C346470DbO.LIZ(r7)
            if (r0 == 0) goto L92
            java.lang.Class r0 = r0.getClass()
            java.lang.String r2 = r0.getName()
            r1 = 2
            if (r2 == 0) goto L92
            java.lang.String r0 = "PauseActivityItem"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r0, r4, r1, r3)
            if (r0 == r5) goto L2c
            java.lang.String r0 = "ResumeActivityItem"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r0, r4, r1, r3)
            if (r0 != r5) goto L92
            goto L2c
        L92:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            r0.element = r7
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS169S0400000_7.invoke$0(kotlin.jvm.internal.ALambdaS169S0400000_7, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS169S0400000_7 aLambdaS169S0400000_7, Object obj, Object obj2) {
        String strLIZ;
        String strLIZJ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (zBooleanValue2) {
                OpenThirdPlatformUtil openThirdPlatformUtil = OpenThirdPlatformUtil.LIZ;
                Activity activity = (Activity) aLambdaS169S0400000_7.l0;
                ThirdParam thirdParam = (ThirdParam) aLambdaS169S0400000_7.l2;
                AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS169S0400000_7.l3;
                openThirdPlatformUtil.getClass();
                OpenThirdPlatformUtil.LIZJ(activity, thirdParam, anchorV4VM);
                Function1 function1 = (Function1) aLambdaS169S0400000_7.l1;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            } else {
                Activity activity2 = (Activity) aLambdaS169S0400000_7.l0;
                ThirdParam thirdParam2 = (ThirdParam) aLambdaS169S0400000_7.l2;
                ALambdaS87S0400000_7 aLambdaS87S0400000_7 = new ALambdaS87S0400000_7(activity2, (Activity) thirdParam2, (ThirdParam) aLambdaS169S0400000_7.l3, (AnchorV4VM) aLambdaS169S0400000_7.l1, (Function1<? super Boolean, Unit>) 3);
                Intrinsics.checkNotNullParameter(thirdParam2, "thirdParam");
                if (activity2 != null) {
                    if (!ECSettingKeys.getLAW_WINDOW_CONFIG()) {
                        aLambdaS87S0400000_7.invoke(Boolean.TRUE);
                    } else {
                        long promotionSource = thirdParam2.getPromotionSource();
                        HashMap mapLIZ = C08C9.LIZ();
                        C345260DYr c345260DYrLIZ = C345270DYs.LIZ(promotionSource);
                        if (c345260DYrLIZ == null || (strLIZ = c345260DYrLIZ.LIZ()) == null) {
                            strLIZ = "unknown_type";
                        }
                        String str = (String) mapLIZ.get(strLIZ);
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        if (!TextUtils.isEmpty(str)) {
                            aLambdaS87S0400000_7.invoke(Boolean.TRUE);
                        } else {
                            C345260DYr c345260DYrLIZ2 = C345270DYs.LIZ(thirdParam2.getPromotionSource());
                            if (c345260DYrLIZ2 != null && (strLIZJ = c345260DYrLIZ2.LIZJ()) != null) {
                                str2 = strLIZJ;
                            }
                            if (TextUtils.isEmpty(str2)) {
                                aLambdaS87S0400000_7.invoke(Boolean.TRUE);
                            } else {
                                AlertDialog.Builder builder = new AlertDialog.Builder(activity2);
                                builder.setTitle(str2);
                                builder.setPositiveButton(PluginResourcesKt.string(activity2, R.string.__res_0x7f111e60), new ACListenerS243S0200000_7(thirdParam2, aLambdaS87S0400000_7, 0));
                                builder.setNegativeButton(PluginResourcesKt.string(activity2, R.string.__res_0x7f110cca), new ACListenerS243S0200000_7(thirdParam2, aLambdaS87S0400000_7, 1));
                                builder.show();
                                TrackParam trackParam = thirdParam2.getTrackParam();
                                if (trackParam != null) {
                                    C345210DYm c345210DYm = new C345210DYm();
                                    c345210DYm.e = trackParam.getCarrierType();
                                    c345210DYm.f = trackParam.getGroupId();
                                    c345210DYm.g = trackParam.getAuthorId();
                                    c345210DYm.b = trackParam.getCommodityId();
                                    c345210DYm.a = trackParam.getCommodityType();
                                    c345210DYm.h = trackParam.getFollowStatus();
                                    c345210DYm.i = trackParam.getSourcePage();
                                    c345210DYm.c = trackParam.getEnterFrom();
                                    c345210DYm.d = trackParam.getPageName();
                                    c345210DYm.post(null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Function1 function12 = (Function1) aLambdaS169S0400000_7.l1;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS169S0400000_7(Activity activity, Activity activity2, ThirdParam thirdParam, AnchorV4VM anchorV4VM, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l0 = activity;
        this.l2 = activity2;
        this.l3 = thirdParam;
        this.l1 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS169S0400000_7(PdpMessageOptWorkerV2 pdpMessageOptWorkerV2, PdpMessageOptWorkerV2 pdpMessageOptWorkerV22, Ref.ObjectRef<Message> objectRef, Ref.ObjectRef<Message> objectRef2, Ref.IntRef intRef) {
        super(2);
        this.$t = intRef;
        this.l3 = pdpMessageOptWorkerV2;
        this.l2 = pdpMessageOptWorkerV22;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S0400000_7(ActionContext actionContext, Map map, Map map2, ActionUIContext actionUIContext, int i) {
        super(2);
        this.$t = i;
        this.l3 = actionContext;
        this.l1 = map;
        this.l0 = map2;
        this.l2 = actionUIContext;
    }
}
