package kotlin.jvm.internal;

import X.C543230LCc;
import X.C543580LDl;
import X.InterfaceC1120380f9V;
import X.InterfaceC543500LDd;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS363S0300000_12 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS363S0300000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Ref.BooleanRef booleanRef, Ref.ObjectRef<String> objectRef3) {
        super(3);
        this.$t = objectRef3;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS363S0300000_12(CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter, InterfaceC543500LDd interfaceC543500LDd, Context context, int i) {
        super(3);
        this.$t = i;
        this.l2 = crossDiversionDeeplinkRouter;
        this.l0 = interfaceC543500LDd;
        this.l1 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS363S0300000_12 aLambdaS363S0300000_12, Object obj, Object obj2, Object obj3) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String[] grantedList = (String[]) obj2;
        String[] deniedList = (String[]) obj3;
        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("allGranted ");
        sb.append(zBooleanValue);
        sb.append((char) 65292);
        sb.append(grantedList);
        sb.append(", ");
        sb.append(deniedList);
        campaignLogger.d("CrossDiversionDeeplinkRouter", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            C543580LDl.LIZ(1, ((CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2).logExtraMap);
            ((InterfaceC543500LDd) aLambdaS363S0300000_12.l0).onSuccess();
        } else {
            String str2 = null;
            if (Build.VERSION.SDK_INT >= 34 && ArraysKt___ArraysKt.contains(grantedList, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter = (CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2;
                C543230LCc c543230LCc = crossDiversionDeeplinkRouter.crossDiversionParams;
                if (c543230LCc != null) {
                    str = c543230LCc.LIZ;
                } else {
                    str = null;
                }
                if (crossDiversionDeeplinkRouter.canAccessVideo(str)) {
                    campaignLogger.d("CrossDiversionDeeplinkRouter", "canAccessVideo true");
                    C543580LDl.LIZ(1, ((CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2).logExtraMap);
                    ((InterfaceC543500LDd) aLambdaS363S0300000_12.l0).onSuccess();
                } else {
                    C543580LDl.LIZ(2, ((CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2).logExtraMap);
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context context = (Context) aLambdaS363S0300000_12.l1;
                    C543230LCc c543230LCc2 = ((CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2).crossDiversionParams;
                    if (c543230LCc2 != null) {
                        str2 = c543230LCc2.LJ;
                    }
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, context, str2, null, null, 0, false, null, false, 252, null);
                    ((InterfaceC543500LDd) aLambdaS363S0300000_12.l0).onFailure();
                }
            } else {
                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                Context context2 = (Context) aLambdaS363S0300000_12.l1;
                C543230LCc c543230LCc3 = ((CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2).crossDiversionParams;
                if (c543230LCc3 != null) {
                    str2 = c543230LCc3.LJ;
                }
                DuxToastV2.makeShowSystemToast$default(duxToastV22, context2, str2, null, null, 0, false, null, false, 252, null);
                C543580LDl.LIZ(2, ((CrossDiversionDeeplinkRouter) aLambdaS363S0300000_12.l2).logExtraMap);
                ((InterfaceC543500LDd) aLambdaS363S0300000_12.l0).onFailure();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS363S0300000_12 aLambdaS363S0300000_12, Object obj, Object obj2, Object obj3) {
        boolean z;
        Activity topActivity;
        Object objValueOf;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BottomSheetDialogFragment fragment = (BottomSheetDialogFragment) obj3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (IMExtensionsKt.isNonNullOrEmpty((String) ((Ref.ObjectRef) aLambdaS363S0300000_12.l2).element)) {
            if (iIntValue == 1) {
                z = true;
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS363S0300000_12.l1;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    T token = ((Ref.ObjectRef) aLambdaS363S0300000_12.l2).element;
                    Intrinsics.checkNotNull(token);
                    final String str = (String) ((Ref.ObjectRef) aLambdaS363S0300000_12.l0).element;
                    final Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS363S0300000_12.l1;
                    final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS363S0300000_12.l2;
                    final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogHolder$onCreate$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            boolean zBooleanValue2 = bool.booleanValue();
                            booleanRef2.element = false;
                            if (zBooleanValue2) {
                                objectRef.element = null;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    Intrinsics.checkNotNullParameter(token, "token");
                    HashMap map = new HashMap();
                    map.put("token", token);
                    if (str == null) {
                        objValueOf = Long.valueOf(System.currentTimeMillis());
                    } else {
                        objValueOf = str;
                    }
                    map.put("unique_id", objValueOf);
                    PlatformAbility.LIZIZ.getUg().LJIILIIL(map, new InterfaceC1120380f9V() { // from class: X.0KFA
                        @Override // X.InterfaceC1120380f9V
                        public final void LIZ(Integer num, List list, boolean z2) {
                        }

                        @Override // X.InterfaceC1120380f9V
                        public final void LIZIZ(final boolean z2, Integer num, final String str2) {
                            final String str3 = str;
                            final Function1<Boolean, Unit> function12 = function1;
                            C470940ISb.LIZIZ(new Runnable() { // from class: X.0KF9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (z2) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("上报成功, taskId = ");
                                        sb.append(str3);
                                        IMLog.i("incentive", StringBuilderCache.release(sb));
                                        Function1<Boolean, Unit> function13 = function12;
                                        if (function13 != null) {
                                            function13.invoke(Boolean.TRUE);
                                            return;
                                        }
                                        return;
                                    }
                                    Function1<Boolean, Unit> function14 = function12;
                                    if (function14 != null) {
                                        function14.invoke(Boolean.FALSE);
                                    }
                                    if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                                        DuxToast.showToast(C1740710vI2.LIZJ(), str2, 0);
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("上报失败, taskId = ");
                                    sb2.append(str3);
                                    IMLog.i("incentive", StringBuilderCache.release(sb2));
                                }
                            });
                        }
                    });
                }
            } else {
                z = false;
            }
            if (zBooleanValue && !z && (topActivity = ActivityStack.getTopActivity()) != null) {
                DuxToast.showText(topActivity, "点击\"开启在线状态\"才可完成任务");
            }
        }
        return Unit.INSTANCE;
    }
}
