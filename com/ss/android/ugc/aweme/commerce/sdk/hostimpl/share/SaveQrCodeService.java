package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share;

import X.C1027390cjW;
import X.C1027810ckC;
import X.C20669415nd;
import X.C20669615nf;
import X.C617090O2e;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.share.IECSaveQrCodeService;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SaveQrCodeService implements IECSaveQrCodeService {
    @Override // com.bytedance.android.ec.host.api.share.IECSaveQrCodeService
    public final boolean checkIsWechatInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new WechatChannel().isInstalled(context);
    }

    @Override // com.bytedance.android.ec.host.api.share.IECSaveQrCodeService
    public final void saveQrCode(final Context context, String str, final int i, final Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        iShareUtilServiceLJJJLIIL.LJJJJJ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, null, false, new Function3<Boolean, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService.saveQrCode.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r13, java.lang.String r14, java.lang.String r15) {
                /*
                    r12 = this;
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r11 = r13.booleanValue()
                    java.lang.String r14 = (java.lang.String) r14
                    java.lang.String r15 = (java.lang.String) r15
                    java.lang.String r0 = "path"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    r2 = 0
                    r10 = 5
                    r9 = 3
                    r8 = 4
                    r7 = 1
                    r6 = 7
                    r5 = 6
                    if (r1 == r5) goto L7d
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    if (r1 == r6) goto L7d
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    if (r1 == r7) goto L7d
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    if (r1 == r9) goto L7d
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    if (r1 == r8) goto L7d
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    if (r1 == r10) goto L7d
                    int r1 = r2
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r0 = r3
                    r0.getClass()
                    r0 = 2
                    if (r1 != r0) goto L6d
                    android.content.Context r1 = r4
                    if (r11 == 0) goto L79
                    r0 = 2131826847(0x7f11189f, float:1.928659E38)
                L62:
                    java.lang.String r0 = r1.getString(r0)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0, r2)
                    r0.show()
                L6d:
                    kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit> r1 = r5
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
                    r1.invoke(r0, r15)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L79:
                    r0 = 2131826846(0x7f11189e, float:1.9286588E38)
                    goto L62
                L7d:
                    android.content.Context r4 = r4
                    java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                    android.content.Context r1 = r4
                    if (r11 == 0) goto Lc4
                    r0 = 2131826849(0x7f1118a1, float:1.9286594E38)
                L8a:
                    java.lang.String r0 = r1.getString(r0)
                    r3.append(r0)
                    com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService r1 = r3
                    int r0 = r2
                    r1.getClass()
                    if (r0 == r7) goto Lc1
                    if (r0 != r8) goto Lad
                    java.lang.String r0 = "QQ"
                L9e:
                    r3.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r4, r0, r2)
                    r0.show()
                    goto L6d
                Lad:
                    if (r0 != r9) goto Lb2
                    java.lang.String r0 = "朋友圈"
                    goto L9e
                Lb2:
                    if (r0 != r6) goto Lb7
                    java.lang.String r0 = "qq空间"
                    goto L9e
                Lb7:
                    if (r0 != r10) goto Lbc
                    java.lang.String r0 = "今日头条"
                    goto L9e
                Lbc:
                    if (r0 != r5) goto Lc1
                    java.lang.String r0 = "微博"
                    goto L9e
                Lc1:
                    java.lang.String r0 = "微信"
                    goto L9e
                Lc4:
                    r0 = 2131826845(0x7f11189d, float:1.9286586E38)
                    goto L8a
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.share.SaveQrCodeService.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.share.IECSaveQrCodeService
    public final void getGoodQRCodeScreenShotBitmap(Context context, String paramsString, Bitmap screenshotBitmap, Function2<? super Boolean, ? super String, Unit> callback) throws JSONException {
        long jLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paramsString, "paramsString");
        Intrinsics.checkNotNullParameter(screenshotBitmap, "screenshotBitmap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectLJ = C1027390cjW.LJ(paramsString);
        String str = "";
        if (jSONObjectLJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C617090O2e.LIZ(linkedHashMap, jSONObjectLJ);
            String str2 = (String) linkedHashMap.get("promotion_source");
            if (str2 != null) {
                jLJFF = C1027390cjW.LJFF(BaseDetailPromotion.SourceType.UNKNOWN.getType(), str2);
            } else {
                jLJFF = -1;
            }
            String str3 = (String) linkedHashMap.get("author_id");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) linkedHashMap.get("sec_author_id");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) linkedHashMap.get("item_id");
            if (str5 == null) {
                str5 = "";
            }
            String str6 = (String) linkedHashMap.get("meta_param");
            if (str6 == null) {
                str6 = "";
            }
            JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(C1027810ckC.LIZ(str6, "scan_qr"));
            jSONObjectLIZLLL.put("promotion_source", jLJFF);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
            String str7 = (String) linkedHashMap.get("product_id");
            if (str7 == null) {
                str7 = "";
            }
            String str8 = (String) linkedHashMap.get(MiPushMessage.KEY_TITLE);
            if (str8 == null) {
                str8 = "";
            }
            C1027390cjW.LJFF(0L, (String) linkedHashMap.get("price"));
            String str9 = (String) linkedHashMap.get("promotion_id");
            if (str9 == null) {
                str9 = "";
            }
            String str10 = (String) linkedHashMap.get("request_additions");
            if (str10 == null) {
                str10 = "";
            }
            String str11 = (String) linkedHashMap.get("shop_id");
            if (str11 != null) {
                str = str11;
            }
            new C20669415nd(context, new C20669615nf(str3, str4, str5, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str7, str8, str9, str10, str), screenshotBitmap, callback).getQRCode();
            return;
        }
        callback.invoke(Boolean.FALSE, "");
    }
}
