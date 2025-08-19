package com.ss.android.ugc.aweme.im.sdk.core.init;

import X.C1861990yRe;
import X.HandlerC640402Vb;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.im.sdk.core.init.HLGImRainBubbleFor2023SpringFestival;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class HLGImRainBubbleFor2023SpringFestival {
    public static JSONObject LIZ;
    public static long LIZIZ;
    public static final HandlerC640402Vb LIZJ;
    public static final Lazy LIZLLL;

    public static long LIZLLL() {
        return SpecActUtilImpl.LIZIZ().getServerTime();
    }

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.02Vb
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 1) {
                        JSONObject jSONObject = HLGImRainBubbleFor2023SpringFestival.LIZ;
                        Object obj = msg.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        HLGImRainBubbleFor2023SpringFestival.LIZ(((Integer) obj).intValue() + 1, "handleMessage");
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HLGImRainBubbleFor2023SpringFestival_<clinit>");
        LIZJ = (HandlerC640402Vb) transmitHandler;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(399));
        System.currentTimeMillis();
    }

    public static void LIZJ(String str) {
        String strOptString;
        String badgeText;
        JSONObject jSONObject = LIZ;
        String badgeText2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("desc");
        } else {
            strOptString = null;
        }
        LIZ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissBubble from:");
        sb.append(str);
        sb.append(' ');
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            badgeText = bottomTabAbility.getBadgeText("homepage_notification");
        } else {
            badgeText = null;
        }
        sb.append(badgeText);
        sb.append(' ');
        sb.append(strOptString);
        StringBuilderCache.release(sb);
        if (strOptString != null && strOptString.length() > 0) {
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null) {
                badgeText2 = bottomTabAbility2.getBadgeText("homepage_notification");
            }
            if (Intrinsics.areEqual(strOptString, badgeText2)) {
                IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility3 != null) {
                    bottomTabAbility3.showBadgeText("homepage_notification", "", "homepage_notification", "", AFLambdaS365S0000000_12.get$arr$(408), null, null, null);
                }
                C1861990yRe.LJFF().LIZ(true);
            }
        }
    }

    public static void LIZIZ(int i, long j) {
        long j2 = LIZIZ;
        if (j2 == 0 || j2 < System.currentTimeMillis() || j < LIZIZ) {
            LIZIZ = j;
            long jCurrentTimeMillis = j - System.currentTimeMillis();
            HandlerC640402Vb handlerC640402Vb = LIZJ;
            QmiHandler.removeMessages2(handlerC640402Vb, 1);
            Message messageObtainMessage = handlerC640402Vb.obtainMessage(1);
            messageObtainMessage.obj = Integer.valueOf(i);
            handlerC640402Vb.sendMessageDelayed(messageObtainMessage, jCurrentTimeMillis);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final int r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.init.HLGImRainBubbleFor2023SpringFestival.LIZ(int, java.lang.String):void");
    }
}
