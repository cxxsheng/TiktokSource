package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods;

import X.C0K4F;
import X.C1732760v5D;
import X.C1733000v5b;
import X.C1736770vBg;
import X.C20453114tq;
import X.C20453214tr;
import X.C576640Mcl;
import Y.AConsumerS106S0100000_19;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.abtest.ABLogOffImSocialInfoSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ec.ECApi;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ShareAwemeAnchorCommerceInfoHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(8);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIZ(1);
        c20453214tr.LJIIIIZZ(86400);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 8 && C1732760v5D.LIZLLL(message)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfoLIZJ = C1732760v5D.LIZJ(message, null);
        if (anchorCommerceInfoLIZJ == null || (str = anchorCommerceInfoLIZJ.productId) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) throws JSONException {
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfoLIZJ;
        String str;
        ShareAwemeContent shareAwemeContent;
        String str2;
        Integer numValueOf;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo2;
        String str3;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo3;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo4;
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = new JSONObject();
        Iterator<T> it = messages.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Message message = (Message) it.next();
            if (message != null && (anchorCommerceInfoLIZJ = C1732760v5D.LIZJ(message, null)) != null && (str = anchorCommerceInfoLIZJ.productId) != null) {
                arrayList.add(str);
                linkedHashMap.put(str, message);
                if (message.getContentObj() instanceof ShareAwemeContent) {
                    Object contentObj = message.getContentObj();
                    Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                    shareAwemeContent = (ShareAwemeContent) contentObj;
                } else {
                    IMLog.i("the contentObj is null");
                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                    if (baseContentLIZ instanceof ShareAwemeContent) {
                        shareAwemeContent = (ShareAwemeContent) baseContentLIZ;
                    }
                }
                if (shareAwemeContent != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    ShareAwemeContent.ContentAnchorInfo anchorInfo = shareAwemeContent.getAnchorInfo();
                    if (anchorInfo != null && (commerceInfo4 = anchorInfo.getCommerceInfo()) != null) {
                        str2 = commerceInfo4.channelId;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        ShareAwemeContent.ContentAnchorInfo anchorInfo2 = shareAwemeContent.getAnchorInfo();
                        if (anchorInfo2 != null && (commerceInfo3 = anchorInfo2.getCommerceInfo()) != null) {
                            str3 = commerceInfo3.channelId;
                        } else {
                            str3 = null;
                        }
                        jSONObject2.put("product_channel_id", str3);
                    }
                    ShareAwemeContent.ContentAnchorInfo anchorInfo3 = shareAwemeContent.getAnchorInfo();
                    if (anchorInfo3 == null || (commerceInfo2 = anchorInfo3.getCommerceInfo()) == null || commerceInfo2.channelType != -1) {
                        z = false;
                    }
                    if (!z) {
                        ShareAwemeContent.ContentAnchorInfo anchorInfo4 = shareAwemeContent.getAnchorInfo();
                        if (anchorInfo4 != null && (commerceInfo = anchorInfo4.getCommerceInfo()) != null) {
                            numValueOf = Integer.valueOf(commerceInfo.channelType);
                        } else {
                            numValueOf = null;
                        }
                        jSONObject2.put("product_channel_type", numValueOf);
                    } else {
                        jSONObject2.put("product_channel_type", 0);
                    }
                    jSONObject.put(str, jSONObject2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!((Boolean) ABLogOffImSocialInfoSetting.LIZ.getValue()).booleanValue()) {
            ArrayList arrayList3 = new ArrayList();
            ECApi.LIZ.getClass();
            ECApi value = ECApi.Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String strLIZLLL = UExKt.LIZLLL(arrayList);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Disposable disposableSubscribe = value.getAwemeCommerceInfo(strLIZLLL, "1002", 1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(this, (ShareAwemeAnchorCommerceInfoHandler) arrayList3, (List<C20453114tq>) linkedHashMap, (Map<String, Message>) 20), 155), new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, (ShareAwemeAnchorCommerceInfoHandler) arrayList3, (List<C20453114tq>) 87), 155));
            Intrinsics.checkNotNull(disposableSubscribe);
            arrayList2.add(disposableSubscribe);
        }
        return arrayList2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ instanceof ShareAwemeContent) && baseContentLIZ != null && (obj instanceof C1733000v5b)) {
            ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfo = (ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo) C0K4F.LIZIZ(ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo.class, message.getLocalExt().get("l:aweme_share_anchor_commerce_info"));
            if (anchorCommerceInfo == null) {
                anchorCommerceInfo = new ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo();
            }
            C1733000v5b c1733000v5b = (C1733000v5b) obj;
            if (c1733000v5b.LIZ() != anchorCommerceInfo.priceReal) {
                anchorCommerceInfo.priceReal = c1733000v5b.LIZ();
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.equals(c1733000v5b.LIZIZ(), anchorCommerceInfo.priceDes)) {
                anchorCommerceInfo.priceDes = c1733000v5b.LIZIZ();
            } else if (!z) {
                return;
            }
            Map<String, String> localExt = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("l:aweme_share_anchor_commerce_info", GsonUtil.LJIIJJI(anchorCommerceInfo));
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
        }
    }
}
