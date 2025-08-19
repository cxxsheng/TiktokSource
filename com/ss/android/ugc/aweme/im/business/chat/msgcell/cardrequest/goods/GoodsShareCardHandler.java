package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods;

import X.C1736770vBg;
import X.C20453214tr;
import X.C2385691IKm;
import X.C2385711IKo;
import X.C2385721IKp;
import X.C576640Mcl;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class GoodsShareCardHandler extends AbsMessageCardRequestHandler {
    public final String LIZLLL = "GoodsShareCardHandler";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(61);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIZ(1);
        c20453214tr.LJIIIIZZ(86400);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    public static String LJIILL(Message message) {
        String productId;
        ShareGoodContent shareGoodContent;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof ShareGoodContent) && (shareGoodContent = (ShareGoodContent) baseContentLIZ) != null) {
            productId = shareGoodContent.getProductId();
        } else {
            productId = null;
        }
        if (TextUtils.isEmpty(productId)) {
            return null;
        }
        return productId;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String strLJIILL = LJIILL(message);
        if (strLJIILL == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return strLJIILL;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b A[Catch: Exception -> 0x00f4, TRY_ENTER, TryCatch #0 {Exception -> 0x00f4, blocks: (B:38:0x008d, B:40:0x0098, B:44:0x00a2, B:45:0x00a4, B:46:0x00ad, B:48:0x00b3, B:50:0x00b9, B:55:0x00ca, B:57:0x00d0, B:61:0x00e3, B:62:0x00e5, B:54:0x00c2, B:37:0x008b), top: B:94:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3 A[Catch: Exception -> 0x00f4, TryCatch #0 {Exception -> 0x00f4, blocks: (B:38:0x008d, B:40:0x0098, B:44:0x00a2, B:45:0x00a4, B:46:0x00ad, B:48:0x00b3, B:50:0x00b9, B:55:0x00ca, B:57:0x00d0, B:61:0x00e3, B:62:0x00e5, B:54:0x00c2, B:37:0x008b), top: B:94:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2 A[Catch: Exception -> 0x00f4, TryCatch #0 {Exception -> 0x00f4, blocks: (B:38:0x008d, B:40:0x0098, B:44:0x00a2, B:45:0x00a4, B:46:0x00ad, B:48:0x00b3, B:50:0x00b9, B:55:0x00ca, B:57:0x00d0, B:61:0x00e3, B:62:0x00e5, B:54:0x00c2, B:37:0x008b), top: B:94:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0 A[Catch: Exception -> 0x00f4, TryCatch #0 {Exception -> 0x00f4, blocks: (B:38:0x008d, B:40:0x0098, B:44:0x00a2, B:45:0x00a4, B:46:0x00ad, B:48:0x00b3, B:50:0x00b9, B:55:0x00ca, B:57:0x00d0, B:61:0x00e3, B:62:0x00e5, B:54:0x00c2, B:37:0x008b), top: B:94:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<io.reactivex.disposables.Disposable> LJIIL(java.util.List<com.bytedance.im.core.model.Message> r13) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsShareCardHandler.LJIIL(java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        ShareGoodContent shareGoodContent;
        long jLongValue;
        boolean z;
        long jLongValue2;
        long jLongValue3;
        Long lValueOf;
        Long lValueOf2;
        Long lLJ;
        Long lLIZ;
        Long lLIZJ;
        Long lLJFF;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        String strLIZLLL = null;
        if ((baseContentLIZ instanceof ShareGoodContent) && (shareGoodContent = (ShareGoodContent) baseContentLIZ) != null && (obj instanceof C2385691IKm)) {
            C2385691IKm c2385691IKm = (C2385691IKm) obj;
            if (!C2385711IKo.LIZ(c2385691IKm)) {
                IMLog.i(this.LIZLLL, "isValidShareInfoData");
                return;
            }
            C2385721IKp c2385721IKpLIZLLL = c2385691IKm.LIZLLL();
            long jLongValue4 = 0;
            if (c2385721IKpLIZLLL != null && (lLJFF = c2385721IKpLIZLLL.LJFF()) != null) {
                jLongValue = lLJFF.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue != shareGoodContent.getSaleCount()) {
                shareGoodContent.setSaleCount(jLongValue);
                z = true;
            } else {
                z = false;
            }
            C2385721IKp c2385721IKpLIZLLL2 = c2385691IKm.LIZLLL();
            if (c2385721IKpLIZLLL2 != null && (lLIZJ = c2385721IKpLIZLLL2.LIZJ()) != null) {
                jLongValue2 = lLIZJ.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jLongValue2 != shareGoodContent.getPrice()) {
                shareGoodContent.setPrice(jLongValue2);
                z = true;
            }
            C2385721IKp c2385721IKpLIZLLL3 = c2385691IKm.LIZLLL();
            if (c2385721IKpLIZLLL3 != null && (lLIZ = c2385721IKpLIZLLL3.LIZ()) != null) {
                jLongValue3 = lLIZ.longValue();
            } else {
                jLongValue3 = 0;
            }
            String str = message.getLocalExt().get("l:share_good_info_discount_price");
            if (str != null) {
                lValueOf = Long.valueOf(Long.parseLong(str));
            } else {
                lValueOf = null;
            }
            if (lValueOf == null || jLongValue3 != lValueOf.longValue()) {
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("l:share_good_info_discount_price", String.valueOf(jLongValue3));
                z = true;
            }
            C2385721IKp c2385721IKpLIZLLL4 = c2385691IKm.LIZLLL();
            if (c2385721IKpLIZLLL4 != null && (lLJ = c2385721IKpLIZLLL4.LJ()) != null) {
                jLongValue4 = lLJ.longValue();
            }
            String str2 = message.getLocalExt().get("l:share_good_info_regular_price");
            if (str2 == null || (lValueOf2 = Long.valueOf(Long.parseLong(str2))) == null || jLongValue4 != lValueOf2.longValue()) {
                Map<String, String> localExt2 = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                localExt2.put("l:share_good_info_regular_price", String.valueOf(jLongValue4));
                z = true;
            }
            C2385721IKp c2385721IKpLIZLLL5 = c2385691IKm.LIZLLL();
            if (c2385721IKpLIZLLL5 != null) {
                strLIZLLL = c2385721IKpLIZLLL5.LIZLLL();
            }
            if (!TextUtils.equals(strLIZLLL, message.getLocalExt().get("l:share_good_info_price_desc"))) {
                Map<String, String> localExt3 = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt3, "getLocalExt(...)");
                localExt3.put("l:share_good_info_price_desc", strLIZLLL);
            } else {
                if (z) {
                }
                IMLog.i(this.LIZLLL, "updateMessage ShareGoodContent suc ");
            }
            IMLog.i("need update msg");
            message.setContent(GsonUtil.LJIIJJI(shareGoodContent));
            CommonExtKt.LJJJZ(message, ShareGoodContent.class, false);
            UpdateMessageParam.LJIIIIZZ.getClass();
            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
            builder.LIZJ = true;
            builder.LIZLLL = true;
            C1736770vBg.LJJIFFI(message, builder.LIZ());
            IMLog.i(this.LIZLLL, "updateMessage ShareGoodContent suc ");
        }
    }
}
