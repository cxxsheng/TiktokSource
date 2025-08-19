package com.ss.android.ugc.aweme.im.share.group;

import X.C0FQE;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C1836410xmO;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C20650815kd;
import X.C20652715kw;
import X.C2233401CMt;
import X.C568800MCl;
import Y.ACListenerS21S0200000_8;
import Y.ACListenerS45S0100000_8;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.SocialGroupQrCodeCacheTimeoutMinuteSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.IMSkeletonView;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.exview.ImImageView;
import java.text.Format;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GroupShareQrCodeParamsNew extends ShareQrCodeParams {
    public static final GroupShareQrCodeParamsNew INSTANCE = new GroupShareQrCodeParamsNew();
    public static final String TAG = "GroupQrCodeParamsWithExpireTime";
    public static final String KEY_IS_REGENERATING = "is_regenerating";
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(188));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(189));
    public static final Map<String, Set<Integer>> LIZJ = new LinkedHashMap();
    public static final Map<String, String> LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "group_invite_panel"));

    public static Conversation LJJIFFI(ShareQrcodeConfig shareQrcodeConfig) {
        Intrinsics.checkNotNullParameter(shareQrcodeConfig, "<this>");
        return C1723450uqC.LIZ().LJII(shareQrcodeConfig.LJIILJJIL);
    }

    public static boolean LJJIIJZLJL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        return ConversationExtKt.LLJJ(C1723450uqC.LIZ().LJII(sharePackage.getIdentifier()));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.nel)));
    }

    public static String LJJIIJ(ShareQrcodeConfig shareQrcodeConfig) {
        String strLJJJJLL;
        if (!C1838840xqJ.LIZIZ.LJI().LIZLLL(shareQrcodeConfig.LJIILJJIL) || (strLJJJJLL = ConversationExtKt.LJJJJLL(LJJIFFI(shareQrcodeConfig))) == null) {
            return null;
        }
        return shareQrcodeConfig.getContext().getString(R.string.__res_0x7f1141b1, strLJJJJLL);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("group_share_scene");
        String str = "";
        if (string == null) {
            string = "";
        }
        QrCodeMessageV2 qrCodeMessageV2 = new QrCodeMessageV2(42, sharePackage.getIdentifier(), 0, new HashMap(), new HashMap(), null);
        qrCodeMessageV2.getMetaParams().put("group_share_scene", string);
        qrCodeMessageV2.getMetaParams().put("uid", String.valueOf(C568800MCl.LIZLLL()));
        HashMap<String, String> metaParams = qrCodeMessageV2.getMetaParams();
        String string2 = sharePackage.getExtras().getString("enter_from");
        if (string2 != null) {
            str = string2;
        }
        metaParams.put("enter_from", str);
        Map<String, Set<Integer>> map = LIZJ;
        Set<Integer> linkedHashSet = (Set) ((LinkedHashMap) map).get(sharePackage.getIdentifier());
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            map.put(sharePackage.getIdentifier(), linkedHashSet);
        }
        linkedHashSet.add(Integer.valueOf(qrCodeMessageV2.hashCode()));
        return qrCodeMessageV2;
    }

    public static String LJJIII(Context context, SharePackage sharePackage) {
        String title = sharePackage.getTitle();
        if (title.length() == 0) {
            String string = context.getString(R.string.__res_0x7f1140cf);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.__res_0x7f114244, title);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static String LJJII(ShareQrcodeConfig shareQrcodeConfig, SharePackage sharePackage) {
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(shareQrcodeConfig.LIZJ);
        if (qRCodeInfoLIZLLL == null) {
            return null;
        }
        long jLJJLIIIJLLLLLLLZ = qRCodeInfoLIZLLL.LJJLIIIJLLLLLLLZ() * 1000;
        if (jLJJLIIIJLLLLLLLZ < 0) {
            return null;
        }
        if (LJJIIJZLJL(sharePackage)) {
            return ((Format) LIZIZ.getValue()).format(Long.valueOf(jLJJLIIIJLLLLLLLZ));
        }
        return ((Format) LIZ.getValue()).format(Long.valueOf(jLJJLIIIJLLLLLLLZ));
    }

    public static void LJJIIZ(ShareQrcodeConfig shareQrcodeConfig, TextView textView) {
        String strRelease;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        int iLJJJLIIL = ConversationExtKt.LJJJLIIL(LJJIFFI(shareQrcodeConfig));
        int i = iLJJJLIIL / 24;
        int i2 = iLJJJLIIL % 24;
        if (iLJJJLIIL < 0) {
            strRelease = context.getString(R.string.__res_0x7f114005);
        } else if (i2 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(i);
            sb.append(" 天");
            strRelease = StringBuilderCache.release(sb);
        } else if (i == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(i2);
            sb2.append(" 小时");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            sb3.append(i);
            sb3.append(" 天 ");
            sb3.append(i2);
            sb3.append(" 小时");
            strRelease = StringBuilderCache.release(sb3);
        }
        Intrinsics.checkNotNull(strRelease);
        textView.setText(context.getString(R.string.__res_0x7f1141cd, strRelease));
        LIZLLL.put("validation_period", String.valueOf(iLJJJLIIL));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d18b3, (ViewGroup) null);
        ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nj0)).setImageDrawable(ContextCompat.getDrawable(context, DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes()));
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nel)).setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.nel)));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2dm_res_0x7f0ab89b)).setText(LJJIII(context, sharePackage));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x69);
        INSTANCE.getClass();
        if (LJJIIJZLJL(sharePackage)) {
            String str = String.format("来自%s的分享", Arrays.copyOf(new Object[]{C0FQE.LIZIZ().getNickname()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        } else {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.makeGone(textView);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2dp_res_0x7f0ab89e);
        String strLJJIIJ = LJJIIJ(config);
        if (strLJJIIJ != null) {
            textView2.setText(strLJJIIJ);
        } else {
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.makeGone(textView2);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_m_res_0x7f0ab781);
        String strLJJII = LJJII(config, sharePackage);
        if (strLJJII != null) {
            textView3.setText(strLJJII);
        } else {
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.makeGone(textView3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kfh).setBackground(null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    public static void LJJI(ShareQrcodeConfig config, SharePackage sharePackage) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = config.LJIILJJIL;
        if (str == null) {
            return;
        }
        IMKevaConfig.Companion.getClass();
        String lastGroupCategoryWhenGenerateQrCode = C1750190vXK.LIZ().getLastGroupCategoryWhenGenerateQrCode(str);
        String strLJJJI = ConversationExtKt.LJJJI(LJJIFFI(config));
        if (strLJJJI == null) {
            strLJJJI = "";
        }
        if (Intrinsics.areEqual(lastGroupCategoryWhenGenerateQrCode, ProfileManager.VERSION) && Intrinsics.areEqual(strLJJJI, "2")) {
            IMLog2.LJIIJ(IMModuleTag.QRCODE, "social group to public group, clear cachedQrInfo", null);
            ShareQrCodeManager.LIZJ.remove(Integer.valueOf(config.LIZJ.hashCode()));
            return;
        }
        if (!LJJIIJZLJL(sharePackage)) {
            IMLog2.LJIIJ(IMModuleTag.QRCODE, "not a social group", null);
            return;
        }
        C1750190vXK.LIZ().storeLastGroupCategoryWhenGenerateQrCode(str, ProfileManager.VERSION);
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(config.LIZJ);
        if (qRCodeInfoLIZLLL == null) {
            IMLog2.LJIIJ(IMModuleTag.QRCODE, "cachedQrInfo is null", null);
            return;
        }
        long j = qRCodeInfoLIZLLL.e;
        long serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime() * 1000;
        if (j > 0 && serverTime >= j) {
            Lazy lazy = SocialGroupQrCodeCacheTimeoutMinuteSetting.LIZ;
            if (((Number) lazy.getValue()).intValue() > 0) {
                iIntValue = ((Number) lazy.getValue()).intValue();
            } else {
                iIntValue = 3;
            }
            long j2 = iIntValue * 60000;
            IMModuleTag iMModuleTag = IMModuleTag.QRCODE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentTime=");
            sb.append(serverTime);
            sb.append(", createTime=");
            sb.append(j);
            sb.append(", cacheTimeout=");
            sb.append(j2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (serverTime - j > j2) {
                ShareQrCodeManager.LIZJ.remove(Integer.valueOf(config.LIZJ.hashCode()));
                IMLog2.LJIIJ(iMModuleTag, "cachedQrInfo is cleared", null);
                return;
            } else {
                IMLog2.LJIIJ(iMModuleTag, "cachedQrInfo is valid", null);
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.QRCODE, "createTime is invalid, clear cachedQrInfo", null);
        ShareQrCodeManager.LIZJ.remove(Integer.valueOf(config.LIZJ.hashCode()));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        int value;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d18b4, new FrameLayout(context));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2dm_res_0x7f0ab89b)).setText(LJJIII(context, sharePackage));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x69);
        INSTANCE.getClass();
        if (LJJIIJZLJL(sharePackage)) {
            String str = String.format("来自%s的分享", Arrays.copyOf(new Object[]{C0FQE.LIZIZ().getNickname()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        } else {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.makeGone(textView);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2dp_res_0x7f0ab89e);
        String strLJJIIJ = LJJIIJ(config);
        if (strLJJIIJ != null) {
            textView2.setText(strLJJIIJ);
        } else {
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.makeGone(textView2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ms7);
        if (!LJJIIJZLJL(sharePackage) && C1838840xqJ.LIZIZ.LJI().LIZLLL(config.LJIILJJIL)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS45S0100000_8(config, 71));
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kfh).setBackground(null);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_p_res_0x7f0ab784);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3_v_res_0x7f0ac42a);
        if (ConversationExtKt.LLILL(LJJIFFI(config)) && !ConversationExtKt.LLJJ(LJJIFFI(config))) {
            LJJIIZ(config, textView3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS21S0200000_8(config, sharePackage, 34));
        } else {
            Intrinsics.checkNotNull(textView3);
            ViewExtensionsKt.makeGone(textView3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j4j);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id._3_w_res_0x7f0ac42b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            LIZLLL.put("validation_period", String.valueOf(ConversationExtKt.LJJJLIIL(LJJIFFI(config))));
        }
        Conversation conversationLJJIFFI = LJJIFFI(config);
        if (conversationLJJIFFI != null) {
            Map<String, String> map = LIZLLL;
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJJIFFI);
            String str2 = "";
            if (strLJJJI == null) {
                strLJJJI = "";
            }
            map.put("group_category", strLJJJI);
            map.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJJIFFI));
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJJIFFI);
            if (strLJJLIIIJLLLLLLLZ != null) {
                str2 = strLJJLIIIJLLLLLLLZ;
            }
            map.put("group_create_type_new", str2);
            Member member = conversationLJJIFFI.getMember();
            if (member != null) {
                value = member.getRole();
            } else {
                value = GroupRole.ORDINARY.getValue();
            }
            map.put("user_role", C1854550yFe.LJJIJIIJIL(value));
        }
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016e  */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.fragment.app.DialogFragment] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig r22, final X.C1090390eN8 r23, com.ss.android.ugc.aweme.sharer.ui.SharePackage r24) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsNew.LJJ(com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig, X.0eN8, com.ss.android.ugc.aweme.sharer.ui.SharePackage):void");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        String name;
        int i2;
        ConversationCoreInfo coreInfo;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
        String str = config.LJIILJJIL;
        String strLJJJJ = ConversationExtKt.LJJJJ(LJJIFFI(config));
        String string = sharePackage.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        c1836410xmO.getClass();
        C1836410xmO.LIZIZ(null, str, null, strLJJJJ, string, "group_qrcode", "qrcode_get_fail");
        if (!z) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.QRCODE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TAG);
        sb.append(" onLoadFail[group=");
        sb.append(sharePackage.getIdentifier());
        sb.append('-');
        Conversation conversationLJJIFFI = LJJIFFI(config);
        if (conversationLJJIFFI != null && (coreInfo = conversationLJJIFFI.getCoreInfo()) != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", isRegenerating=");
        sb.append(config.getDymModel().LJ.getBoolean(KEY_IS_REGENERATING));
        sb.append(", expireTime=");
        sb.append(ConversationExtKt.LJJJLIIL(LJJIFFI(config)));
        sb.append(", qrCodeInfo=");
        sb.append(ShareQrCodeManager.LIZLLL(config.LIZJ));
        sb.append(']');
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        config.getQrShowInfo().setQrDataLoadFinish(false);
        Activity context = config.getContext();
        if (NetworkUtils.isNetworkAvailable(config.getContext())) {
            i2 = R.string.__res_0x7f1149df;
        } else {
            i2 = R.string.__res_0x7f11452b;
        }
        C1745020vOz.LJII(context, i2, 0, 12);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        IMSkeletonView iMSkeletonView;
        TextView textView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._1_m_res_0x7f0ab781)) != null) {
            textView.setText(LJJII(config, sharePackage));
        }
        ViewGroup viewGroupLIZ2 = config.getDymModel().LIZ();
        if (viewGroupLIZ2 != null && (iMSkeletonView = (IMSkeletonView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ2, R.id._3_v_res_0x7f0ac42a)) != null) {
            C2233401CMt c2233401CMt = iMSkeletonView.c;
            c2233401CMt.LIZIZ = false;
            c2233401CMt.LIZLLL.pause();
            ViewExtensionsKt.makeGone(iMSkeletonView);
        }
        ShareQrCodeManager.LJFF(new ALambdaS908S0100000_24(config, 531), config);
        IMModuleTag iMModuleTag = IMModuleTag.QRCODE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TAG);
        sb.append(" onLoadSuccess[isRegenerating=");
        sb.append(config.getDymModel().LJ.getBoolean(KEY_IS_REGENERATING));
        sb.append(']');
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
