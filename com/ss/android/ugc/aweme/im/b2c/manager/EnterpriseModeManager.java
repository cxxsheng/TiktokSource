package com.ss.android.ugc.aweme.im.b2c.manager;

import X.C0FQE;
import X.C0K4F;
import X.C1750140vXF;
import X.C1754050vdY;
import X.C1831510xeU;
import X.C1861730yRE;
import X.C20433614qh;
import X.C20437814rN;
import X.C559630LqQ;
import X.InterfaceC20452714tm;
import Y.AConsumerS123S0100000_36;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.b2c.api.B2cApi;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EnterpriseModeManager {
    public static Integer LIZIZ;
    public static ConsultingModeGuideConfig LIZJ;
    public static ConsultingTagGuideConfig LIZLLL;
    public static Boolean LJ;
    public static boolean LJI;
    public static final MutableLiveData<Boolean> LIZ = new MutableLiveData<>(C1754050vdY.LJ().LJIL());
    public static boolean LJFF = LJIIIZ();

    @JvmStatic
    public static final boolean LIZJ() {
        if (!LIZLLL()) {
            return false;
        }
        return Intrinsics.areEqual(LIZ.getValue(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean LJFF() {
        List<Long> roleIds = IMUser.Companion.fromUser(C0FQE.LIZIZ()).getRoleIds();
        if (roleIds == null || !roleIds.contains(40L)) {
            return false;
        }
        return true;
    }

    static {
        C20437814rN.LIZ().LIZ(new InterfaceC20452714tm() { // from class: X.0yV1
            @Override // X.InterfaceC20452714tm
            public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
                Intrinsics.checkNotNullParameter(type, "type");
                if (type == AccountChangeType.LOGIN || type == AccountChangeType.SWITCH) {
                    EnterpriseModeManager.LJIIIZ();
                    EnterpriseModeManager.LIZ.setValue(C1754050vdY.LJ().LJIL());
                    EnterpriseModeManager.LJI("onAccountChange");
                }
            }
        });
    }

    @JvmStatic
    public static final ConsultingModeGuideConfig LIZ() {
        ConsultingModeGuideConfig consultingModeGuideConfig = LIZJ;
        if (consultingModeGuideConfig != null) {
            return consultingModeGuideConfig;
        }
        String strLJJJJLI = C1754050vdY.LJ().LJJJJLI("sp_key_im_enterprise_guide_config");
        if (!TextUtils.isEmpty(strLJJJJLI)) {
            LIZJ = (ConsultingModeGuideConfig) C0K4F.LIZIZ(ConsultingModeGuideConfig.class, strLJJJJLI);
        }
        return LIZJ;
    }

    public static int LIZIZ() {
        Integer num = LIZIZ;
        if (num != null) {
            return num.intValue();
        }
        Integer numValueOf = Integer.valueOf(C1754050vdY.LJ().LIZ.getInt("sp_key_im_enterprise_merchant_status", 0));
        LIZIZ = numValueOf;
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            C1750140vXF c1750140vXF = C1750140vXF.LIZ;
            if (!C1750140vXF.LJ() && !LJFF) {
                return false;
            }
            return true;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static boolean LJIIIZ() {
        boolean z;
        if (C1754050vdY.LJ().LJI("sp_key_support_im_enterprise_mode") && PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
            z = true;
        } else {
            z = false;
        }
        LJFF = z;
        return z;
    }

    public static void LJI(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
            IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterpriseModeManager start init EnterpriseModeManager ");
            sb.append(from);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((B2cApi) C1831510xeU.LIZ(B2cApi.class)).getQualified(LIZJ() ? 1 : 0).doOnNext(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(36), 7)).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(37), 7), new AConsumerS123S0100000_36((Function1) AFLambdaS377S0000000_19.get$arr$(358), 7), new Action() { // from class: X.0yV3
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
            return;
        }
        LIZIZ = null;
    }

    public static void LJIIIIZZ(boolean z) {
        if (z) {
            ((B2cApi) C1831510xeU.LIZ(B2cApi.class)).openEnterpriseMode().subscribeOn(Schedulers.io()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(38), 7), new AConsumerS123S0100000_36((Function1) AFLambdaS377S0000000_19.get$arr$(359), 7), new Action() { // from class: X.0yV4
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        } else {
            ((B2cApi) C1831510xeU.LIZ(B2cApi.class)).closeEnterpriseMode().subscribeOn(Schedulers.io()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(39), 7), new AConsumerS123S0100000_36((Function1) AFLambdaS377S0000000_19.get$arr$(360), 7), new Action() { // from class: X.0yV5
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(androidx.fragment.app.Fragment r9) {
        /*
            java.lang.String r0 = "oldFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SERVICE_CONTAINER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changeMode replaceNewMessageFragment, oldFragment is "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r7)
            androidx.fragment.app.FragmentManager r3 = r9.getParentFragmentManager()     // Catch: java.lang.Exception -> L22
            if (r3 == 0) goto L44
            goto L46
        L22:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.b2.man.ent92"
            java.lang.String r2 = "repnemefr"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SERVICE_CONTAINER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not associated with a fragment manager:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            r3 = r7
        L44:
            r6 = r7
            goto L4a
        L46:
            androidx.fragment.app.FragmentTransaction r6 = r3.beginTransaction()
        L4a:
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3 r5 = new com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3
            r5.<init>()
            r4 = 2131390288(0x7f0a6f50, float:1.8401143E38)
            if (r3 == 0) goto Ld2
            androidx.fragment.app.Fragment r8 = r3.findFragmentById(r4)
        L58:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SERVICE_CONTAINER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "changeMode fragment="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", oldFragment = "
            r1.append(r0)
            int r0 = r9.getId()
            r1.append(r0)
            java.lang.String r0 = " container_id = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r7)
            if (r3 == 0) goto Ld0
            java.util.List r0 = r3.getFragments()
            if (r0 == 0) goto Ld0
            java.util.Iterator r2 = r0.iterator()
        L8d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3
            if (r0 == 0) goto L8d
        L9b:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto Ld0
            int r0 = r1.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        La7:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SERVICE_CONTAINER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "innerId:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r7)
            if (r8 == 0) goto Ld4
            java.lang.String r0 = "changeMode replaceNewMessageFragment fragment not null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r7)
            if (r6 == 0) goto Lcd
            java.lang.String r0 = "message_fragment3_real"
            r6.replace(r4, r5, r0)
            r6.commitAllowingStateLoss()
        Lcd:
            return
        Lce:
            r1 = r7
            goto L9b
        Ld0:
            r3 = r7
            goto La7
        Ld2:
            r8 = r7
            goto L58
        Ld4:
            java.lang.String r0 = "fragment is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager.LJII(androidx.fragment.app.Fragment):void");
    }

    @JvmStatic
    public static final void LJ(Long l, boolean z) {
        int i;
        if (l != null && l.longValue() > 0) {
            B2cApi b2cApi = (B2cApi) C1831510xeU.LIZ(B2cApi.class);
            long jLongValue = l.longValue();
            if (z) {
                i = 1001;
            } else {
                i = 0;
            }
            b2cApi.mark(jLongValue, i).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(35), 7), new AConsumerS123S0100000_36((Function1) AFLambdaS377S0000000_19.get$arr$(357), 7), new Action() { // from class: X.0yV2
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    @JvmStatic
    public static final void LJIIJ(boolean z, boolean z2) {
        Boolean bool = LJ;
        Boolean bool2 = Boolean.TRUE;
        int i = 1;
        if (!Intrinsics.areEqual(bool, bool2) && z2) {
            LJ = bool2;
            C1754050vdY.LJ().LJJLJLI("sp_key_im_enterprise_mode_has_change", true);
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        try {
            Keva keva = c1754050vdYLJ.LIZ;
            if (!z) {
                i = 0;
            }
            keva.storeInt("key_im_enterprise_mode", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "seiment5multabmod1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
        LIZ.setValue(Boolean.valueOf(z));
        if (z) {
            C1861730yRE.LIZ().getClass();
            C20433614qh.LJIILIIL().F2(0, "tryProcessLabelForHistoryConv");
        }
        if (LJFF) {
            LJIIIIZZ(z);
        }
        PlatformAbility.LIZIZ.getAwemeNotice().LIZLLL();
    }
}
