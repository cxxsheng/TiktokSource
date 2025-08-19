package kotlin.jvm.internal;

import X.C07HN;
import X.C2516309mo;
import X.C2517009mv;
import X.InterfaceC1616790s4A;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.RelatedPcDevicesData;
import com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel;
import com.bytedance.android.livesdk.castscreen.pc.vm.PcPlayViewModel;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcTrace;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public class ALambdaS69S0210000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0210000_47 aLambdaS69S0210000_47, Object obj) {
        Throwable th = (Throwable) obj;
        LivePadPcTrace.LIZ(new ALambdaS519S0200000_47((PlayType) aLambdaS69S0210000_47.l0, th, 2));
        ((PcPlayViewModel) aLambdaS69S0210000_47.l1).Zk1(false);
        if (aLambdaS69S0210000_47.z2) {
            ToastUtil.centerToast("网络错误");
        }
        SafetyGuard.ensureNotReachHere(th, "PcPlayViewModel requestPlay error");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS69S0210000_47 r4, java.lang.Object r5) {
        /*
            com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayFilterResponse r5 = (com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayFilterResponse) r5
            java.lang.String r0 = "filterRes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.ALambdaS519S0200000_47 r2 = new kotlin.jvm.internal.ALambdaS519S0200000_47
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType r1 = (com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType) r1
            r0 = 0
            r2.<init>(r1, r5, r0)
            com.bytedance.android.livesdk.castscreen.utils.LivePadPcTrace.LIZ(r2)
            X.09fH r1 = r5.a
            r3 = 1
            if (r1 == 0) goto L3a
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType r0 = (com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType) r0
            java.util.Map<java.lang.Long, java.lang.Boolean> r2 = r1.a
            if (r2 == 0) goto L3a
            long r0 = r0.getValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r1 = r2.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3a
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L3a:
            boolean r2 = r4.z2
            X.09fH r0 = r5.a
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.b
            if (r1 == 0) goto L51
            int r0 = r1.length()
            if (r0 <= 0) goto L51
        L4a:
            if (r2 == 0) goto L4f
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r1)
        L4f:
            r3 = 0
            goto L35
        L51:
            java.lang.String r1 = "网络错误"
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS69S0210000_47.invoke$0(kotlin.jvm.internal.ALambdaS69S0210000_47, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0210000_47 aLambdaS69S0210000_47, Object obj) {
        long jLongValue;
        String str;
        RelatedPcDevicesData relatedPcDevicesData = (RelatedPcDevicesData) obj;
        LivePadPcTrace.LIZ(new ALambdaS519S0200000_47((PlayType) aLambdaS69S0210000_47.l0, relatedPcDevicesData, 1));
        ((PcPlayViewModel) aLambdaS69S0210000_47.l1).Zk1(false);
        ((PcPlayViewModel) aLambdaS69S0210000_47.l1).f6241m.LIZJ(KotlinUtilsKt.LIZ(relatedPcDevicesData.b));
        RelatedPcDevicesData.Data data = relatedPcDevicesData.b;
        if (data == null) {
            if (aLambdaS69S0210000_47.z2) {
                ToastUtil.centerToast("网络错误");
            }
        } else {
            Long l = data.b;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue > 0) {
                C2516309mo c2516309mo = data.c;
                String str2 = null;
                if (c2516309mo != null && (str = c2516309mo.c) != null && str.length() > 0) {
                    ToastUtil.centerToast(str);
                }
                PcPlayViewModel pcPlayViewModel = (PcPlayViewModel) aLambdaS69S0210000_47.l1;
                C2516309mo c2516309mo2 = data.c;
                if (c2516309mo2 != null) {
                    str2 = c2516309mo2.c;
                }
                pcPlayViewModel.dl1(new C07HN(true, str2));
                ((PcPlayViewModel) aLambdaS69S0210000_47.l1).bl1().LIZ(Unit.INSTANCE);
                PcPlayViewModel pcPlayViewModel2 = (PcPlayViewModel) aLambdaS69S0210000_47.l1;
                PlayType playType = (PlayType) aLambdaS69S0210000_47.l0;
                pcPlayViewModel2.getClass();
                PlayType playType2 = PlayType.PC;
                if (playType == playType2) {
                    LivePadPcLogger.LIZ("livesdk_screen_share_search_result", pcPlayViewModel2.b, new ALambdaS20S0001000_3(1, 1));
                }
                PcPlayViewModel pcPlayViewModel3 = (PcPlayViewModel) aLambdaS69S0210000_47.l1;
                PlayType playType3 = (PlayType) aLambdaS69S0210000_47.l0;
                pcPlayViewModel3.getClass();
                if (playType3 == playType2) {
                    LivePadPcLogger.LIZ("livesdk_screen_share_device_click", pcPlayViewModel3.b, AFLambdaS355S0000000_3.get$arr$(89));
                }
            } else {
                List<C2517009mv> list = data.d;
                if (list != null && list.isEmpty()) {
                    PcPlayViewModel pcPlayViewModel4 = (PcPlayViewModel) aLambdaS69S0210000_47.l1;
                    ((InterfaceC1616790s4A) pcPlayViewModel4.r.LIZ(pcPlayViewModel4, PcPlayViewModel.v[0])).LIZ(Unit.INSTANCE);
                }
                PropertyOwner<List<C2517009mv>> propertyOwner = ((PcPlayViewModel) aLambdaS69S0210000_47.l1).n;
                List<C2517009mv> listEmptyList = data.d;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                propertyOwner.LIZJ(listEmptyList);
                PcPlayViewModel pcPlayViewModel5 = (PcPlayViewModel) aLambdaS69S0210000_47.l1;
                PlayType playType4 = (PlayType) aLambdaS69S0210000_47.l0;
                int size = pcPlayViewModel5.n.c.size();
                if (playType4 == PlayType.PC) {
                    LivePadPcLogger.LIZ("livesdk_screen_share_search_result", pcPlayViewModel5.b, new ALambdaS20S0001000_3(size, 1));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0210000_47(CommonPlayViewModel commonPlayViewModel, PlayType playType, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = commonPlayViewModel;
        this.l0 = playType;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0210000_47(PcPlayViewModel pcPlayViewModel, PlayType playType, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = pcPlayViewModel;
        this.l0 = playType;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0210000_47(PcPlayViewModel pcPlayViewModel, boolean z, PlayType playType, int i) {
        super(1);
        this.$t = i;
        this.l1 = pcPlayViewModel;
        this.z2 = z;
        this.l0 = playType;
    }
}
