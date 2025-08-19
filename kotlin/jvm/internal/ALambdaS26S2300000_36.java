package kotlin.jvm.internal;

import X.C1620740sAX;
import X.C1818070xIo;
import X.C1824490xTA;
import X.C440190H7u;
import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1;
import com.bytedance.android.xr.utils.ICallerBusyChecker;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS26S2300000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S2300000_36 aLambdaS26S2300000_36) {
        if (((XrCallingCoreImpl) aLambdaS26S2300000_36.l4).f7374m != null) {
            ((Function1) aLambdaS26S2300000_36.l2).invoke((XrCallingCoreImpl) aLambdaS26S2300000_36.l4);
        } else {
            Integer numLJIJJ = ((XrCallingCoreImpl) aLambdaS26S2300000_36.l4).LJIJJ(aLambdaS26S2300000_36.s1, (C1818070xIo) aLambdaS26S2300000_36.l3, aLambdaS26S2300000_36.s0);
            if (numLJIJJ != null) {
                Function1 function1 = (Function1) aLambdaS26S2300000_36.l2;
                XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS26S2300000_36.l4;
                if (numLJIJJ.intValue() >= 0) {
                    function1.invoke(xrCallingCoreImpl);
                } else {
                    function1.invoke(null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S2300000_36 aLambdaS26S2300000_36) {
        ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom = (ICallerBusyChecker.InFormatLiveRoom) aLambdaS26S2300000_36.l4;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS26S2300000_36.l2;
        String str = aLambdaS26S2300000_36.s0;
        String str2 = aLambdaS26S2300000_36.s1;
        List list = (List) aLambdaS26S2300000_36.l3;
        inFormatLiveRoom.getClass();
        inFormatLiveRoom.LIZIZ("busy_call_double_confirm_popup_show", xrMediaType, str, C1824490xTA.LIZ(str2, list), null, new Pair[]{TuplesKt.to("before_media_type", "format_live")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S2300000_36 aLambdaS26S2300000_36) {
        ICallerBusyChecker.InLivingRoom inLivingRoom = (ICallerBusyChecker.InLivingRoom) aLambdaS26S2300000_36.l4;
        XrMediaType xrMediaType = (XrMediaType) aLambdaS26S2300000_36.l2;
        String str = aLambdaS26S2300000_36.s0;
        String str2 = aLambdaS26S2300000_36.s1;
        List list = (List) aLambdaS26S2300000_36.l3;
        inLivingRoom.getClass();
        inLivingRoom.LIZIZ("busy_call_double_confirm_popup_show", xrMediaType, str, C1824490xTA.LIZ(str2, list), null, new Pair[]{TuplesKt.to("before_media_type", "living")});
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS26S2300000_36 r6) {
        /*
            java.lang.Object r5 = r6.l3
            com.bytedance.android.xr.fusion.AvCallViewDelegate r5 = (com.bytedance.android.xr.fusion.AvCallViewDelegate) r5
            java.lang.String r3 = r6.s1
            kotlin.jvm.internal.ALambdaS163S1200000_36 r4 = new kotlin.jvm.internal.ALambdaS163S1200000_36
            java.lang.String r2 = r6.s0
            java.lang.Object r1 = r6.l2
            com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent$XrTogetherFeedActivityCallback r1 = (com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback) r1
            r0 = 0
            r4.<init>(r5, r2, r1, r0)
            r5.getClass()
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showBackLiveBanner, avatarUrl = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 0
            r2.LJI(r0, r3)
            com.bytedance.android.xr.widget.FeedShareLiveFloatWidget r2 = r5.x1
            java.lang.String r1 = "backToLiveFloatWidget"
            if (r2 != 0) goto L35
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r2 = r3
        L35:
            com.bytedance.android.xr.fusion.AvCallViewDelegate$initBackLiveBanner$1 r0 = new com.bytedance.android.xr.fusion.AvCallViewDelegate$initBackLiveBanner$1
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r0)
            java.lang.Object r0 = r6.l3
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = (com.bytedance.android.xr.fusion.AvCallViewDelegate) r0
            com.bytedance.android.xr.widget.FeedShareLiveFloatWidget r2 = r0.x1
            if (r2 != 0) goto L49
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r2 = r3
        L49:
            java.lang.Object r0 = r6.l4
            com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1 r0 = (com.bytedance.android.xr.fusion.AvCallViewDelegate$xrFeedShareEventCallback$1) r0
            java.lang.String r1 = r0.c
            if (r1 == 0) goto L75
            java.lang.Object r0 = r6.l3
            com.bytedance.android.xr.fusion.AvCallViewDelegate r0 = (com.bytedance.android.xr.fusion.AvCallViewDelegate) r0
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.e
            if (r0 == 0) goto L67
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r0.LJI
            if (r0 == 0) goto L67
            com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam$XrFeedShareLiveParams r0 = r0.getLiveParam()
            if (r0 == 0) goto L67
            java.lang.String r3 = r0.getRoomId()
        L67:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 != 0) goto L75
            r0 = 8
        L6f:
            r2.setVisibility(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L75:
            r0 = 0
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS26S2300000_36.invoke$1(kotlin.jvm.internal.ALambdaS26S2300000_36):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S2300000_36 aLambdaS26S2300000_36) {
        Resources resources = null;
        if (((Bitmap) aLambdaS26S2300000_36.l4).isRecycled()) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bitmap is recycled level=");
            sb.append(aLambdaS26S2300000_36.s0);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Function1 function1 = (Function1) aLambdaS26S2300000_36.l2;
            if (function1 != null) {
                Map<String, String> map = ChatMilestoneUIManager.LIZ;
                function1.invoke(ChatMilestoneUIManager.LIZJ(aLambdaS26S2300000_36.s0));
            }
        } else {
            IMModuleTag iMModuleTag2 = IMModuleTag.STREAK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" download level from fresco level=");
            sb2.append(aLambdaS26S2300000_36.s0);
            sb2.append(", url is ");
            sb2.append(aLambdaS26S2300000_36.s1);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            Function1 function12 = (Function1) aLambdaS26S2300000_36.l2;
            if (function12 != null) {
                Bitmap bitmap = (Bitmap) aLambdaS26S2300000_36.l4;
                CloseableReference closeableReferenceLJIIIIZZ = (CloseableReference) aLambdaS26S2300000_36.l3;
                String str = aLambdaS26S2300000_36.s1;
                Application application = C440190H7u.LIZ;
                if (application != null) {
                    resources = application.getResources();
                }
                if (closeableReferenceLJIIIIZZ == null) {
                    closeableReferenceLJIIIIZZ = ChatMilestoneUIManager.LJIIIIZZ(bitmap, str);
                }
                function12.invoke(new C1620740sAX(resources, bitmap, closeableReferenceLJIIIIZZ));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS26S2300000_36 aLambdaS26S2300000_36) {
        Bitmap bitmap = (Bitmap) aLambdaS26S2300000_36.l3;
        if (bitmap != null) {
            String str = aLambdaS26S2300000_36.s0;
            Resources resources = (Resources) aLambdaS26S2300000_36.l4;
            String str2 = aLambdaS26S2300000_36.s1;
            Function1 function1 = (Function1) aLambdaS26S2300000_36.l2;
            if (str != null) {
                UIManager.LIZ.getClass();
                UIManager.LJFF("download_notice_image", str, "download_success");
            }
            UIManager.LIZ.getClass();
            if (!bitmap.isRecycled()) {
                C1620740sAX c1620740sAX = new C1620740sAX(resources, bitmap);
                if (str2 != null) {
                    UIManager.LIZIZ.LIZJ(str2, c1620740sAX);
                }
                if (function1 != null) {
                    function1.invoke(c1620740sAX);
                }
            }
        } else {
            UIManager uIManager = UIManager.LIZ;
            String str3 = aLambdaS26S2300000_36.s0;
            if (str3 != null) {
                uIManager.getClass();
                UIManager.LJFF("download_notice_image", str3, "download_fail");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S2300000_36(Bitmap bitmap, Bitmap bitmap2, String str, Function1<? super Drawable, Unit> function1, String str2, CloseableReference<CloseableImage> closeableReference) {
        super(0);
        this.$t = closeableReference;
        this.l4 = bitmap;
        this.s0 = bitmap2;
        this.l2 = str;
        this.s1 = function1;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S2300000_36(Bitmap bitmap, Bitmap bitmap2, String str, Resources resources, String str2, Function1<? super Drawable, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = bitmap;
        this.s0 = bitmap2;
        this.l4 = str;
        this.s1 = resources;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S2300000_36(AvCallViewDelegate avCallViewDelegate, String str, AvCallViewDelegate$xrFeedShareEventCallback$1 avCallViewDelegate$xrFeedShareEventCallback$1, String str2, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback, int i) {
        super(0);
        this.$t = i;
        this.l3 = avCallViewDelegate;
        this.s1 = str;
        this.l4 = avCallViewDelegate$xrFeedShareEventCallback$1;
        this.s0 = str2;
        this.l2 = xrTogetherFeedActivityCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S2300000_36(ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom, ICallerBusyChecker.InFormatLiveRoom inFormatLiveRoom2, XrMediaType xrMediaType, String str, String str2, List<String> list) {
        super(0);
        this.$t = list;
        this.l4 = inFormatLiveRoom;
        this.l2 = inFormatLiveRoom2;
        this.s0 = xrMediaType;
        this.s1 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S2300000_36(ICallerBusyChecker.InLivingRoom inLivingRoom, ICallerBusyChecker.InLivingRoom inLivingRoom2, XrMediaType xrMediaType, String str, String str2, List<String> list) {
        super(0);
        this.$t = list;
        this.l4 = inLivingRoom;
        this.l2 = inLivingRoom2;
        this.s0 = xrMediaType;
        this.s1 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S2300000_36(XrCallingCoreImpl xrCallingCoreImpl, XrCallingCoreImpl xrCallingCoreImpl2, Function1<? super IXRLiveCore, Unit> function1, String str, C1818070xIo c1818070xIo, String str2) {
        super(0);
        this.$t = str2;
        this.l4 = xrCallingCoreImpl;
        this.l2 = xrCallingCoreImpl2;
        this.s1 = function1;
        this.l3 = str;
        this.s0 = c1818070xIo;
    }
}
