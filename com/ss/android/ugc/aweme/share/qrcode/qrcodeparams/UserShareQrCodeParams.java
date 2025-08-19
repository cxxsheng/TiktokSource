package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20668315nS;
import X.C689430QuI;
import X.C785020Uk5;
import X.InterfaceC1094340eTV;
import X.InterfaceC20654215lB;
import X.InterfaceC20714515uu;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.UserShareQrCodeParams;
import com.ss.android.ugc.aweme.share.social.relation.UserShareQRHelper;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UserShareQrCodeParams extends ShareQrCodeParams {
    public static final UserShareQrCodeParams INSTANCE = new UserShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        boolean z;
        InterfaceC20654215lB interfaceC20654215lB;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call stopScreenShotObserve, valid:");
        if (UserShareQRHelper.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.i("UserShareQR", StringBuilderCache.release(sb));
        WeakReference<InterfaceC20654215lB> weakReference = UserShareQRHelper.LIZ;
        if (weakReference != null && (interfaceC20654215lB = weakReference.get()) != null) {
            interfaceC20654215lB.release();
        }
        UserShareQRHelper.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Map<String, String> paramMap;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof UserSharePackage)) {
            return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
        }
        String uid = ((UserSharePackage) sharePackage).a.getUid();
        HashMap map = new HashMap();
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params", ""), sharePackage.getItemType());
        Intrinsics.checkNotNull(mapLIZ);
        map.putAll(mapLIZ);
        String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
        if (strLJFF != null) {
            map.put("life_share_ext", strLJFF);
        }
        SocialShareExt socialShareExtLIZIZ = C20668315nS.LIZIZ(sharePackage);
        if (socialShareExtLIZIZ != null && (paramMap = socialShareExtLIZIZ.toParamMap()) != null) {
            for (Map.Entry<String, String> entry : paramMap.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return new QrCodeMessageV2(4, uid, 1, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage, channelKey, "");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String uniqueId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof UserSharePackage)) {
            return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        }
        UserSharePackage userSharePackage = (UserSharePackage) sharePackage;
        String nickname = userSharePackage.a.getNickname();
        Object[] objArr = new Object[1];
        User user = userSharePackage.a;
        if (user != null) {
            if (TextUtils.isEmpty(user.getUniqueId())) {
                uniqueId = user.getShortId();
            } else {
                uniqueId = user.getUniqueId();
            }
        } else {
            uniqueId = null;
        }
        if (StringUtils.isEmpty(uniqueId)) {
            uniqueId = "";
        }
        objArr[0] = uniqueId;
        String string = context.getString(R.string.__res_0x7f11673e, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new QrShowInfo(0, null, false, nickname, str, null, null, 415);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        User user;
        Integer num;
        UserSharePackage userSharePackage;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        String signature = null;
        if ((sharePackage instanceof UserSharePackage) && (userSharePackage = (UserSharePackage) sharePackage) != null) {
            user = userSharePackage.a;
        } else {
            user = null;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d44b9, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2r__res_0x7f0abaea);
        if (textView != null) {
            textView.setText(config.getQrShowInfo().f);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._16j_res_0x7f0ab6de);
        if (textView2 != null) {
            textView2.setText(config.getQrShowInfo().g);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2___res_0x7f0abe12);
        if (textView3 != null) {
            if (user != null) {
                signature = user.getSignature();
            }
            textView3.setText(signature);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nix);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        Object obj = ((LinkedHashMap) config.LJII).get("profile_view_background");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            int iIntValue = num.intValue();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wd__res_0x7f0a92cb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iIntValue);
            }
            UserShareQrCodeParams userShareQrCodeParams = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(Integer.toHexString(iIntValue));
            String strRelease = StringBuilderCache.release(sb);
            userShareQrCodeParams.getClass();
            LJJII(120.0f, context, imageView, strRelease);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4s__res_0x7f0ac7b2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(Integer.toHexString(iIntValue));
            LJJII(29.0f, context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, StringBuilderCache.release(sb2));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.logo);
        if (imageView2 != null) {
            imageView2.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getShareCardLogoDes());
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_7_res_0x7f0abde7);
        if (textView4 != null) {
            textView4.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareScanTipsRes(context));
        }
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824), View.MeasureSpec.makeMeasureSpec(C689430QuI.LIZ(560), 1073741824));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(final ShareQrcodeConfig config, SharePackage sharePackage) {
        UserSharePackage userSharePackage;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3354, new FrameLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        if (!(sharePackage instanceof UserSharePackage) || (userSharePackage = (UserSharePackage) sharePackage) == null) {
            return null;
        }
        UrlModel avatarMedium = userSharePackage.a.getAvatarMedium();
        if (avatarMedium != null) {
            QrCodeImpl.LJIIJJI().LJ(avatarMedium, new InterfaceC20714515uu() { // from class: X.15lA
                @Override // X.InterfaceC20714515uu
                public final void LIZ(int i) {
                    config.LJII.put("profile_view_background", Integer.valueOf(i));
                    ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
                    if (viewGroupLIZ != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.ll8);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            UserShareQrCodeParams.INSTANCE.getClass();
                            UserShareQrCodeParams.LJJIFFI(i, 120, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.i6w);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            UserShareQrCodeParams.INSTANCE.getClass();
                            UserShareQrCodeParams.LJJIFFI(i, 12, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._4s__res_0x7f0ac7b2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                            UserShareQrCodeParams.INSTANCE.getClass();
                            UserShareQrCodeParams.LJJIFFI(i, 21, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        }
                    }
                }
            }, UGFileUtilsKt.getContext());
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
        if (textView != null) {
            textView.setText(config.getQrShowInfo().f);
            textView.setGravity(1);
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                layoutParams4.leftMargin = C689430QuI.LIZ(16);
                layoutParams4.rightMargin = C689430QuI.LIZ(16);
            }
            textView.setTextSize(18.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.ConstTextInverse));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6);
        if (textView2 != null) {
            textView2.setText(config.getQrShowInfo().g);
            textView2.setGravity(1);
            textView2.setTypeface(Typeface.DEFAULT);
            textView2.setTextSize(13.0f);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.ConstTextInverse));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_j_res_0x7f0a8b92);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.oc0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nis);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f085a17);
            ViewGroup.LayoutParams layoutParams6 = imageView.getLayoutParams();
            if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams6) != null) {
                layoutParams3.width = C689430QuI.LIZ(247);
                layoutParams3.height = C689430QuI.LIZ(134);
                layoutParams3.leftMargin = C689430QuI.LIZ(16);
                layoutParams3.rightMargin = C689430QuI.LIZ(16);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i5l);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams7) != null) {
                layoutParams2.width = C689430QuI.LIZ(175);
                layoutParams2.height = C689430QuI.LIZ(175);
                layoutParams2.topMargin = C689430QuI.LIZ(40);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ptu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            ViewGroup.LayoutParams layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams8) != null) {
                layoutParams.topMargin = C689430QuI.LIZ(12);
                layoutParams.bottomMargin = C689430QuI.LIZ(16);
            }
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_h_res_0x7f0abdf5);
        if (textView3 != null) {
            textView3.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareScanTipsRes(context));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x56);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        }
        return viewGroup;
    }

    public static void LJJIFFI(int i, int i2, View view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C689430QuI.LIZ(i2));
        gradientDrawable.setColor(i);
        view.setBackground(gradientDrawable);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        UserShareQRHelper.LIZ(config, sharePackage);
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    public static void LJJI(SharePackage sharePackage, String channelKey, String saveMethod) {
        UserSharePackage userSharePackage;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(saveMethod, "saveMethod");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = UGCMonitor.TYPE_VIDEO;
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "general";
        Intrinsics.checkNotNull(qrCodeSaveEvent);
        User user = null;
        if ((sharePackage instanceof UserSharePackage) && (userSharePackage = (UserSharePackage) sharePackage) != null) {
            user = userSharePackage.a;
        }
        for (Map.Entry entry : C785020Uk5.LIZIZ(user).entrySet()) {
            qrCodeSaveEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
        }
        qrCodeSaveEvent.LJJIIJZLJL = C20668315nS.LIZJ(sharePackage);
        String string = sharePackage.getExtras().getString("profile_share_enter_from");
        if (string != null && string.length() != 0) {
            qrCodeSaveEvent.LIZLLL("enter_from", string);
        }
        qrCodeSaveEvent.LIZLLL("content_type", "person");
        if (saveMethod.length() > 0) {
            qrCodeSaveEvent.LIZLLL("save_method", saveMethod);
        }
        qrCodeSaveEvent.post();
    }

    public static void LJJII(float f, Context context, View view, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, f));
        if (TextUtils.isEmpty(str)) {
            gradientDrawable.setColor(-1);
        } else {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        if (view != null) {
            view.setBackgroundDrawable(gradientDrawable);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            if (!config.getQrShowInfo().k) {
                if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
                } else {
                    Toast toast2 = DuxToast.lastShownToast.get();
                    if (toast2 != null) {
                        toast2.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "分享异常，请稍后再试", (Drawable) null);
                }
            }
            config.getQrShowInfo().setQrDataLoadFinish(false);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
