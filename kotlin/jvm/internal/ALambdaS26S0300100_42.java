package kotlin.jvm.internal;

import X.C20696915s4;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS26S0300100_42 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0300100_42 aLambdaS26S0300100_42, Object obj) {
        String strLIZ;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ScreenshotAction screenshotAction = (ScreenshotAction) aLambdaS26S0300100_42.l2;
            if (!screenshotAction.LJ) {
                screenshotAction.LIZ.LIZJ.LJIJ(((ScreenshotAction) aLambdaS26S0300100_42.l2).LIZ.LIZ, screenshotAction.LIZIZ.getValue());
                final ScreenshotAction screenshotAction2 = (ScreenshotAction) aLambdaS26S0300100_42.l2;
                final PopupToast popupToast = (PopupToast) aLambdaS26S0300100_42.l1;
                final Activity activity = (Activity) aLambdaS26S0300100_42.l0;
                final long j = aLambdaS26S0300100_42.j3;
                screenshotAction2.getClass();
                ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
                TokenCert cert = C20696915s4.LIZ(null);
                Function2<Boolean, String, Unit> function2 = new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction$saveBitmap$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                        String str2;
                        String strLIZ2;
                        boolean zBooleanValue = bool.booleanValue();
                        String url = str;
                        Intrinsics.checkNotNullParameter(url, "url");
                        if (zBooleanValue) {
                            ScreenshotAction screenshotAction3 = screenshotAction2;
                            screenshotAction3.LIZ.LIZJ.LJIIZILJ(screenshotAction2.LIZ.LIZ, screenshotAction3.LIZIZ.getValue());
                            popupToast.hidePopupToast();
                            ShareQrCodeUtils shareQrCodeUtils2 = ShareQrCodeUtils.LIZ;
                            TokenCert tokenCertLIZ = C20696915s4.LIZ(null);
                            shareQrCodeUtils2.getClass();
                            ShareQrCodeUtils.LIZLLL(url, tokenCertLIZ);
                            if (!screenshotAction2.LIZLLL.isInstalled(activity)) {
                                Toast toast = DuxToast.lastShownToast.get();
                                if (toast != null) {
                                    toast.cancel();
                                }
                                DuxToast.showToast(activity, ShareManager.inst().getShareItem(screenshotAction2.LIZLLL.key()).LIZ(activity), (Drawable) null);
                            } else {
                                ScreenshotAction screenshotAction4 = screenshotAction2;
                                long j2 = j;
                                screenshotAction4.getClass();
                                ScreenshotAction.LIZIZ(0, j2);
                                ScreenshotAction screenshotAction5 = screenshotAction2;
                                SharePackage sharePackage = screenshotAction5.LIZ.LIZ;
                                String strKey = screenshotAction5.LIZLLL.key();
                                HashMap map = new HashMap();
                                Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
                                Aweme aweme = ((AwemeSharePackage) sharePackage).a;
                                if (aweme == null) {
                                    str2 = "0";
                                } else if (aweme.getAwemeType() == 68) {
                                    str2 = "37";
                                } else {
                                    str2 = ProfileManager.VERSION;
                                }
                                map.put("share_channel", strKey);
                                map.put("enter_from", sharePackage.getExtras().getString("enter_from", ""));
                                map.put("schema_type", str2);
                                map.put("token_form", "screen_shot");
                                map.put("object_id", sharePackage.getIdentifier());
                                map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
                                JSONObject jSONObject = new JSONObject();
                                for (Map.Entry entry : map.entrySet()) {
                                    jSONObject.put((String) entry.getKey(), entry.getValue());
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_success", jSONObject, "com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction", "com.ss.android.ugc.aweme.share.sreenshot.ScreenshotAction", "shareSuccess", "(Ljava/util/Map;)V", "0");
                                screenshotAction2.LIZJ.invoke(0);
                                if (screenshotAction2.LIZ.LIZ.getExtras().getBoolean("screenshot_share_outside")) {
                                    String strKey2 = screenshotAction2.LIZLLL.key();
                                    new WechatChannel();
                                    if (!Intrinsics.areEqual(strKey2, "weixin") && !Intrinsics.areEqual(strKey2, new WechatMomentChannel().key())) {
                                        if (!Intrinsics.areEqual(strKey2, new QQChannel().key()) && !Intrinsics.areEqual(strKey2, new QzoneChannel().key())) {
                                            ScreenshotAction screenshotAction6 = screenshotAction2;
                                            strLIZ2 = screenshotAction6.LIZ(screenshotAction6.LIZLLL);
                                        } else {
                                            strLIZ2 = "QQ";
                                        }
                                    } else {
                                        strLIZ2 = "微信";
                                    }
                                } else {
                                    ScreenshotAction screenshotAction7 = screenshotAction2;
                                    strLIZ2 = screenshotAction7.LIZ(screenshotAction7.LIZLLL);
                                }
                                Activity activity2 = activity;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("图片已保存，正在跳转至");
                                sb.append(strLIZ2);
                                sb.append((char) 8230);
                                DuxToast.showToast(activity2, StringBuilderCache.release(sb), (Drawable) null);
                                final ScreenshotAction screenshotAction8 = screenshotAction2;
                                final Activity activity3 = activity;
                                ThreadUtils.LIZJ(2000L, new Runnable() { // from class: X.15lR
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(screenshotAction8.LIZLLL.key()), activity3);
                                    }
                                });
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                shareQrCodeUtils.getClass();
                Intrinsics.checkNotNullParameter(cert, "cert");
                if (!UGFileUtilsKt.checkPermission() || (strLIZ = ShareQrCodeUtils.LIZ(ShareQrCodeUtils.LJI(bitmap, String.valueOf(System.currentTimeMillis()), Bitmap.CompressFormat.JPEG, cert), cert)) == null) {
                    function2.invoke(Boolean.FALSE, "");
                } else {
                    function2.invoke(Boolean.TRUE, strLIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[PHI: r3 r6
      0x005b: PHI (r3v6 X.15Wa) = (r3v1 X.15Wa), (r3v7 X.15Wa) binds: [B:22:0x0059, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x005b: PHI (r6v6 java.lang.String) = (r6v2 java.lang.String), (r6v7 java.lang.String) binds: [B:22:0x0059, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[PHI: r6
      0x0061: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v6 java.lang.String) binds: [B:22:0x0059, B:24:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS26S0300100_42 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS26S0300100_42.invoke$0(kotlin.jvm.internal.ALambdaS26S0300100_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0300100_42(ScreenshotAction screenshotAction, PopupToast popupToast, Activity activity, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = screenshotAction;
        this.l1 = popupToast;
        this.l0 = activity;
        this.j3 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS26S0300100_42) (LINE:84082691) kotlin.jvm.internal.ALambdaS26S0300100_42.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS26S0300100_42) (LINE:84082693) kotlin.jvm.internal.ALambdaS26S0300100_42.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS26S0300100_42, kotlin.jvm.internal.Lambda] */
    public ALambdaS26S0300100_42(long j, long j2, Context context, CompositeDisposable compositeDisposable, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        long j3;
        Object obj;
        lambda.$t = function2;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = context;
        lambda.l0 = compositeDisposable;
        ?? lambda = new Lambda(1);
    }
}
