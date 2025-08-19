package com.ss.android.ugc.aweme.im.share.group;

import X.AbstractC20650215kX;
import X.C0FQE;
import X.C1090390eN8;
import X.C1723450uqC;
import X.C1836410xmO;
import X.C1838840xqJ;
import X.C20650815kd;
import X.C20652715kw;
import X.C568800MCl;
import X.InterfaceC1094340eTV;
import Y.ACListenerS5S1200000_8;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsNew;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsOld;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.view.CommonShareQrCodeDialog;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.exview.ImImageView;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class GroupShareQrCodeParamsOld extends ShareQrCodeParams {
    public static final GroupShareQrCodeParamsOld INSTANCE = new GroupShareQrCodeParamsOld();

    public static String LJJIFFI(SharePackage sharePackage) {
        String strLJJJJLL = ConversationExtKt.LJJJJLL(C1723450uqC.LIZ().LJII(sharePackage.getExtras().getString("conversation_id", "")));
        if (strLJJJJLL == null) {
            return "";
        }
        return strLJJJJLL;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    public static String LJJII(SharePackage sharePackage) {
        if (!C1838840xqJ.LIZIZ.LJI().LIZLLL(sharePackage.getIdentifier())) {
            return "";
        }
        String strLJJIFFI = LJJIFFI(sharePackage);
        if (TextUtils.isEmpty(strLJJIFFI)) {
            return "";
        }
        String str = String.format("群号：%s", Arrays.copyOf(new Object[]{strLJJIFFI}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("group_share_scene");
        QrCodeMessageV2 qrCodeMessageV2 = new QrCodeMessageV2(42, sharePackage.getIdentifier(), 0, new HashMap(), new HashMap(), null);
        HashMap<String, String> metaParams = qrCodeMessageV2.getMetaParams();
        Object obj = "";
        if (string == null) {
            string = "";
        }
        metaParams.put("group_share_scene", string);
        HashMap<String, String> metaParams2 = qrCodeMessageV2.getMetaParams();
        String strValueOf = String.valueOf(C568800MCl.LIZLLL());
        if (strValueOf == null) {
            strValueOf = "";
        }
        metaParams2.put("uid", strValueOf);
        HashMap<String, String> metaParams3 = qrCodeMessageV2.getMetaParams();
        Object obj2 = sharePackage.getExtras().get("enter_from");
        if ((obj2 instanceof String) && obj2 != null) {
            obj = obj2;
        }
        metaParams3.put("enter_from", obj);
        return qrCodeMessageV2;
    }

    public static String LJJI(long j, SharePackage sharePackage) {
        SimpleDateFormat simpleDateFormat;
        Date date = new Date(j * 1000);
        GroupShareQrCodeParamsNew.INSTANCE.getClass();
        if (GroupShareQrCodeParamsNew.LJJIIJZLJL(sharePackage)) {
            simpleDateFormat = new SimpleDateFormat("该抖音码将于yyyy年M月d号HH:mm到期", Locale.getDefault());
        } else {
            simpleDateFormat = new SimpleDateFormat("该抖音码将于M月d日到期", Locale.getDefault());
        }
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String title = sharePackage.getTitle();
        if (!TextUtils.isEmpty(title)) {
            str = String.format("群聊：%s", Arrays.copyOf(new Object[]{title}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "群聊";
        }
        return new QrShowInfo(0, null, false, str, null, null, null, 479);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "group_invite_panel";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.LJJII = sharePackage.getExtras().getString("enter_from", "");
        qrCodeSaveEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d18bc, new FrameLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        INSTANCE.getClass();
        String strLJJII = LJJII(sharePackage);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2dm_res_0x7f0ab89b);
        if (textView != null) {
            textView.setText(config.getQrShowInfo().f);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x69);
        if (textView2 != null) {
            GroupShareQrCodeParamsNew.INSTANCE.getClass();
            if (GroupShareQrCodeParamsNew.LJJIIJZLJL(sharePackage)) {
                String str = String.format("来自%s的分享", Arrays.copyOf(new Object[]{C0FQE.LIZIZ().getNickname()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            } else {
                ViewExtensionsKt.makeGone(textView2);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x56);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x1_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(context.getDrawable(R.drawable.im_bg_group_share_qrcode_show_view));
        }
        if (!TextUtils.isEmpty(strLJJII)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.sf8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS5S1200000_8(context, sharePackage, strLJJII, 1));
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2dp_res_0x7f0ab89e);
            if (textView3 != null) {
                textView3.setText(strLJJII);
            }
        }
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        TextView textView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d18b2, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2dm_res_0x7f0ab89b);
        if (textView2 != null) {
            textView2.setText(config.getQrShowInfo().f);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x69);
        if (textView3 != null) {
            GroupShareQrCodeParamsNew.INSTANCE.getClass();
            if (GroupShareQrCodeParamsNew.LJJIIJZLJL(sharePackage)) {
                String str = String.format("来自%s的分享", Arrays.copyOf(new Object[]{C0FQE.LIZIZ().getNickname()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
            } else {
                ViewExtensionsKt.makeGone(textView3);
            }
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1_m_res_0x7f0ab781);
        if (!TextUtils.isEmpty(config.getQrShowInfo().g)) {
            if (textView4 != null) {
                textView4.setText(config.getQrShowInfo().g);
                textView4.setVisibility(0);
            }
        } else if (textView4 != null) {
            textView4.setVisibility(8);
        }
        INSTANCE.getClass();
        String strLJJII = LJJII(sharePackage);
        if (!TextUtils.isEmpty(strLJJII) && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2dp_res_0x7f0ab89e)) != null) {
            textView.setVisibility(0);
            textView.setText(strLJJII);
        }
        ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nj0);
        if (imImageView != null) {
            imImageView.setImageDrawable(DefaultShareMultiAppResServiceImp.LIZ().getQrCodeDrawable(context));
        }
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(final ShareQrcodeConfig config, final C1090390eN8 c1090390eN8, final SharePackage sharePackage) throws JSONException {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        GroupShareQrCodeParamsNew.INSTANCE.getClass();
        GroupShareQrCodeParamsNew.LJJI(config, sharePackage);
        ShareQrCodeManager.LJIIIIZZ(config, new AbstractC20650215kX() { // from class: X.15kg
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                if (z) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, config.getContext(), config.getContext().getString(R.string.__res_0x7f114a6a), null, null, 0, false, null, false, 252, null);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_CHAT, "getSaveBitmap is null", null);
                }
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                int value;
                Member member;
                TextView textView;
                String strLJJIJ = null;
                if (i == R.id.ll8) {
                    QRCodeInfo qRCodeInfo = (QRCodeInfo) ((LinkedHashMap) ShareQrCodeManager.LIZJ).get(Integer.valueOf(GroupShareQrCodeParamsOld.INSTANCE.LJIIJ(sharePackage).hashCode()));
                    if (qRCodeInfo != null) {
                        config.LJI = qRCodeInfo;
                    }
                    ShareQrcodeConfig shareQrcodeConfig = config;
                    QRCodeInfo qRCodeInfo2 = shareQrcodeConfig.LJI;
                    if (qRCodeInfo2 != null) {
                        SharePackage sharePackage2 = sharePackage;
                        long jLJJLIIIJLLLLLLLZ = qRCodeInfo2.LJJLIIIJLLLLLLLZ();
                        ViewGroup viewGroupLIZ = shareQrcodeConfig.getDymModel().LIZ();
                        if (viewGroupLIZ != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._1_m_res_0x7f0ab781);
                        } else {
                            textView = null;
                        }
                        if (jLJJLIIIJLLLLLLLZ > 0) {
                            String strLJJI = GroupShareQrCodeParamsOld.LJJI(jLJJLIIIJLLLLLLLZ, sharePackage2);
                            if (textView != null) {
                                textView.setText(strLJJI);
                                textView.setVisibility(0);
                            }
                            shareQrcodeConfig.getQrShowInfo().g = strLJJI;
                        } else if (textView != null) {
                            textView.setVisibility(8);
                        }
                    }
                }
                if (z) {
                    Bitmap bitmapLJ = ShareQrCodeManager.LJ(config);
                    if (bitmapLJ != null) {
                        Map<Integer, TokenCert> map = C20696915s4.LIZ;
                        TokenCert tokenCertLIZ = C20696915s4.LIZ(Integer.valueOf(config.LIZIZ));
                        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                        if (iShareUtilServiceLJJJLIIL != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("group_qr_code");
                            sb.append(System.currentTimeMillis());
                            strLJJIJ = iShareUtilServiceLJJJLIIL.LJJIJ(bitmapLJ, StringBuilderCache.release(sb), tokenCertLIZ);
                        }
                        if (config.getContext() instanceof FragmentActivity) {
                            Activity context = config.getContext();
                            ShareQrcodeConfig shareQrcodeConfig2 = config;
                            C1090390eN8 c1090390eN82 = c1090390eN8;
                            SharePackage sharePackage3 = sharePackage;
                            Pair[] pairArr = new Pair[6];
                            pairArr[0] = TuplesKt.to("enter_from", "group_invite_panel");
                            GroupShareQrCodeParamsNew groupShareQrCodeParamsNew = GroupShareQrCodeParamsNew.INSTANCE;
                            ShareQrcodeConfig shareQrcodeConfig3 = config;
                            groupShareQrCodeParamsNew.getClass();
                            pairArr[1] = TuplesKt.to("validation_period", String.valueOf(ConversationExtKt.LJJJLIIL(GroupShareQrCodeParamsNew.LJJIFFI(shareQrcodeConfig3))));
                            Conversation conversationLJJIFFI = GroupShareQrCodeParamsNew.LJJIFFI(config);
                            if (conversationLJJIFFI != null && (member = conversationLJJIFFI.getMember()) != null) {
                                value = member.getRole();
                            } else {
                                value = GroupRole.ORDINARY.getValue();
                            }
                            pairArr[2] = TuplesKt.to("user_role", C1854550yFe.LJJIJIIJIL(value));
                            String strLJJJI = ConversationExtKt.LJJJI(GroupShareQrCodeParamsNew.LJJIFFI(config));
                            String str = "";
                            if (strLJJJI == null) {
                                strLJJJI = "";
                            }
                            pairArr[3] = TuplesKt.to("group_category", strLJJJI);
                            pairArr[4] = TuplesKt.to("group_create_type", ConversationExtKt.LJJJJ(GroupShareQrCodeParamsNew.LJJIFFI(config)));
                            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(GroupShareQrCodeParamsNew.LJJIFFI(config));
                            if (strLJJLIIIJLLLLLLLZ != null) {
                                str = strLJJLIIIJLLLLLLLZ;
                            }
                            pairArr[5] = TuplesKt.to("group_create_type_new", str);
                            CommonShareQrCodeDialog commonShareQrCodeDialog = new CommonShareQrCodeDialog(context, shareQrcodeConfig2, 32, c1090390eN82, sharePackage3, strLJJIJ, "type_group", MapsKt__MapsKt.mapOf(pairArr));
                            Activity context2 = config.getContext();
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            commonShareQrCodeDialog.show(((FragmentActivity) context2).getSupportFragmentManager(), "GroupShareQrCodeDialog");
                            config.getDymModel().setDialog(commonShareQrCodeDialog);
                            C1090390eN8 c1090390eN83 = c1090390eN8;
                            if (c1090390eN83 != null) {
                                c1090390eN83.LIZJ();
                                return;
                            }
                            return;
                        }
                        IMLog2.LIZJ(IMModuleTag.GROUP_CHAT, "context is not FragmentActivity");
                        return;
                    }
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, config.getContext(), config.getContext().getString(R.string.__res_0x7f114a6a), null, null, 0, false, null, false, 252, null);
                    IMLog2.LJIIJ(IMModuleTag.GROUP_CHAT, "getSaveBitmap is null", null);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        String strLJJJJ;
        String str;
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Object obj = null;
        if (z) {
            if (!config.getQrShowInfo().k) {
                if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(config.getContext(), "网络异常，请稍后再试", (Drawable) null);
                } else {
                    Toast toast2 = DuxToast.lastShownToast.get();
                    if (toast2 != null) {
                        toast2.cancel();
                    }
                    DuxToast.showToast(config.getContext(), "分享异常，请稍后再试", (Drawable) null);
                }
            }
            config.getQrShowInfo().setQrDataLoadFinish(false);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
        }
        String objectId = config.LIZJ.getObjectId();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(objectId);
        if (conversationLJII != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        } else {
            strLJJJJ = null;
        }
        C1836410xmO c1836410xmO = C1836410xmO.LIZIZ;
        Bundle extras = sharePackage.getExtras();
        if (extras != null) {
            obj = extras.get("enter_from");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        c1836410xmO.getClass();
        C1836410xmO.LIZIZ(null, objectId, null, strLJJJJ, str, "group_qrcode", "qrcode_get_fail");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        TextView textView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (i == R.id.ll8) {
            QRCodeInfo qRCodeInfo = (QRCodeInfo) ((LinkedHashMap) ShareQrCodeManager.LIZJ).get(Integer.valueOf(LJIIJ(sharePackage).hashCode()));
            if (qRCodeInfo != null) {
                config.LJI = qRCodeInfo;
            }
            QRCodeInfo qRCodeInfo2 = config.LJI;
            if (qRCodeInfo2 != null) {
                long jLJJLIIIJLLLLLLLZ = qRCodeInfo2.LJJLIIIJLLLLLLLZ();
                ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
                if (viewGroupLIZ != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._1_m_res_0x7f0ab781);
                } else {
                    textView = null;
                }
                if (jLJJLIIIJLLLLLLLZ > 0) {
                    INSTANCE.getClass();
                    String strLJJI = LJJI(jLJJLIIIJLLLLLLLZ, sharePackage);
                    if (textView != null) {
                        textView.setText(strLJJI);
                        textView.setVisibility(0);
                    }
                    config.getQrShowInfo().g = strLJJI;
                } else if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        }
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        ViewGroup viewGroupLIZ2 = config.getDymModel().LIZ();
        if (viewGroupLIZ2 != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ2, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
