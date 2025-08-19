package kotlin.jvm.internal;

import X.C15LP;
import X.InterfaceC20657615lj;
import android.content.DialogInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.GuideMayaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.share.utils.ShareCommandDialogHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes38.dex */
public class ALambdaS241S1100000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S1100000_42(InterfaceC20657615lj interfaceC20657615lj, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC20657615lj;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S1100000_42(String str, C15LP c15lp, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = c15lp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS241S1100000_42 aLambdaS241S1100000_42, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC20657615lj interfaceC20657615lj = (InterfaceC20657615lj) aLambdaS241S1100000_42.l1;
        if (interfaceC20657615lj != null) {
            interfaceC20657615lj.LIZ();
        }
        ShareCommandDialogHelper shareCommandDialogHelper = ShareCommandDialogHelper.LIZ;
        String str = aLambdaS241S1100000_42.s0;
        InterfaceC20657615lj interfaceC20657615lj2 = (InterfaceC20657615lj) aLambdaS241S1100000_42.l1;
        shareCommandDialogHelper.getClass();
        ShareCommandDialogHelper.LIZIZ(interfaceC20657615lj2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS241S1100000_42 aLambdaS241S1100000_42, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS241S1100000_42.s0);
        sb.append(" > switch account result: ");
        sb.append(zBooleanValue);
        sb.append(", canUseZlink: ");
        sb.append(GuideMayaHelper.LIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue && (Intrinsics.areEqual(aLambdaS241S1100000_42.s0, "deeplink") || GuideMayaHelper.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aLambdaS241S1100000_42.s0);
            sb2.append(" > login target uid, go route");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
            C15LP c15lp = (C15LP) aLambdaS241S1100000_42.l1;
            guideMayaHelper.getClass();
            GuideMayaHelper.LJIIJ(c15lp);
            GuideMayaHelper.LJFF((C15LP) aLambdaS241S1100000_42.l1);
            GuideMayaHelper.LIZJ = false;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(aLambdaS241S1100000_42.s0);
            sb3.append(" > not login target uid, skip");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            GuideMayaHelper guideMayaHelper2 = GuideMayaHelper.LIZ;
            String str2 = aLambdaS241S1100000_42.s0;
            String strLJFF = ((C15LP) aLambdaS241S1100000_42.l1).LJFF();
            if (zBooleanValue2) {
                str = "account_switch_cancel";
            } else {
                str = "account_switch_failed";
            }
            guideMayaHelper2.getClass();
            GuideMayaHelper.LJI("failed", str2, strLJFF, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS241S1100000_42 aLambdaS241S1100000_42, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS241S1100000_42.s0);
        sb.append(" > switch account result: ");
        sb.append(zBooleanValue);
        sb.append(", canUseZlink: ");
        sb.append(GuideMayaHelper.LIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zBooleanValue && GuideMayaHelper.LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aLambdaS241S1100000_42.s0);
            sb2.append(" > login target uid, go route");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            GuideMayaHelper guideMayaHelper = GuideMayaHelper.LIZ;
            C15LP c15lp = (C15LP) aLambdaS241S1100000_42.l1;
            guideMayaHelper.getClass();
            GuideMayaHelper.LJIIJ(c15lp);
            GuideMayaHelper.LJFF((C15LP) aLambdaS241S1100000_42.l1);
            GuideMayaHelper.LIZJ = false;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(aLambdaS241S1100000_42.s0);
            sb3.append(" > not login target uid, skip");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            GuideMayaHelper guideMayaHelper2 = GuideMayaHelper.LIZ;
            String str2 = aLambdaS241S1100000_42.s0;
            String strLJFF = ((C15LP) aLambdaS241S1100000_42.l1).LJFF();
            if (zBooleanValue2) {
                str = "account_switch_cancel";
            } else {
                str = "account_switch_failed";
            }
            guideMayaHelper2.getClass();
            GuideMayaHelper.LJI("failed", str2, strLJFF, str);
        }
        return Unit.INSTANCE;
    }
}
