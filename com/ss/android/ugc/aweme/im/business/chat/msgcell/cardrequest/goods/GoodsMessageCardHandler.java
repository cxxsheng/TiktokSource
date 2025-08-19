package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods;

import X.C1736770vBg;
import X.C1748690vUu;
import X.C20453214tr;
import X.C2385691IKm;
import X.C2385711IKo;
import X.C2385721IKp;
import X.C576640Mcl;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class GoodsMessageCardHandler extends AbsMessageCardRequestHandler {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZLLL = "GoodsHandlerMessageCard";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(26);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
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

    public static String LJIILL(Message message) {
        String str;
        ShareWebContent shareWebContent;
        ShareWebContent.ImExtra imExtra;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContentLIZ) != null && (imExtra = shareWebContent.getImExtra()) != null && (groupBuyTrackParams = imExtra.groupBuyTrackParams) != null) {
            str = groupBuyTrackParams.productId;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        ShareWebContent shareWebContent;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() != 26) {
            return false;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof ShareWebContent) || (shareWebContent = (ShareWebContent) baseContentLIZ) == null || shareWebContent.getAweType() != 2604 || TextUtils.isEmpty(LJIILL(message))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096 A[Catch: Exception -> 0x00ff, TRY_ENTER, TryCatch #0 {Exception -> 0x00ff, blocks: (B:42:0x0098, B:44:0x00a3, B:48:0x00ad, B:49:0x00af, B:50:0x00b8, B:52:0x00be, B:54:0x00c4, B:59:0x00d5, B:61:0x00db, B:65:0x00ee, B:66:0x00f0, B:58:0x00cd, B:41:0x0096), top: B:99:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:42:0x0098, B:44:0x00a3, B:48:0x00ad, B:49:0x00af, B:50:0x00b8, B:52:0x00be, B:54:0x00c4, B:59:0x00d5, B:61:0x00db, B:65:0x00ee, B:66:0x00f0, B:58:0x00cd, B:41:0x0096), top: B:99:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cd A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:42:0x0098, B:44:0x00a3, B:48:0x00ad, B:49:0x00af, B:50:0x00b8, B:52:0x00be, B:54:0x00c4, B:59:0x00d5, B:61:0x00db, B:65:0x00ee, B:66:0x00f0, B:58:0x00cd, B:41:0x0096), top: B:99:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:42:0x0098, B:44:0x00a3, B:48:0x00ad, B:49:0x00af, B:50:0x00b8, B:52:0x00be, B:54:0x00c4, B:59:0x00d5, B:61:0x00db, B:65:0x00ee, B:66:0x00f0, B:58:0x00cd, B:41:0x0096), top: B:99:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<io.reactivex.disposables.Disposable> LJIIL(java.util.List<com.bytedance.im.core.model.Message> r13) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsMessageCardHandler.LJIIL(java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        ShareWebContent shareWebContent;
        int iIntValue;
        Integer numValueOf;
        ShareWebContent.ImExtra imExtra;
        ShareWebContent.ImExtra imExtra2;
        List<String> list;
        Long lLIZJ;
        String string;
        Long lLIZ;
        String strLJI;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        String string2 = null;
        if ((baseContentLIZ instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContentLIZ) != null && (obj instanceof C2385691IKm)) {
            C2385691IKm c2385691IKm = (C2385691IKm) obj;
            if (!C2385711IKo.LIZ(c2385691IKm)) {
                IMLog.i(this.LIZLLL, "isValidShareInfoData");
                return;
            }
            Integer numLIZJ = c2385691IKm.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            if ((message.getLocalExt().get("local_goods_play_status") == null || !Intrinsics.areEqual(String.valueOf(iIntValue), message.getLocalExt().get("local_goods_play_status"))) && (numValueOf = Integer.valueOf(iIntValue)) != null) {
                int iIntValue2 = numValueOf.intValue();
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("local_goods_play_status", String.valueOf(iIntValue2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateMessage setCardShowStatus ");
                sb.append(iIntValue2);
                StringBuilderCache.release(sb);
            }
            if (shareWebContent.getImExtra() == null) {
                shareWebContent.setImExtra(new ShareWebContent.ImExtra());
            }
            ShareWebContent.ImExtra imExtra3 = shareWebContent.getImExtra();
            if (imExtra3 != null) {
                imExtra3.groupBuyGoodsName = c2385691IKm.LJ();
            }
            ShareWebContent.ImExtra imExtra4 = shareWebContent.getImExtra();
            if (imExtra4 != null) {
                C2385721IKp c2385721IKpLIZLLL = c2385691IKm.LIZLLL();
                if (c2385721IKpLIZLLL != null) {
                    strLJI = c2385721IKpLIZLLL.LJI();
                } else {
                    strLJI = null;
                }
                imExtra4.groupBuyType = strLJI;
            }
            ShareWebContent.ImExtra imExtra5 = shareWebContent.getImExtra();
            if ((imExtra5 == null || imExtra5.groupBuyTrackParams == null) && (imExtra = shareWebContent.getImExtra()) != null) {
                imExtra.groupBuyTrackParams = new ShareWebContent.GroupBuyTrackParams();
            }
            ShareWebContent.ImExtra imExtra6 = shareWebContent.getImExtra();
            if (imExtra6 != null) {
                C2385721IKp c2385721IKpLIZLLL2 = c2385691IKm.LIZLLL();
                if (c2385721IKpLIZLLL2 != null && (lLIZ = c2385721IKpLIZLLL2.LIZ()) != null) {
                    string = lLIZ.toString();
                } else {
                    string = null;
                }
                imExtra6.groupBuyDiscountPrice = string;
            }
            ShareWebContent.ImExtra imExtra7 = shareWebContent.getImExtra();
            if (imExtra7 != null) {
                C2385721IKp c2385721IKpLIZLLL3 = c2385691IKm.LIZLLL();
                if (c2385721IKpLIZLLL3 != null && (lLIZJ = c2385721IKpLIZLLL3.LIZJ()) != null) {
                    string2 = lLIZJ.toString();
                }
                imExtra7.groupBuyPrice = string2;
            }
            List<String> listLIZ = c2385691IKm.LIZ();
            ShareWebContent.ImExtra imExtra8 = shareWebContent.getImExtra();
            if (imExtra8 != null && (list = imExtra8.groupBuyCoverUrls) != null) {
                list.clear();
            }
            if (listLIZ != null && C1748690vUu.LIZIZ(listLIZ) && (imExtra2 = shareWebContent.getImExtra()) != null) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (String str : listLIZ) {
                    if (i < 3 && !TextUtils.isEmpty(str)) {
                        i++;
                        arrayList.add(str);
                    }
                }
                imExtra2.groupBuyCoverUrls = arrayList;
            }
            message.setContent(GsonUtil.LJIIJJI(shareWebContent));
            CommonExtKt.LJJJZ(message, ShareWebContent.class, false);
            UpdateMessageParam.LJIIIIZZ.getClass();
            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
            builder.LIZJ = true;
            builder.LIZLLL = true;
            C1736770vBg.LJJIFFI(message, builder.LIZ());
        }
    }
}
