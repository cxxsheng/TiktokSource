package kotlin.jvm.internal;

import X.C0OWQ;
import X.C15Z7;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.process.ProcessDomain;
import com.bytedance.android.ec.model.response.ShowOrderInfo;
import com.bytedance.android.ec.sdk.helper.ECOrderShowOffService;
import com.bytedance.android.shopping.anchorv3.comment.helper.CommentPublishHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.ui.ec.widget.loading.ECLoadingDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ALambdaS183S0400000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS183S0400000_42 aLambdaS183S0400000_42, Object obj, Object obj2) throws JSONException {
        boolean z;
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str != null && str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((Dialog) aLambdaS183S0400000_42.l1).dismiss();
            ((C0OWQ) aLambdaS183S0400000_42.l2).show((Context) aLambdaS183S0400000_42.l0, str);
            Long l = (Long) aLambdaS183S0400000_42.l3;
            if (l != null && l.longValue() > 0) {
                Long l2 = (Long) aLambdaS183S0400000_42.l3;
                l.longValue();
                C15Z7.LIZLLL(ProcessDomain.LIVE, "打开闪购列表", SystemClock.elapsedRealtime() - l2.longValue(), null, 48);
            }
        } else {
            ((Dialog) aLambdaS183S0400000_42.l1).dismiss();
            Long l3 = (Long) aLambdaS183S0400000_42.l3;
            if (l3 != null && l3.longValue() > 0) {
                l3.longValue();
                C15Z7.LIZIZ(ProcessDomain.LIVE, "打开闪购列表", str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS183S0400000_42 aLambdaS183S0400000_42, Object obj, Object obj2) throws JSONException {
        boolean z;
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str != null && str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((Dialog) aLambdaS183S0400000_42.l1).dismiss();
            ((C0OWQ) aLambdaS183S0400000_42.l2).show((Context) aLambdaS183S0400000_42.l0, str);
            Long l = (Long) aLambdaS183S0400000_42.l3;
            if (l != null && l.longValue() > 0) {
                Long l2 = (Long) aLambdaS183S0400000_42.l3;
                l.longValue();
                C15Z7.LIZLLL(ProcessDomain.LIVE, "打开闪购列表", SystemClock.elapsedRealtime() - l2.longValue(), null, 48);
            }
        } else {
            ((Dialog) aLambdaS183S0400000_42.l1).dismiss();
            Long l3 = (Long) aLambdaS183S0400000_42.l3;
            if (l3 != null && l3.longValue() > 0) {
                l3.longValue();
                C15Z7.LIZIZ(ProcessDomain.LIVE, "打开闪购列表", str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS183S0400000_42 aLambdaS183S0400000_42, Object obj, Object obj2) {
        String productName;
        ECLoadingDialog eCLoadingDialog;
        List imagePaths = (List) obj;
        List videoPaths = (List) obj2;
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        if (!CommentPublishHelper.LIZJ && ((List) aLambdaS183S0400000_42.l2).size() == imagePaths.size() && ((List) aLambdaS183S0400000_42.l3).size() == videoPaths.size()) {
            CommentPublishHelper.LIZ.getClass();
            ECLoadingDialog eCLoadingDialog2 = CommentPublishHelper.LIZIZ;
            if (eCLoadingDialog2 != null && eCLoadingDialog2.isShowing() && (eCLoadingDialog = CommentPublishHelper.LIZIZ) != null) {
                eCLoadingDialog.dismiss();
            }
            ECOrderShowOffService eCOrderShowOffService = ECOrderShowOffService.INSTANCE;
            Context context = (Context) aLambdaS183S0400000_42.l1;
            Bundle bundle = new Bundle();
            CommentNodeVO commentNodeVO = (CommentNodeVO) aLambdaS183S0400000_42.l0;
            Context context2 = (Context) aLambdaS183S0400000_42.l1;
            bundle.putStringArray("image_paths", (String[]) imagePaths.toArray(new String[0]));
            bundle.putStringArray("video_paths", (String[]) videoPaths.toArray(new String[0]));
            bundle.putLong("rank_good", commentNodeVO.getRank());
            bundle.putLong("comment_id", commentNodeVO.getId());
            bundle.putString("comment_content", CommentPublishHelper.LJFF(context2, commentNodeVO));
            bundle.putString("anchor_content_v2", CommentPublishHelper.LIZLLL(commentNodeVO));
            ShowOrderInfo showOrderInfo = commentNodeVO.getShowOrderInfo();
            if (showOrderInfo == null || (productName = showOrderInfo.getProductName()) == null) {
                productName = "";
            }
            bundle.putString("product_name", productName);
            bundle.putString("anchor_icon", "https://p3-ecom-commentpic.byteimg.com/tos-cn-i-fceoirpogb/showorders.png~tplv-fceoirpogb-image.image");
            bundle.putString("shaidan_source_page", "comment_list_shaidan_guide_edit");
            bundle.putString("shoot_way", "comment_list_shaidan_guide_edit");
            bundle.putString("activity_extra_json", CommentPublishHelper.LIZJ(commentNodeVO));
            eCOrderShowOffService.startComposerEditorV2(context, bundle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS183S0400000_42 aLambdaS183S0400000_42, Object obj, Object obj2) {
        String str;
        ECLoadingDialog eCLoadingDialog;
        String productName;
        List imagePaths = (List) obj;
        List videoPaths = (List) obj2;
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        if (!CommentPublishHelper.LIZJ && ((List) aLambdaS183S0400000_42.l2).size() == imagePaths.size() && ((List) aLambdaS183S0400000_42.l3).size() == videoPaths.size()) {
            String str2 = "";
            if (videoPaths.isEmpty()) {
                str = "";
            } else {
                str = (String) videoPaths.get(0);
            }
            Bundle bundle = new Bundle();
            CommentNodeVO commentNodeVO = (CommentNodeVO) aLambdaS183S0400000_42.l0;
            Context context = (Context) aLambdaS183S0400000_42.l1;
            bundle.putString("anchor_id", String.valueOf(commentNodeVO.getId()));
            CommentPublishHelper.LIZ.getClass();
            bundle.putString(MiPushMessage.KEY_CONTENT, CommentPublishHelper.LJFF(context, commentNodeVO));
            bundle.putString("anchor_content_v2", CommentPublishHelper.LIZLLL(commentNodeVO));
            bundle.putStringArray("image_paths", (String[]) imagePaths.toArray(new String[0]));
            bundle.putString("video_path", str);
            ShowOrderInfo showOrderInfo = commentNodeVO.getShowOrderInfo();
            if (showOrderInfo != null && (productName = showOrderInfo.getProductName()) != null) {
                str2 = productName;
            }
            bundle.putString("product_title", str2);
            bundle.putString("product_id", String.valueOf(commentNodeVO.getProductId()));
            bundle.putString("anchor_icon", "https://p3-ecom-commentpic.byteimg.com/tos-cn-i-fceoirpogb/showorders.png~tplv-fceoirpogb-image.image");
            bundle.putLong("rank_good", commentNodeVO.getRank());
            bundle.putString("shaidan_source_page", "comment_list_shaidan_guide_edit");
            bundle.putString("shoot_way", "comment_list_shaidan_guide_edit");
            bundle.putString("activity_extra_json", CommentPublishHelper.LIZJ(commentNodeVO));
            ECLoadingDialog eCLoadingDialog2 = CommentPublishHelper.LIZIZ;
            if (eCLoadingDialog2 != null && eCLoadingDialog2.isShowing() && (eCLoadingDialog = CommentPublishHelper.LIZIZ) != null) {
                eCLoadingDialog.dismiss();
            }
            ECOrderShowOffService.INSTANCE.startComposerEditor((Context) aLambdaS183S0400000_42.l1, bundle, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS183S0400000_42 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            X.15m7 r9 = (X.C20660015m7) r9
            if (r0 == 0) goto L8f
            r1 = 1
            if (r9 == 0) goto L82
            X.15mH r0 = r9.LIZ()
            if (r0 == 0) goto L60
            X.15mD r0 = r0.LJII()
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.LJIIIZ()
            if (r0 == 0) goto L60
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 != r1) goto L60
            X.15mH r0 = r9.LIZ()
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.LJIIJJI()
            if (r0 == 0) goto L60
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 != r1) goto L60
            X.0Vun r6 = new X.0Vun
            java.lang.Object r5 = r7.l1
            android.content.Context r5 = (android.content.Context) r5
            X.15mH r0 = r9.LIZ()
            X.15mD r0 = r0.LJII()
            java.lang.String r4 = r0.LJIIIZ()
            java.lang.Object r3 = r7.l3
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            kotlin.jvm.internal.ALambdaS618S0200000_42 r2 = new kotlin.jvm.internal.ALambdaS618S0200000_42
            java.lang.Object r1 = r7.l0
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r0 = 7
            r2.<init>(r1, r9, r0)
            r6.<init>(r5, r4, r3, r2)
            r6.getQrView()
        L5d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L60:
            if (r9 == 0) goto L82
            X.15mH r0 = r9.LIZ()
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.LJIIJJI()
            if (r0 == 0) goto L82
            if (r9 == 0) goto L82
            X.15mH r0 = r9.LIZ()
            if (r0 == 0) goto L82
            X.15mD r0 = r0.LJII()
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.LJIIIZ()
            if (r0 != 0) goto L8f
        L82:
            java.lang.Object r3 = r7.l2
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r2 = "server_error"
            java.lang.String r1 = "error reason: 200,empty response,screen shot empty_response} "
            java.lang.String r0 = "empty_response"
            X.C20658715lu.LJ(r0, r3, r2, r0, r1)
        L8f:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "before_share_fail"
            X.C20658715lu.LJFF(r1, r0, r0)
            java.lang.Object r3 = r7.l0
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            if (r3 == 0) goto L5d
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.String r1 = ""
            java.lang.Object r0 = r7.l2
            android.os.Bundle r0 = (android.os.Bundle) r0
            r3.invoke(r2, r1, r0)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS183S0400000_42.invoke$4(kotlin.jvm.internal.ALambdaS183S0400000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS183S0400000_42(Context context, Context context2, Bitmap bitmap, Bundle bundle, Function3<? super Boolean, ? super String, ? super Bundle, Unit> function3) {
        super(2);
        this.$t = function3;
        this.l1 = context;
        this.l3 = context2;
        this.l2 = bitmap;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S0400000_42(Dialog dialog, C0OWQ c0owq, Context context, Long l, int i) {
        super(2);
        this.$t = i;
        this.l1 = dialog;
        this.l2 = c0owq;
        this.l0 = context;
        this.l3 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS183S0400000_42(List list, List<String> list2, List<String> list3, Context context, CommentNodeVO commentNodeVO) {
        super(2);
        this.$t = commentNodeVO;
        this.l2 = list;
        this.l3 = list2;
        this.l1 = list3;
        this.l0 = context;
    }
}
