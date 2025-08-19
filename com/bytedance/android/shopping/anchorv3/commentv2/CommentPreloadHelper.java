package com.bytedance.android.shopping.anchorv3.commentv2;

import X.C0DMV;
import X.C15S5;
import X.C15UM;
import X.C359220Dvx;
import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentPreloadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(6));

    public static boolean LIZ(CommentParams commentParams) {
        Object obj;
        Map<String, Object> extraParams;
        Object obj2 = null;
        if (commentParams != null && (extraParams = commentParams.getExtraParams()) != null) {
            obj = extraParams.get("comment_entrance");
        } else {
            obj = null;
            if (commentParams != null) {
            }
            if (Intrinsics.areEqual(obj, "comment_tag") && !Intrinsics.areEqual(obj2, ProfileManager.VERSION)) {
                return C359220Dvx.LIZ();
            }
        }
        Map<String, Object> extraParams2 = commentParams.getExtraParams();
        if (extraParams2 != null) {
            obj2 = extraParams2.get("preload_data_disabled");
        }
        return Intrinsics.areEqual(obj, "comment_tag") ? false : false;
    }

    public static void LIZLLL(Context context) {
        boolean z;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("CommentPreloadHelper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTabSliceTmp, context is null? ");
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (context == null && (context = ECAppInfoService.INSTANCE.getApplicationContext()) == null) {
            return;
        }
        eCLogService.tag("CommentPreloadHelper").i("preloadTabSliceTmp, ctx not null");
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "ec_comment", "ecommerce_comment_slice", C599240NVn.LIZIZ(context), AFLambdaS335S0000000_37.get$arr$(88), null, 16, null);
    }

    public static void LIZJ(int i, Context context) {
        C15UM.LIZ.getClass();
        C15S5 c15s5 = new C15S5();
        c15s5.a = i;
        C0DMV.LIZIZ(c15s5, context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20564715Sg LIZIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r20, boolean r21) {
        /*
            r13 = 0
            r4 = r20
            if (r4 == 0) goto La8
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r1 = r4.getEnterClickTagItem()
        L9:
            r2 = 1
            if (r1 == 0) goto La1
            boolean r0 = r1.isStat()
            if (r0 != 0) goto La1
            long r8 = r1.getId()
            r10 = 0
        L17:
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getECOM_TOP_COMMENT_ID_CONTROL()
            if (r0 == 0) goto L27
            boolean r0 = r1.isStat()
            if (r0 == 0) goto L27
            long r8 = r1.getId()
        L27:
            r15 = r21
            if (r4 == 0) goto L9e
            int r1 = r4.getDataType()
            r0 = 2
            if (r1 != r0) goto L9e
            if (r15 == 0) goto L9e
            r17 = 0
        L36:
            if (r4 == 0) goto L97
            boolean r0 = r4.isFromProductDetail()
            if (r0 != r2) goto L97
            com.bytedance.android.shopping.anchorv3.commentv2.api.PreviousPageEnum r0 = com.bytedance.android.shopping.anchorv3.commentv2.api.PreviousPageEnum.PRODUCT_DETAIL
            java.lang.String r21 = r0.getPage()
        L44:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 10
            r11 = 0
            if (r15 != 0) goto L55
            if (r4 == 0) goto L55
            java.util.List r13 = r4.getTopCommentIds()
        L55:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r3 = ""
            if (r4 == 0) goto L95
            int r0 = r4.getDataType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L66:
            java.lang.String r0 = "data_type"
            r2.put(r0, r1)
            if (r4 == 0) goto L7a
            java.util.Map r0 = r4.getPassedAbParams()
            if (r0 == 0) goto L7a
            java.lang.String r0 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r0)
            if (r0 == 0) goto L7a
            r3 = r0
        L7a:
            java.lang.String r0 = "ab_params"
            r2.put(r0, r3)
            java.lang.String r14 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r2)
            r16 = 0
            java.lang.String r18 = ""
            if (r4 == 0) goto L92
            long r19 = r4.getPassedTagVersion()
        L8d:
            X.15Sg r0 = X.C20564215Sb.LIZ(r4, r5, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r21)
            return r0
        L92:
            r19 = 0
            goto L8d
        L95:
            r1 = r3
            goto L66
        L97:
            com.bytedance.android.shopping.anchorv3.commentv2.api.PreviousPageEnum r0 = com.bytedance.android.shopping.anchorv3.commentv2.api.PreviousPageEnum.COMMENT_PAGE
            java.lang.String r21 = r0.getPage()
            goto L44
        L9e:
            r17 = 1
            goto L36
        La1:
            r8 = 1
            r10 = 1
            if (r1 == 0) goto L27
            goto L17
        La8:
            r1 = r13
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper.LIZIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentParams, boolean):X.15Sg");
    }
}
