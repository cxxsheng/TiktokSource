package kotlin.jvm.internal;

import X.C1817510xHu;
import X.C1822560xQ3;
import android.content.res.Resources;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.model.FlowerTaskModel;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xrsdk.api.model.XrFlowerTaskParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes31.dex */
public class ALambdaS88S2100000_36 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS88S2100000_36 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.0xpH r6 = (X.AbstractC1838200xpH) r6
            com.google.android.material.bottomsheet.BottomSheetDialog r7 = (com.google.android.material.bottomsheet.BottomSheetDialog) r7
            java.lang.String r0 = "callbackStatus"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = X.C1848800y6N.LIZ
            java.lang.String r1 = r5.s1
            java.lang.String r0 = r5.s0
            r2 = 0
            X.C1848800y6N.LJJIJIIJIL(r1, r0, r2)
            boolean r0 = r6 instanceof X.C1070370dqq
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom r0 = r6.LIZIZ
            if (r0 == 0) goto L69
            int[] r1 = X.C1840230xsY.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L62
            r0 = 2
            if (r1 == r0) goto L5b
            r0 = 3
            if (r1 == r0) goto L54
            r0 = 4
            if (r1 != r0) goto L69
            com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus r0 = com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus.F2F_CREATE
            int r4 = r0.getValue()
        L35:
            java.lang.Object r3 = r5.l2
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            if (r3 == 0) goto L4e
            X.0dqq r6 = (X.C1070370dqq) r6
            java.lang.String r1 = r6.LIZJ
            java.lang.Long r0 = r6.LIZLLL
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.toString()
        L47:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r3.invoke(r1, r2, r0)
        L4e:
            com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt.dismissSafely(r7)
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus r0 = com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus.PSW_CREATE
            int r4 = r0.getValue()
            goto L35
        L5b:
            com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus r0 = com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus.QQ_CREATE
            int r4 = r0.getValue()
            goto L35
        L62:
            com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus r0 = com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus.WECHAT_CREATE
            int r4 = r0.getValue()
            goto L35
        L69:
            com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus r0 = com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus.CREATE
            int r4 = r0.getValue()
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S2100000_36.invoke$1(kotlin.jvm.internal.ALambdaS88S2100000_36, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S2100000_36 aLambdaS88S2100000_36, Object obj, Object obj2) throws Resources.NotFoundException {
        String strLIZIZ;
        XrEvnModel xrEvnModel;
        FlowerTaskModel flowerTaskModel;
        XrFlowerTaskParam xrFlowerTaskParam;
        Integer num = (Integer) obj;
        String str = (String) obj2;
        if (num != null && num.intValue() == 0) {
            ((FlowerTaskModel) aLambdaS88S2100000_36.l2).getClass();
            FlowerTaskModel.LIZ().storeString(aLambdaS88S2100000_36.s0, aLambdaS88S2100000_36.s1);
            String string = XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11ba72);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (((xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null && (flowerTaskModel = xrEvnModel.getFlowerTaskModel()) != null && (xrFlowerTaskParam = flowerTaskModel.LIZIZ) != null && (strLIZIZ = xrFlowerTaskParam.getTaskToast()) != null) || (strLIZIZ = XrCallingTaskSettings.LIZIZ()) != null) && strLIZIZ.length() != 0) {
                string = strLIZIZ;
            }
            XrToast xrToast = XrToast.a;
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, string, toastType, null);
        } else {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLiveTaskFinish statusCode: ");
            sb.append(num);
            sb.append(", statusMsg: ");
            sb.append(str);
            C1822560xQ3.LIZLLL(xrRtcLogger, "FlowerFloatWidget", null, StringBuilderCache.release(sb), 2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S2100000_36(FlowerTaskModel flowerTaskModel, String str, String str2, int i) {
        super(2);
        this.$t = i;
        this.l2 = flowerTaskModel;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S2100000_36(String str, String str2, String str3, Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        super(2);
        this.$t = function3;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }
}
