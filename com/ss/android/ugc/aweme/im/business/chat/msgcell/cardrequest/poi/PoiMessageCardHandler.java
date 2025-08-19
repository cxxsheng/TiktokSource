package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi;

import X.C1736770vBg;
import X.C1748690vUu;
import X.C20453214tr;
import X.C2385691IKm;
import X.C2385711IKo;
import X.C2385721IKp;
import X.C570490MIy;
import X.C576640Mcl;
import X.C835690Wjc;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PoiMessageCardHandler extends AbsMessageCardRequestHandler {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZLLL = "PoiHandlerMessageCard";

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(20);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    public static String LJIILL(Message message) {
        String poiId;
        SharePoiContent sharePoiContent;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof SharePoiContent) && (sharePoiContent = (SharePoiContent) baseContentLIZ) != null) {
            poiId = sharePoiContent.getPoiId();
        } else {
            poiId = null;
        }
        if (TextUtils.isEmpty(poiId)) {
            return null;
        }
        return poiId;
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 20 && !TextUtils.isEmpty(LJIILL(message)) && !C570490MIy.LIZ(message)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[Catch: Exception -> 0x00fb, TRY_ENTER, TryCatch #0 {Exception -> 0x00fb, blocks: (B:40:0x0094, B:42:0x009f, B:46:0x00a9, B:47:0x00ab, B:48:0x00b4, B:50:0x00ba, B:52:0x00c0, B:57:0x00d1, B:59:0x00d7, B:63:0x00ea, B:64:0x00ec, B:56:0x00c9, B:39:0x0092), top: B:97:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:40:0x0094, B:42:0x009f, B:46:0x00a9, B:47:0x00ab, B:48:0x00b4, B:50:0x00ba, B:52:0x00c0, B:57:0x00d1, B:59:0x00d7, B:63:0x00ea, B:64:0x00ec, B:56:0x00c9, B:39:0x0092), top: B:97:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9 A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:40:0x0094, B:42:0x009f, B:46:0x00a9, B:47:0x00ab, B:48:0x00b4, B:50:0x00ba, B:52:0x00c0, B:57:0x00d1, B:59:0x00d7, B:63:0x00ea, B:64:0x00ec, B:56:0x00c9, B:39:0x0092), top: B:97:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7 A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:40:0x0094, B:42:0x009f, B:46:0x00a9, B:47:0x00ab, B:48:0x00b4, B:50:0x00ba, B:52:0x00c0, B:57:0x00d1, B:59:0x00d7, B:63:0x00ea, B:64:0x00ec, B:56:0x00c9, B:39:0x0092), top: B:97:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<io.reactivex.disposables.Disposable> LJIIL(java.util.List<com.bytedance.im.core.model.Message> r13) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.PoiMessageCardHandler.LJIIL(java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        SharePoiContent sharePoiContent;
        int iIntValue;
        Integer numValueOf;
        String strLJI;
        String strLIZIZ;
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof SharePoiContent) && (sharePoiContent = (SharePoiContent) baseContentLIZ) != null && (obj instanceof C2385691IKm)) {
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
            if ((message.getLocalExt().get("local_poi_play_status") == null || !Intrinsics.areEqual(String.valueOf(iIntValue), message.getLocalExt().get("local_poi_play_status"))) && (numValueOf = Integer.valueOf(iIntValue)) != null) {
                int iIntValue2 = numValueOf.intValue();
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("local_poi_play_status", String.valueOf(iIntValue2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateMessage setCardShowStatus ");
                sb.append(iIntValue2);
                StringBuilderCache.release(sb);
            }
            sharePoiContent.setTitle(c2385691IKm.LJ());
            C2385721IKp c2385721IKpLIZLLL = c2385691IKm.LIZLLL();
            if (c2385721IKpLIZLLL != null) {
                strLJI = c2385721IKpLIZLLL.LJI();
            } else {
                strLJI = null;
            }
            sharePoiContent.setPoiType(strLJI);
            C2385721IKp c2385721IKpLIZLLL2 = c2385691IKm.LIZLLL();
            if (c2385721IKpLIZLLL2 != null) {
                strLIZIZ = c2385721IKpLIZLLL2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sharePoiContent.setLocation(strLIZIZ);
            try {
                C2385721IKp c2385721IKpLIZLLL3 = ((C2385691IKm) obj).LIZLLL();
                if (c2385721IKpLIZLLL3 == null || (numberValueOf = c2385721IKpLIZLLL3.LIZJ()) == null) {
                    numberValueOf = Float.valueOf(0.0f);
                }
                sharePoiContent.setPrice(String.valueOf(Math.round(numberValueOf.floatValue() / 100)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.car3.p.poi113", "ume", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            List<UrlModel> coverUrl = sharePoiContent.getCoverUrl();
            if (coverUrl != null) {
                coverUrl.clear();
            }
            List<String> listLIZ = c2385691IKm.LIZ();
            if (listLIZ != null && C1748690vUu.LIZIZ(listLIZ)) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (String str : listLIZ) {
                    if (i < 3 && !TextUtils.isEmpty(str)) {
                        i++;
                        UrlModel urlModelLIZ = C835690Wjc.LIZ(0, 0, null, str);
                        if (urlModelLIZ == null) {
                            urlModelLIZ = new UrlModel();
                        }
                        arrayList.add(urlModelLIZ);
                    }
                }
                sharePoiContent.setCoverUrl(arrayList);
            }
            message.setContent(GsonUtil.LJIIJJI(sharePoiContent));
            CommonExtKt.LJJJZ(message, SharePoiContent.class, false);
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJ);
        }
    }
}
