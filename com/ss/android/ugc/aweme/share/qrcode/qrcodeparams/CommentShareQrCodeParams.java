package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C085A;
import X.C1056030dTi;
import X.C1064410dhE;
import X.C1090390eN8;
import X.C1122900fDZ;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.C689430QuI;
import X.C8398039t;
import X.InterfaceC1094340eTV;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.time.Time;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.RadiusConstraintLayout;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class CommentShareQrCodeParams extends ShareQrCodeParams {
    public static final CommentShareQrCodeParams INSTANCE = new CommentShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        List<String> urlList;
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Pair[] pairArr = new Pair[2];
        User user = ((CommentSharePackage) sharePackage).a.getUser();
        if (user != null && (avatarThumb = user.getAvatarThumb()) != null) {
            urlList = avatarThumb.getUrlList();
        } else {
            urlList = null;
        }
        pairArr[0] = TuplesKt.to(C20652715kw.LIZIZ(urlList), Integer.valueOf(R.id.d_i_res_0x7f0a1fdc));
        pairArr[1] = TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap map = new HashMap();
        String cid = ((CommentSharePackage) sharePackage).a.getCid();
        if (cid == null) {
            cid = "";
        }
        map.put("comment_id", cid);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        String aid = null;
        if (awemeLIZIZ != null) {
            numValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
        } else {
            numValueOf = null;
        }
        map.put("aweme_type", String.valueOf(numValueOf));
        map.put("enter_from", sharePackage.getExtras().getString("enter_from", ""));
        Aweme awemeLIZIZ2 = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ2 != null) {
            aid = awemeLIZIZ2.getAid();
        }
        return new QrCodeMessageV2(47, aid, 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJI(SharePackage sharePackage) {
        String aid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        String string2 = sharePackage.getExtras().getString("enter_from", "");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_form", "pic");
        eventMapBuilderNewBuilder.appendParam("object_id", ((CommentSharePackage) sharePackage).a.getCid());
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("enter_from", string2);
        eventMapBuilderNewBuilder.appendParam("share_scene", UGCMonitor.EVENT_COMMENT);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "mobQrCodeDialogShow", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        String aid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage.getExtras().getBoolean("is_click_share")) {
            return;
        }
        String string = sharePackage.getExtras().getString("click_button", "");
        String string2 = sharePackage.getExtras().getString("enter_from", "");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_form", "pic");
        eventMapBuilderNewBuilder.appendParam("object_id", ((CommentSharePackage) sharePackage).a.getCid());
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("enter_from", string2);
        eventMapBuilderNewBuilder.appendParam("share_scene", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("target", "cancel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "mobQrCodeDialogUnShow", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String desc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String text = ((CommentSharePackage) sharePackage).a.getText();
        if (text == null) {
            text = "";
        }
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ == null || (desc = awemeLIZIZ.getDesc()) == null) {
            desc = "";
        }
        return new QrShowInfo(0, null, false, text, desc, null, null, 415);
    }

    public static void LJJI(ImageView imageView, ShareQrcodeConfig shareQrcodeConfig) {
        String strRelease;
        Bitmap bitmapLIZIZ;
        Bitmap bitmap;
        Object obj = ((LinkedHashMap) shareQrcodeConfig.LJII).get("comment_qr_code_share_bg");
        if ((obj instanceof Bitmap) && (bitmap = (Bitmap) obj) != null) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        if (RangesKt___RangesKt.random(new IntRange(1, 2), Random.Default) == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("comment_qr_code_share_bg");
            sb.append("_warm.webp");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("comment_qr_code_share_bg");
            sb2.append("_cold.webp");
            strRelease = StringBuilderCache.release(sb2);
        }
        C1122900fDZ c1122900fDZ = C1122900fDZ.LJFF;
        if (c1122900fDZ.LIZ(strRelease) && (bitmapLIZIZ = c1122900fDZ.LIZIZ(strRelease)) != null) {
            shareQrcodeConfig.LJII.put("comment_qr_code_share_bg", bitmapLIZIZ);
            imageView.setImageBitmap(bitmapLIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        String aid;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("enter_from", "");
        sharePackage.getExtras().putBoolean("is_click_share", true);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_form", "pic");
        eventMapBuilderNewBuilder.appendParam("object_id", ((CommentSharePackage) sharePackage).a.getCid());
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("platform", channelKey);
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("share_scene", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("target", "share");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = "";
        String string = sharePackage.getExtras().getString("enter_from", "");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        String string2 = sharePackage.getExtras().getString("previous_page");
        if (string2 != null) {
            str = string2;
        }
        qrCodeSaveEvent.LJIJJ = str;
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJII = string;
        qrCodeSaveEvent.LJJ = "tap_comment";
        String cid = ((CommentSharePackage) sharePackage).a.getCid();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        qrCodeSaveEvent.LJ("comment_id", cid, c8398039t);
        qrCodeSaveEvent.LJ("content_type", UGCMonitor.EVENT_COMMENT, c8398039t);
        qrCodeSaveEvent.post();
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        HashMap<? extends String, ? extends String> map;
        String uid;
        String aid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        String string2 = sharePackage.getExtras().getString("enter_from", "");
        Serializable serializable = sharePackage.getExtras().getSerializable("share_log_extra");
        String aid2 = null;
        if (serializable instanceof HashMap) {
            map = (HashMap) serializable;
        } else {
            map = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("platform", string);
        CommentSharePackage commentSharePackage = (CommentSharePackage) sharePackage;
        eventMapBuilderNewBuilder.appendParam("comment_id", commentSharePackage.a.getCid());
        User user = commentSharePackage.a.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", string2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "tap_comment");
        eventMapBuilderNewBuilder.appendParam(map);
        TrackerAttributionWrapper.LJFF("share_comment", eventMapBuilderNewBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C1056030dTi(string2)), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("comment_id", commentSharePackage.a.getCid());
        eventMapBuilderNewBuilder2.appendParam("content_type", UGCMonitor.EVENT_COMMENT);
        Aweme awemeLIZIZ2 = C1064410dhE.LIZIZ(sharePackage);
        if (awemeLIZIZ2 != null) {
            aid2 = awemeLIZIZ2.getAid();
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder2.appendParam("platform", string);
        eventMapBuilderNewBuilder2.appendParam("enter_from", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.CommentShareQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        ViewGroup viewGroup;
        User author;
        String nickname;
        String str;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3360, new FrameLayout(context));
        String nickname2 = null;
        if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
            return null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ct0);
        if (textView != null) {
            String str2 = config.getQrShowInfo().f;
            if (str2 != null && str2.length() != 0) {
                str = config.getQrShowInfo().f;
                Intrinsics.checkNotNull(str);
            } else {
                str = "该评论内容暂不支持展示，打开抖音扫一扫，前往评论区查看";
            }
            if (str.length() <= 9) {
                textView.setMaxLines(1);
                textView.setTextSize(30.0f);
            } else {
                textView.setMaxLines(4);
                textView.setTextSize(17.0f);
            }
            textView.setText(CommentServiceImpl.LLLL().LJJJJL(context, str, textView.getLineHeight()));
        }
        CommentShareQrCodeParams commentShareQrCodeParams = INSTANCE;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_2_res_0x7f0a8ba5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        commentShareQrCodeParams.getClass();
        LJJI((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, config);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d_k_res_0x7f0a1fde);
        String str3 = "";
        if (textView2 != null) {
            User user = ((CommentSharePackage) sharePackage).a.getUser();
            if (user == null || (nickname = user.getNickname()) == null) {
                nickname = "";
            }
            textView2.setText(nickname);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.edw);
        if (textView3 != null) {
            AhaUtil.Companion.getClass();
            Time time = Time.LIZ;
            long createTime = ((CommentSharePackage) sharePackage).a.getCreateTime() * 1000;
            DateFormat dateInstance = DateFormat.getDateInstance(3);
            Intrinsics.checkNotNullExpressionValue(dateInstance, "getDateInstance(...)");
            time.getClass();
            textView3.setText(dateInstance.format(new Date(createTime)));
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ees);
        if (textView4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
            if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
                nickname2 = author.getNickname();
            }
            sb.append(nickname2);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                str3 = strRelease;
            }
            textView4.setText(str3);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6);
        if (textView5 != null) {
            textView5.setText(config.getQrShowInfo().g);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x56);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d_i_res_0x7f0a1fdc);
        if (imageView2 != null) {
            imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.d_i_res_0x7f0a1fdc)));
        }
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(C689430QuI.LIZ(375), 1073741824), View.MeasureSpec.makeMeasureSpec(C689430QuI.LIZ(534), 0));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) throws Throwable {
        ViewGroup viewGroup;
        User author;
        String desc;
        String nickname;
        String str;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3360, new FrameLayout(context), false);
        String nickname2 = null;
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) == null) {
            return null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ct0);
        if (textView != null) {
            String str2 = config.getQrShowInfo().f;
            if (str2 != null && str2.length() != 0) {
                str = config.getQrShowInfo().f;
                Intrinsics.checkNotNull(str);
            } else {
                str = "该评论内容暂不支持展示，打开抖音扫一扫，前往评论区查看";
            }
            if (str.length() <= 9) {
                textView.setMaxLines(1);
                textView.setTextSize(30.0f);
            } else {
                textView.setMaxLines(4);
                textView.setTextSize(18.0f);
                textView.setLineSpacing(22.0f, textView.getLineSpacingMultiplier());
            }
            textView.setText(CommentServiceImpl.LLLL().LJJJJL(context, str, textView.getLineHeight()));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d_k_res_0x7f0a1fde);
        String str3 = "";
        if (textView2 != null) {
            User user = ((CommentSharePackage) sharePackage).a.getUser();
            if (user == null || (nickname = user.getNickname()) == null) {
                nickname = "";
            }
            textView2.setText(nickname);
            textView2.setTextSize(16.0f);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.edw);
        if (textView3 != null) {
            AhaUtil.Companion.getClass();
            Time time = Time.LIZ;
            long createTime = ((CommentSharePackage) sharePackage).a.getCreateTime() * 1000;
            DateFormat dateInstance = DateFormat.getDateInstance(3);
            Intrinsics.checkNotNullExpressionValue(dateInstance, "getDateInstance(...)");
            time.getClass();
            textView3.setText(dateInstance.format(new Date(createTime)));
            textView3.setTextSize(16.0f);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ei__res_0x7f0a21db);
        if (textView4 != null) {
            textView4.setTextSize(16.0f);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.eex);
        if (textView5 != null) {
            textView5.setTextSize(16.0f);
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ec3);
        if (textView6 != null) {
            textView6.setTextSize(16.0f);
        }
        TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6);
        if (textView7 != null) {
            Aweme awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage);
            if (awemeLIZIZ != null) {
                desc = awemeLIZIZ.getDesc();
            } else {
                desc = null;
            }
            textView7.setText(desc);
            textView7.setTextSize(16.0f);
        }
        CommentShareQrCodeParams commentShareQrCodeParams = INSTANCE;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_2_res_0x7f0a8ba5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        commentShareQrCodeParams.getClass();
        LJJI((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, config);
        TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ees);
        if (textView8 != null) {
            textView8.setTextSize(16.0f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            Aweme awemeLIZIZ2 = C1064410dhE.LIZIZ(sharePackage);
            if (awemeLIZIZ2 != null && (author = awemeLIZIZ2.getAuthor()) != null) {
                nickname2 = author.getNickname();
            }
            sb.append(nickname2);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                str3 = strRelease;
            }
            textView8.setText(str3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_6_res_0x7f0a8ba9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        RadiusConstraintLayout radiusConstraintLayout = (RadiusConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.eb2);
        if (radiusConstraintLayout != null) {
            radiusConstraintLayout.setRadius(C085A.LIZIZ(12));
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cjk)).setText("不分享");
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(0);
            dmtStatusView.showLoading();
        }
        viewGroup.setScaleX(0.75f);
        viewGroup.setScaleY(0.75f);
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ChannelQrCodeDialog channelQrCodeDialog = new ChannelQrCodeDialog(config.getContext(), config, c1090390eN8);
        config.getDymModel().setDialog(channelQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(channelQrCodeDialog);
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
            dmtStatusView.reset();
            dmtStatusView.setVisibility(8);
        }
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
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
                dmtStatusView.reset();
                dmtStatusView.setVisibility(8);
            }
        }
    }
}
