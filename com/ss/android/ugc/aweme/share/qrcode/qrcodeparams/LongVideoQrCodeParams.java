package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C0G0D;
import X.C1090390eN8;
import X.C1695730u7U;
import X.C20647515k6;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LongVideoQrCodeParams extends ShareQrCodeParams {
    public static final LongVideoQrCodeParams INSTANCE = new LongVideoQrCodeParams();
    public static final List<InterfaceC1094520eTn> LIZ = CollectionsKt__CollectionsJVMKt.listOf(C20647515k6.LIZ);

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<X.C20650815kd, java.lang.Integer> LJIIIIZZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r10) {
        /*
            r9 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage r10 = (com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage) r10
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r10.b
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            r8 = 1
            r5 = 0
            if (r0 == 0) goto L42
            java.util.List<com.ss.ugc.aweme.LVideoCoverStruct> r0 = r0.coverList
            if (r0 == 0) goto L42
            java.util.Iterator r7 = r0.iterator()
        L17:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r6 = r7.next()
            r0 = r6
            com.ss.ugc.aweme.LVideoCoverStruct r0 = (com.ss.ugc.aweme.LVideoCoverStruct) r0
            long r3 = r0.style
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L17
        L2c:
            com.ss.ugc.aweme.LVideoCoverStruct r6 = (com.ss.ugc.aweme.LVideoCoverStruct) r6
            if (r6 == 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.cover
            if (r0 == 0) goto L42
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L42
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L44
        L42:
            java.lang.String r1 = ""
        L44:
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            X.15kd r1 = X.C20652715kw.LIZ(r1)
            r0 = 2131381299(0x7f0a4c33, float:1.8382911E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r5] = r0
            X.15kd r1 = X.C20652715kw.LIZ
            r0 = 2131381942(0x7f0a4eb6, float:1.8384215E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r8] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            return r0
        L6c:
            r6 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LongVideoQrCodeParams.LJIIIIZZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):java.util.Map");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LongVideoSharePackage longVideoSharePackage = (LongVideoSharePackage) sharePackage;
        LVideoBriefStruct lVideoBriefStruct = longVideoSharePackage.b;
        EpisodeInfoStructNew episodeInfoStructNew = longVideoSharePackage.c;
        if (episodeInfoStructNew == null) {
            episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
        }
        if (episodeInfoStructNew != null) {
            str = episodeInfoStructNew.awemeId;
        } else {
            str = null;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        Pair[] pairArr = new Pair[6];
        String string = sharePackage.getExtras().getString("group_source");
        if (string == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("group_source", string);
        pairArr[1] = TuplesKt.to("episode_type", String.valueOf(C0G0D.LJII(Long.valueOf(sharePackage.getExtras().getLong("episode_type")))));
        String string2 = sharePackage.getExtras().getString("album_id");
        if (string2 == null) {
            string2 = "";
        }
        pairArr[2] = TuplesKt.to("album_id", string2);
        String string3 = sharePackage.getExtras().getString("episode_id");
        if (string3 == null) {
            string3 = "";
        }
        pairArr[3] = TuplesKt.to("episode_id", string3);
        String string4 = sharePackage.getExtras().getString("payment_type");
        if (string4 == null) {
            string4 = "";
        }
        pairArr[4] = TuplesKt.to("payment_type", string4);
        String string5 = sharePackage.getExtras().getString("group_id");
        if (string5 != null) {
            str2 = string5;
        }
        pairArr[5] = TuplesKt.to("group_id", str2);
        return new QrCodeMessageV2(53, str, 0, new HashMap(), MapsKt__MapsKt.hashMapOf(pairArr), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LIZ.get(0).LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LIZ.get(0).LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        String uid;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LongVideoSharePackage longVideoSharePackage = (LongVideoSharePackage) sharePackage;
        LVideoBriefStruct lVideoBriefStruct = longVideoSharePackage.b;
        EpisodeInfoStructNew episodeInfoStructNew = longVideoSharePackage.c;
        if (episodeInfoStructNew == null) {
            episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
        }
        String string = sharePackage.getExtras().getString("click_button", "token");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("platform", string);
        User author = ((LongVideoSharePackage) sharePackage).a.getAuthor();
        Long lValueOf = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        String str4 = "";
        if (uid == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (episodeInfoStructNew == null || (str = episodeInfoStructNew.awemeId) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", sharePackage.getExtras().getString("enter_from", ""));
        eventMapBuilderNewBuilder.appendParam("log_pb", sharePackage.getExtras().getString("log_pb", ""));
        eventMapBuilderNewBuilder.appendParam("group_source", sharePackage.getExtras().getString("group_source", ""));
        eventMapBuilderNewBuilder.appendParam("insert_task_id", sharePackage.getExtras().getString("insert_task_id", ""));
        eventMapBuilderNewBuilder.appendParam("boost_task_id", sharePackage.getExtras().getString("boost_task_id", ""));
        eventMapBuilderNewBuilder.appendParam("recommend_type", sharePackage.getExtras().getString("recommend_type", ""));
        if (episodeInfoStructNew == null || (str2 = episodeInfoStructNew.episodeId) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("episode_id", str2);
        if (episodeInfoStructNew != null) {
            lValueOf = Long.valueOf(episodeInfoStructNew.episodeType);
        }
        eventMapBuilderNewBuilder.appendParam("episode_type", C0G0D.LJII(lValueOf));
        AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct != null && (str3 = albumInfoStruct.albumId) != null) {
            str4 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", str4);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LongVideoQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LongVideoQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String strRelease;
        String strRelease2;
        String str;
        String str2;
        String str3;
        String strLJI;
        String strLJII;
        String str4;
        List<String> list;
        List<String> list2;
        List<String> list3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LVideoBriefStruct lVideoBriefStruct = ((LongVideoSharePackage) sharePackage).b;
        AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
        String str5 = "";
        if (albumInfoStruct == null || (list3 = albumInfoStruct.rewardList) == null) {
            strRelease = "";
        } else {
            strRelease = "";
            for (String str6 : list3) {
                if (strRelease.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(str6);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(' ');
                    sb2.append(str6);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct2 == null || (list2 = albumInfoStruct2.categoryStrType) == null) {
            strRelease2 = "";
        } else {
            strRelease2 = "";
            for (String str7 : list2) {
                if (strRelease2.length() == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(str7);
                    strRelease2 = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(' ');
                    sb4.append(str7);
                    strRelease2 = StringBuilderCache.release(sb4);
                }
            }
        }
        AlbumInfoStruct albumInfoStruct3 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct3 != null && (list = albumInfoStruct3.categoryStrTopic) != null) {
            for (String str8 : list) {
                if (strRelease2.length() == 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease2);
                    sb5.append(str8);
                    strRelease2 = StringBuilderCache.release(sb5);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease2);
                    sb6.append(' ');
                    sb6.append(str8);
                    strRelease2 = StringBuilderCache.release(sb6);
                }
            }
        }
        AlbumInfoStruct albumInfoStruct4 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct4 == null || (str = albumInfoStruct4.title) == null) {
            str = "";
        }
        if (albumInfoStruct4 == null || (str2 = albumInfoStruct4.subTitle) == null) {
            str2 = "";
        }
        Bundle bundle = new Bundle();
        AlbumInfoStruct albumInfoStruct5 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct5 == null || (str3 = albumInfoStruct5.score) == null) {
            str3 = "0";
        }
        bundle.putString("ALBUM_SCORE", str3);
        AlbumInfoStruct albumInfoStruct6 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct6 != null) {
            strLJI = C1695730u7U.LJI(albumInfoStruct6);
        } else {
            strLJI = null;
        }
        bundle.putString("KEY_LABEL", strLJI);
        bundle.putString("KEY_TAG", strRelease2);
        AlbumInfoStruct albumInfoStruct7 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct7 == null || (strLJII = C1695730u7U.LJII(albumInfoStruct7)) == null) {
            strLJII = "";
        }
        bundle.putString("KEY_TYPE", strLJII);
        bundle.putString("KEY_REWARD", strRelease);
        AlbumInfoStruct albumInfoStruct8 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct8 != null && (str4 = albumInfoStruct8.subTitle) != null) {
            str5 = str4;
        }
        bundle.putString("KEY_SUBTITLE", str5);
        return new QrShowInfo(0, null, false, str, str2, null, bundle, 159);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, LIZ.get(0).LIZIZ(), c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            LIZ.get(0).LIZJ(false, config);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<InterfaceC1094520eTn> list = LIZ;
        list.get(0).LJ(i, config);
        if (!z) {
            return;
        }
        list.get(0).LIZJ(true, config);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
