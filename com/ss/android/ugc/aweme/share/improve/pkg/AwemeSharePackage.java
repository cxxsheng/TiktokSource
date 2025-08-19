package com.ss.android.ugc.aweme.share.improve.pkg;

import X.AbstractC20673315oG;
import X.AnonymousClass1496;
import X.C1027220cjF;
import X.C1081320e8V;
import X.C1093580eSH;
import X.C1094460eTh;
import X.C10W6;
import X.C1280360jJX;
import X.C1390260mAn;
import X.C1440650nU4;
import X.C16EO;
import X.C1837340xnt;
import X.C1865690yXc;
import X.C1972707hK;
import X.C1994307ko;
import X.C1GPY;
import X.C20673115oE;
import X.C20673215oF;
import X.C20703015t3;
import X.C20724315wU;
import X.C207487161a;
import X.C21629519e6;
import X.C21630919eK;
import X.C2227308hI;
import X.C411990Fys;
import X.C562730LvQ;
import X.InterfaceC1094210eTI;
import X.InterfaceC20672715oA;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.ImFastShareClickToSharePanel;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams;
import com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.utils.UrlShorter;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class AwemeSharePackage extends SharePackage {
    public static final Set<Integer> b;
    public final Aweme a;

    public static final class Companion {
        public static Set LIZJ() {
            return AwemeSharePackage.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:539:0x0aab  */
        /* JADX WARN: Removed duplicated region for block: B:542:0x0ac0  */
        /* JADX WARN: Removed duplicated region for block: B:545:0x0b02  */
        /* JADX WARN: Removed duplicated region for block: B:548:0x0b13  */
        /* JADX WARN: Removed duplicated region for block: B:551:0x0b21  */
        /* JADX WARN: Removed duplicated region for block: B:554:0x0b45  */
        /* JADX WARN: Removed duplicated region for block: B:557:0x0b4e  */
        /* JADX WARN: Removed duplicated region for block: B:560:0x0b5a  */
        /* JADX WARN: Removed duplicated region for block: B:565:0x0b69  */
        /* JADX WARN: Removed duplicated region for block: B:568:0x0b74  */
        /* JADX WARN: Removed duplicated region for block: B:571:0x0b86  */
        /* JADX WARN: Removed duplicated region for block: B:574:0x0ba7  */
        /* JADX WARN: Removed duplicated region for block: B:577:0x0bb1  */
        /* JADX WARN: Removed duplicated region for block: B:578:0x0bb3  */
        /* JADX WARN: Removed duplicated region for block: B:579:0x0bb5  */
        /* JADX WARN: Removed duplicated region for block: B:581:0x0bba  */
        /* JADX WARN: Removed duplicated region for block: B:582:0x0bbc  */
        /* JADX WARN: Removed duplicated region for block: B:583:0x0bbe  */
        /* JADX WARN: Removed duplicated region for block: B:584:0x0bc1  */
        /* JADX WARN: Removed duplicated region for block: B:585:0x0bc5  */
        /* JADX WARN: Removed duplicated region for block: B:628:0x0d00  */
        /* JADX WARN: Type inference failed for: r11v104 */
        /* JADX WARN: Type inference failed for: r11v88 */
        /* JADX WARN: Type inference failed for: r11v89, types: [boolean, int] */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r29, android.content.Context r30, int r31, java.lang.String r32, java.lang.String r33, android.os.Bundle r34) {
            /*
                Method dump skipped, instructions count: 4333
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage.Companion.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme, android.content.Context, int, java.lang.String, java.lang.String, android.os.Bundle):com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
        }

        public static String LIZLLL(Aweme aweme) {
            String str;
            Integer numIsBizAccount;
            if (aweme == null) {
                return "0";
            }
            User author = aweme.getAuthor();
            if (author != null) {
                str = author.accountCertInfo;
            } else {
                str = null;
            }
            UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str);
            if (userCertInfoFromJsonString == null || (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) == null || numIsBizAccount.intValue() != 1) {
                return "0";
            }
            return ProfileManager.VERSION;
        }

        public static boolean LJII(Context context) {
            IFeedLiveShareService iFeedLiveShareServiceLJIIL = FeedLiveShareServiceImpl.LJIIL();
            AnonymousClass1496 anonymousClass1496LJIILL = iFeedLiveShareServiceLJIIL.LIZLLL().LJIILL();
            if ((anonymousClass1496LJIILL == null || !anonymousClass1496LJIILL.LIZIZ()) && !Intrinsics.areEqual(iFeedLiveShareServiceLJIIL.LJIIJ().LIZ(context), Boolean.TRUE)) {
                return false;
            }
            return true;
        }

        public static AwemeSharePackage LJIIL(Context context, Aweme aweme) {
            String lastUpdateTime;
            ShareInfo shareInfo = aweme.getShareInfo();
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("ranking");
            builder.LIZIZ = "hot_search_ranking_list";
            builder.LIZJ = "我在看抖音热榜，发现最火的内容，赶快来看！";
            String shareLinkDesc = shareInfo.getShareLinkDesc();
            String str = "";
            if (shareLinkDesc == null) {
                shareLinkDesc = "";
            }
            builder.LIZLLL = shareLinkDesc;
            String shareUrl = shareInfo.getShareUrl();
            if (shareUrl != null) {
                str = shareUrl;
            }
            builder.LJ = str;
            AwemeSharePackage awemeSharePackage = new AwemeSharePackage(aweme, builder);
            Bundle extras = awemeSharePackage.getExtras();
            extras.putString("app_name", context.getString(R.string.app_name));
            extras.putInt("aweme_type", 1801);
            HotSearchEntity cellHotSpotData = aweme.getCellHotSpotData();
            if (cellHotSpotData != null) {
                lastUpdateTime = cellHotSpotData.getLastUpdateTime();
            } else {
                lastUpdateTime = null;
            }
            extras.putString("update_time", lastUpdateTime);
            return awemeSharePackage;
        }

        public static void LIZIZ(Bundle bundle, Aweme aweme) throws JSONException {
            String logExtra;
            String str;
            String str2;
            Room roomLIZ;
            RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
            Object obj;
            Intrinsics.checkNotNullParameter(bundle, "<this>");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IMProxy.get().getExperimentService().LJI();
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo == null || (logExtra = anchorInfo.getLogExtra()) == null) {
                logExtra = "";
            }
            Object obj2 = null;
            try {
                obj = new JSONObject(logExtra).get("life_publish_type");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.pk.awe21", "fil1sen10msmp", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (obj instanceof String) {
                str = (String) obj;
                if (str != null) {
                    linkedHashMap.put("life_publish_type", str);
                }
            } else {
                str = null;
            }
            if (str != null || (((roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLife()) || aweme.isLifeItem)) {
                linkedHashMap.put("is_life_item", ProfileManager.VERSION);
            }
            try {
                Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ2 == null || (str2 = roomLIZ2.itemExplicitInfo) == null) {
                    str2 = "{}";
                }
                obj2 = new JSONObject(str2).get("is_ecom_live");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha.imp.pk.awe21", "fil1sen10msmp", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (C1027220cjF.LIZIZ().getShareBeforeShareService().LIZIZ(aweme) || Intrinsics.areEqual(obj2, (Object) 1)) {
                linkedHashMap.put("is_ecom_item", ProfileManager.VERSION);
            }
            FragmentBundleDataDelegateKt.put(bundle, "mob_param_send_message_response", linkedHashMap);
        }

        public static AwemeSharePackage LJIILL(Context context, Aweme aweme) throws NumberFormatException {
            String uid;
            String shareUrl;
            String shareUrl2;
            long j;
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("aweme");
            User author = aweme.getAuthor();
            UrlModel cover = null;
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            String str = "";
            if (uid == null) {
                uid = "";
            }
            builder.LIZIZ = uid;
            String shareTitle = aweme.getShareInfo().getShareTitle();
            if (shareTitle == null) {
                shareTitle = "";
            }
            builder.LIZJ = shareTitle;
            String shareDesc = aweme.getShareInfo().getShareDesc();
            if (shareDesc == null) {
                shareDesc = "";
            }
            builder.LIZLLL = shareDesc;
            ShareInfo shareInfo = aweme.getShareInfo();
            if (shareInfo == null || (shareUrl = shareInfo.getShareUrl()) == null) {
                shareUrl = aweme.getShareUrl();
            }
            String strLIZ = C1280360jJX.LIZ(shareUrl);
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.LJ = strLIZ;
            builder.LJIIJJI = LJII(context);
            AwemeSharePackage awemeSharePackage = new AwemeSharePackage(aweme, builder);
            Bundle extras = awemeSharePackage.getExtras();
            Video video = aweme.getVideo();
            if (video != null) {
                cover = video.getCover();
            }
            extras.putSerializable("video_cover", cover);
            extras.putString("enter_from", "solo_ktv");
            extras.putInt("card_type", 3);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            extras.putString("aid", aid);
            try {
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    j = Long.parseLong(aid2);
                } else {
                    j = 0;
                }
                extras.putLong("video_id", j);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.pk.awe21", "pasolktaw", "java/lang/Exception", ProfileManager.VERSION);
                extras.putLong("video_id", 0L);
            }
            ShareInfo shareInfo2 = aweme.getShareInfo();
            if (shareInfo2 == null || (shareUrl2 = shareInfo2.getShareUrl()) == null) {
                shareUrl2 = aweme.getShareUrl();
            }
            String strLIZ2 = C1280360jJX.LIZ(shareUrl2);
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            extras.putString("video_scheme", str);
            extras.putBoolean("data_ready", false);
            HashMap map = new HashMap();
            map.put("anchor_type", "solo_ktv");
            map.put(PushMessageHelper.MESSAGE_TYPE, "share_video");
            extras.putSerializable("mob_param_send_message", map);
            extras.putSerializable("mob_param_send_message_response", map);
            LiveOuterService.LLLLLLIL().LJJLIIIJLLLLLLLZ(extras);
            LiveOuterService.LLLLLLIL().LLIIIILZ(extras);
            return awemeSharePackage;
        }

        public static String LIZ(Aweme aweme, String str, String str2) throws JSONException {
            String secUid;
            if (str.length() == 0) {
                return "";
            }
            C1440650nU4 c1440650nU4 = new C1440650nU4(str);
            User author = aweme.getAuthor();
            if (author != null) {
                secUid = author.getSecUid();
            } else {
                secUid = null;
            }
            c1440650nU4.LIZLLL("sec_author_id", secUid);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
            jSONObject.put("carrier_source", str2);
            jSONObject.put("source_method", "shop_product_video");
            c1440650nU4.LIZLLL("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            String strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
            return strLJ;
        }

        public static void LJIILLIIL(Aweme aweme, Bundle bundle, String str) {
            IMShareStruct iMShareStruct;
            List<IMShareRecordStruct> list;
            IMShareRecordStruct iMShareRecordStruct;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (IMProxy.get().getExperimentService().LJIIIIZZ(aweme, str, null, false, false) && (iMShareStruct = aweme.imShare) != null && (list = iMShareStruct.shareRecords) != null && (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                long j = iMShareRecordStruct.fromUid;
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(String.valueOf(j));
                bundle.putStringArrayList("im_share_black_list", arrayList);
            }
        }

        public static AwemeSharePackage LJIILJJIL(Aweme aweme, String str, String str2) {
            boolean z;
            String uriString;
            String str3;
            aweme.setShareInfo(C20703015t3.LIZIZ(aweme.getShareInfo()));
            boolean z2 = aweme instanceof LocalVideoMemoryAweme;
            if (!z2 && !(aweme instanceof LocalThemeVideoMemoryAweme)) {
                z = false;
            } else {
                z = true;
            }
            if (aweme instanceof LocalThemeVideoMemoryAweme) {
                uriString = ((LocalThemeVideoMemoryAweme) aweme).getUriString();
            } else if (z2) {
                uriString = ((LocalVideoMemoryAweme) aweme).getUriString();
            } else if (aweme instanceof LocalImagesMemoryAweme) {
                uriString = ((LocalImagesMemoryAweme) aweme).getUris().get(0);
            } else {
                uriString = "";
            }
            SharePackage.Builder builder = new SharePackage.Builder();
            if (z) {
                str3 = "story_video";
            } else {
                str3 = "pic";
            }
            builder.itemType(str3);
            builder.LIZJ("enter_method", str2);
            builder.LIZJ("enter_from", str);
            builder.LJIIJ.putDouble("create_timestamp", aweme.getCreateTime());
            if (SettingsManager.getInstance().getBooleanValue("im_memories_share_fix_snack_bar_setting", true)) {
                builder.LIZJ("share_success_right_tip", "see");
                String aid = aweme.getAid();
                if (aid != null) {
                    builder.LIZJ("aid", aid);
                }
            }
            Bundle bundle = builder.LJIIJ;
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(uriString);
            bundle.putSerializable("video_cover", urlModel);
            return new AwemeSharePackage(aweme, builder);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String LJ(com.ss.android.ugc.aweme.feed.model.Aweme r7, android.content.Context r8, boolean r9, com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage r10) {
            /*
                r2 = 1
                if (r7 == 0) goto L90
                com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
                if (r0 == 0) goto L90
                java.lang.Integer r0 = r0.getType()
                if (r0 == 0) goto L90
                int r1 = r0.intValue()
                r0 = 2
                if (r1 != r0) goto L90
                r0 = 1
            L17:
                java.lang.String r5 = "c.s.a.u.aw.sha.imp.pk.awe21"
                java.lang.String r4 = "1"
                java.lang.String r3 = "java/lang/Throwable"
                r6 = 0
                if (r0 == 0) goto L37
                com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r7.getPoiStruct()
                if (r0 == 0) goto L8e
                com.ss.android.ugc.aweme.base.share.ShareInfo r0 = r0.shareInfo
                if (r0 == 0) goto L8e
                java.lang.String r1 = r0.getLifeShareExt()
            L2e:
                boolean r0 = android.text.TextUtils.isEmpty(r1)
                if (r0 != 0) goto Lce
                if (r1 == 0) goto Lad
                goto L92
            L37:
                if (r9 == 0) goto L51
                if (r7 == 0) goto L60
                com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
                if (r0 == 0) goto L60
                java.lang.Integer r0 = r0.getType()
                if (r0 == 0) goto L60
                int r1 = r0.intValue()
                r0 = 13010(0x32d2, float:1.8231E-41)
                if (r1 != r0) goto L60
            L4f:
                if (r2 == 0) goto L8e
            L51:
                if (r7 == 0) goto L8e
                com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
                if (r0 == 0) goto L8e
                java.lang.String r0 = r0.getExtra()
                if (r0 == 0) goto L8e
                goto L62
            L60:
                r2 = 0
                goto L4f
            L62:
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L77
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L77
                java.lang.String r0 = "spu_anchor_share_info"
                org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> L77
                java.lang.String r0 = "life_share_ext"
                java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L77
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L77
                goto L84
            L77:
                r1 = move-exception
                java.lang.String r0 = "georilifshext1faw"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                kotlin.Result.m1866constructorimpl(r1)
            L84:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 == 0) goto L8b
                r1 = r6
            L8b:
                java.lang.String r1 = (java.lang.String) r1
                goto L2e
            L8e:
                r1 = r6
                goto L2e
            L90:
                r0 = 0
                goto L17
            L92:
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb7
                r2.<init>(r1)     // Catch: java.lang.Throwable -> Lb7
                java.util.List<X.0clQ> r0 = X.C1028530clM.LIZ     // Catch: java.lang.Throwable -> Lb7
                java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Lb7
            L9d:
                boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb7
                if (r0 == 0) goto Laf
                java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Lb7
                X.0clQ r0 = (X.InterfaceC1028570clQ) r0     // Catch: java.lang.Throwable -> Lb7
                r0.LIZIZ(r2, r8, r10)     // Catch: java.lang.Throwable -> Lb7
                goto L9d
            Lad:
                r1 = r6
                goto Lb3
            Laf:
                java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Throwable -> Lb7
            Lb3:
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lb7
                goto Lc4
            Lb7:
                r1 = move-exception
                java.lang.String r0 = "glifshext1fawandfil1iint7shpac"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                kotlin.Result.m1866constructorimpl(r1)
            Lc4:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 != 0) goto Lcb
                r6 = r1
            Lcb:
                r1 = r6
                java.lang.String r1 = (java.lang.String) r1
            Lce:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage.Companion.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, android.content.Context, boolean, com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage):java.lang.String");
        }

        public static AwemeSharePackage LJIILIIL(Aweme aweme, Context context, int i, String str) throws JSONException {
            Room roomLIZ;
            String str2;
            String str3;
            String str4;
            List<String> urls;
            String nickname;
            String uid;
            String str5;
            String uid2;
            String secUid;
            String uid3;
            List<String> urls2;
            UrlModel avatarMedium;
            List<String> urlList;
            UrlModel avatarThumb = null;
            if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
                if (roomLIZ.getId() != 0) {
                    str2 = "live";
                } else {
                    str2 = "web";
                }
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType(str2);
                String shareUrl = roomLIZ.getShareUrl();
                String str6 = "";
                if (shareUrl == null) {
                    shareUrl = "";
                }
                builder.getClass();
                builder.LJ = shareUrl;
                String title = roomLIZ.getTitle();
                if (title == null) {
                    title = "";
                }
                builder.LIZJ = title;
                String desc = aweme.getDesc();
                if (desc == null) {
                    desc = "";
                }
                builder.LIZLLL = desc;
                builder.LIZIZ = String.valueOf(roomLIZ.getId());
                User author = aweme.getAuthor();
                if (author != null && (avatarMedium = author.getAvatarMedium()) != null && (urlList = avatarMedium.getUrlList()) != null) {
                    str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str3 = null;
                }
                FrescoHelper.LJIJJ(str3, null);
                AwemeSharePackage awemeSharePackage = new AwemeSharePackage(aweme, builder);
                Bundle extras = awemeSharePackage.getExtras();
                extras.putString("enter_from", str);
                extras.putString("page_type", String.valueOf(i));
                extras.putString("postscript_type", "share_live");
                extras.putString("enter_method", "long_press");
                extras.putString("content_type", "live");
                ImageModel cover = roomLIZ.getCover();
                if (cover != null) {
                    str4 = cover.mUri;
                } else {
                    str4 = null;
                }
                ImageModel cover2 = roomLIZ.getCover();
                if (cover2 != null) {
                    urls = cover2.getUrls();
                } else {
                    urls = null;
                }
                extras.putSerializable("video_cover", C2227308hI.LIZJ(str4, urls));
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    nickname = author2.getNickname();
                } else {
                    nickname = null;
                }
                extras.putString("author_name", nickname);
                User author3 = aweme.getAuthor();
                if (author3 != null) {
                    uid = author3.getUid();
                } else {
                    uid = null;
                }
                extras.putString("author_id", uid);
                extras.putString("app_name", context.getString(R.string.app_name));
                ImageModel cover3 = roomLIZ.getCover();
                if (cover3 != null && (urls2 = cover3.getUrls()) != null) {
                    str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2);
                } else {
                    str5 = null;
                }
                extras.putString("thumb_url", str5);
                User author4 = aweme.getAuthor();
                if (author4 != null) {
                    uid2 = author4.getUid();
                } else {
                    uid2 = null;
                }
                extras.putString("uid_for_share", uid2);
                User author5 = aweme.getAuthor();
                if (author5 != null) {
                    secUid = author5.getSecUid();
                } else {
                    secUid = null;
                }
                extras.putString("sec_user_id", secUid);
                extras.putLong("group_id", roomLIZ.getId());
                extras.putLong("item_id", roomLIZ.getId());
                Set<Integer> set = AwemeSharePackage.b;
                LIZIZ(extras, aweme);
                extras.putString("share_text", awemeSharePackage.getDescription());
                User author6 = aweme.getAuthor();
                if (author6 != null) {
                    uid3 = author6.getUid();
                } else {
                    uid3 = null;
                }
                extras.putString("live_id", String.valueOf(uid3));
                String title2 = roomLIZ.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                extras.putString("room_title", title2);
                String requestId = aweme.getRequestId();
                if (requestId == null) {
                    requestId = "";
                }
                extras.putString("request_id", requestId);
                String requestId2 = aweme.getRequestId();
                if (requestId2 != null) {
                    str6 = requestId2;
                }
                extras.putString("from_request_id", str6);
                User author7 = aweme.getAuthor();
                if (author7 != null) {
                    avatarThumb = author7.getAvatarThumb();
                }
                extras.putSerializable("thumb_for_share", avatarThumb);
                return awemeSharePackage;
            }
            return new AwemeSharePackage(aweme, new SharePackage.Builder());
        }

        public static AwemeSharePackage LJIIJJI(Aweme aweme, Context context, int i, String str, Bundle bundle) throws JSONException {
            String shareUrl;
            UrlModel cover;
            String uid;
            String str2;
            String uid2;
            String secUid;
            UrlModel originCover;
            List<String> urlList;
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("chapter");
            builder.LIZIZ = aweme.getAid();
            ShareInfo shareInfo = aweme.getShareInfo();
            if (shareInfo == null || (shareUrl = shareInfo.getShareUrl()) == null) {
                shareUrl = aweme.getShareUrl();
            }
            String strLIZ = C1280360jJX.LIZ(shareUrl);
            String str3 = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            builder.LJ = strLIZ;
            AwemeSharePackage awemeSharePackage = new AwemeSharePackage(aweme, builder);
            ShareDependService.LIZ.getClass();
            Video videoLIZIZ = C1081320e8V.LIZ().LIZIZ(context, aweme);
            Bundle extras = awemeSharePackage.getExtras();
            extras.putAll(bundle);
            extras.putString("enter_from", str);
            extras.putString("page_type", String.valueOf(i));
            extras.putString("enter_method", "chapter_share_to_message");
            extras.putString("content_type", C16EO.LJIIIIZZ(aweme));
            UrlModel avatarThumb = null;
            if (videoLIZIZ != null) {
                cover = videoLIZIZ.getCover();
                if (cover == null) {
                    cover = videoLIZIZ.getOriginCover();
                }
            } else {
                cover = null;
            }
            extras.putSerializable("video_cover", cover);
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            extras.putString("author_id", uid);
            extras.putString("app_name", context.getString(R.string.app_name));
            if (videoLIZIZ != null && (originCover = videoLIZIZ.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str2 = null;
            }
            extras.putString("thumb_url", str2);
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                uid2 = author2.getUid();
            } else {
                uid2 = null;
            }
            extras.putString("uid_for_share", uid2);
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                secUid = author3.getSecUid();
            } else {
                secUid = null;
            }
            extras.putString("sec_user_id", secUid);
            Set<Integer> set = AwemeSharePackage.b;
            LIZIZ(extras, aweme);
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            extras.putString("request_id", requestId);
            String requestId2 = aweme.getRequestId();
            if (requestId2 != null) {
                str3 = requestId2;
            }
            extras.putString("from_request_id", str3);
            User author4 = aweme.getAuthor();
            if (author4 != null) {
                avatarThumb = author4.getAvatarThumb();
            }
            extras.putSerializable("thumb_for_share", avatarThumb);
            return awemeSharePackage;
        }

        public static AwemeSharePackage LJIIJ(Context context, Aweme aweme, int i, String str, String str2) {
            boolean z;
            int iIntValue;
            UrlModel cover;
            Integer height;
            UrlModel cover2;
            Integer width;
            String uid;
            ImageUrlStruct imageUrlStruct;
            ImageUrlStruct imageUrlStruct2;
            List<String> list;
            Integer numValueOf;
            Integer numValueOf2;
            NowPostInfo nowPostInfo;
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("close_friend");
            String aid = aweme.getAid();
            String str3 = "";
            if (aid == null) {
                aid = "";
            }
            builder.LIZJ("aid", aid);
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            builder.LIZJ("user_id", authorUid);
            builder.LIZJ("enter_method", str2);
            builder.LIZJ("enter_from", str);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            builder.LIZJ("process_id", string);
            String secAuthorUid = aweme.getSecAuthorUid();
            if (secAuthorUid == null) {
                secAuthorUid = "";
            }
            builder.LIZJ("sec_user_id", secAuthorUid);
            AwemeSharePackage awemeSharePackage = new AwemeSharePackage(aweme, builder);
            if (!C21629519e6.LJIL(aweme) && !C21629519e6.LJIJ(aweme) && !C21629519e6.LJIJJ(aweme)) {
                z = false;
            } else {
                z = true;
            }
            AhaUtil.Companion.getClass();
            int iLIZ = C1865690yXc.LIZ(168.0f);
            String str4 = "upload";
            UrlModel cover3 = null;
            String str5 = null;
            if (z) {
                List<ImageUrlStruct> list2 = aweme.images;
                if (list2 != null) {
                    imageUrlStruct = list2.get(0);
                } else {
                    imageUrlStruct = null;
                }
                if (aweme.nowPostType != 1 || (nowPostInfo = aweme.nowPostInfo) == null || (imageUrlStruct2 = nowPostInfo.imageCompositeEnlargeFront) == null) {
                    imageUrlStruct2 = imageUrlStruct;
                }
                UrlModel urlModel = new UrlModel();
                if (imageUrlStruct2 != null) {
                    list = imageUrlStruct2.urlList;
                } else {
                    list = null;
                }
                urlModel.setUrlList(list);
                if (imageUrlStruct2 != null) {
                    str5 = imageUrlStruct2.uri;
                }
                urlModel.setUri(str5);
                if (imageUrlStruct2 != null) {
                    numValueOf = Integer.valueOf(imageUrlStruct2.height);
                } else {
                    numValueOf = Integer.valueOf(iLIZ);
                }
                urlModel.setHeight(numValueOf);
                if (imageUrlStruct2 != null) {
                    numValueOf2 = Integer.valueOf(imageUrlStruct2.width);
                } else {
                    numValueOf2 = Integer.valueOf(iLIZ);
                }
                urlModel.setWidth(numValueOf2);
                awemeSharePackage.getExtras().putInt("moment_aweme_type", 10800);
                awemeSharePackage.getExtras().putSerializable("close_friend_extra", new HashMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cf_item_type", String.valueOf(aweme.cfItemType)))));
                awemeSharePackage.getExtras().putSerializable("video_cover", urlModel);
                Bundle extras = awemeSharePackage.getExtras();
                Integer width2 = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                extras.putInt("aweme_width", width2.intValue());
                Bundle extras2 = awemeSharePackage.getExtras();
                Integer height2 = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                extras2.putInt("aweme_height", height2.intValue());
                awemeSharePackage.getExtras().putInt("now_post_type", aweme.nowPostType);
                Bundle extras3 = awemeSharePackage.getExtras();
                if (aweme.original != 0) {
                    str4 = "shoot";
                }
                extras3.putString("content_source", str4);
            } else {
                awemeSharePackage.getExtras().putInt("moment_aweme_type", 10801);
                awemeSharePackage.getExtras().putSerializable("close_friend_extra", new HashMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cf_item_type", String.valueOf(aweme.cfItemType)))));
                Bundle extras4 = awemeSharePackage.getExtras();
                Video video = aweme.getVideo();
                if (video != null) {
                    cover3 = video.getCover();
                }
                extras4.putSerializable("video_cover", cover3);
                Bundle extras5 = awemeSharePackage.getExtras();
                Video video2 = aweme.getVideo();
                if (video2 != null && (cover2 = video2.getCover()) != null && (width = cover2.getWidth()) != null) {
                    iIntValue = width.intValue();
                } else {
                    iIntValue = iLIZ;
                }
                extras5.putInt("aweme_width", iIntValue);
                Bundle extras6 = awemeSharePackage.getExtras();
                Video video3 = aweme.getVideo();
                if (video3 != null && (cover = video3.getCover()) != null && (height = cover.getHeight()) != null) {
                    iLIZ = height.intValue();
                }
                extras6.putInt("aweme_height", iLIZ);
                Bundle extras7 = awemeSharePackage.getExtras();
                if (aweme.original != 0) {
                    str4 = "shoot";
                }
                extras7.putString("content_source", str4);
            }
            awemeSharePackage.getExtras().putString("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(i, aweme)));
            awemeSharePackage.getExtras().putString("item_id_string", aweme.getAid());
            Bundle extras8 = awemeSharePackage.getExtras();
            User author = aweme.getAuthor();
            if (author != null && (uid = author.getUid()) != null) {
                str3 = uid;
            }
            extras8.putString("author_id", str3);
            awemeSharePackage.getExtras().putInt("aweme_type", aweme.getAwemeType());
            String strLJ = C1390260mAn.LJ(context, aweme);
            if (strLJ != null) {
                awemeSharePackage.getExtras().putString("im_share_notice_text", strLJ);
            }
            if (C16EO.LJJIL(str)) {
                awemeSharePackage.getExtras().putString("request_id", aweme.getRequestId());
            }
            return awemeSharePackage;
        }

        /* JADX WARN: Type inference failed for: r0v128, types: [T, kotlin.Unit] */
        @JvmStatic
        public static AwemeSharePackage LJFF(Aweme aweme, Context activity, int i, String enterFrom, String enterMethod, Bundle extras) {
            boolean z;
            String str;
            String str2;
            HashMap map;
            HashMap map2;
            HashMap<String, String> priceTrackerParam;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(extras, "extras");
            AwemeSharePackage awemeSharePackageLJIIIIZZ = LJIIIIZZ(aweme, activity, i, enterFrom, enterMethod, extras);
            Bundle extras2 = awemeSharePackageLJIIIIZZ.getExtras();
            for (Map.Entry<String, String> entry : C1027220cjF.LIZIZ().getCommerceEventParams(aweme).entrySet()) {
                extras2.putString(entry.getKey(), entry.getValue());
            }
            String string = extras.getString("video_source", "douyin");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            awemeSharePackageLJIIIIZZ.getExtras().putString(ExtraKey.videoSource.getValue(), string);
            awemeSharePackageLJIIIIZZ.getExtras().putInt(ExtraKey.pageType.getValue(), extras.getInt("page_type"));
            C1093580eSH.LIZIZ.LJFF().LIZJ();
            awemeSharePackageLJIIIIZZ.getExtras().putString(ExtraKey.forwardPageType.getValue(), "list");
            if (PrivacyPermissionService.LIZIZ.LIZ(aweme) && C10W6.LJIL(aweme.getAuthor())) {
                z = true;
            } else {
                z = false;
            }
            awemeSharePackageLJIIIIZZ.getExtras().putBoolean(ExtraKey.privateType.getValue(), z);
            String str3 = "";
            extras2.putString(ExtraKey.enterFrom.getValue(), extras.getString("event_type", ""));
            awemeSharePackageLJIIIIZZ.getExtras().putInt(ExtraKey.isLandscapeFirst.getValue(), extras.getInt("is_landscape_first", 0));
            extras2.putInt("screen_orientation", extras.getInt("screen_orientation", 0));
            extras2.putString("share_panel_type", extras.getString("share_panel_type", "type_common"));
            C1994307ko.b.getClass();
            String scene = C562730LvQ.LIZ(activity).getScene();
            if (scene == null) {
                scene = "";
            }
            extras2.putString(Scene.SCENE_SERVICE, scene);
            String previousPage = C562730LvQ.LIZ(activity).getPreviousPage();
            if (previousPage == null) {
                previousPage = "";
            }
            extras2.putString("fresh_previous_page", previousPage);
            String str4 = (String) extras.get("sort_method");
            if (str4 == null) {
                str4 = "";
            }
            extras2.putString("sort_method", str4);
            extras2.putString("process_id", UUID.randomUUID().toString());
            boolean zBooleanValue = aweme.isEcomVideo().booleanValue();
            String str5 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            extras2.putString("is_ecom_video", str);
            if (!aweme.isEcomLive().booleanValue()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            extras2.putString("is_ecom_live", str2);
            extras2.putString("ecom_json_str", aweme.getEcomJsonStr());
            extras2.putString("ecom_pitaya_json_str", AwemeRawAdExtensions.LIZ(aweme));
            SimplePromotion promotion = aweme.getPromotion();
            if ((promotion instanceof SimplePromotion) && promotion != null && (priceTrackerParam = promotion.getPriceTrackerParam()) != null) {
                JSONObject jSONObject = new JSONObject();
                Set<Map.Entry<String, String>> setEntrySet = priceTrackerParam.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                awemeSharePackageLJIIIIZZ.getExtras().putString("commerce_price_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            String strLIZLLL = C1027220cjF.LIZIZ().getShareService().LIZLLL(aweme, "click", extras.getString("event_type", ""));
            if (strLIZLLL != null) {
                extras2.putString("ecom_share_track_params", strLIZLLL);
            }
            extras2.putString("task_id", extras.getString("task_id"));
            extras2.putString("activity_name", extras.getString("activity_name"));
            extras2.putBoolean("key_share_im_relation_select_activity_need_callback", extras.getBoolean("key_share_im_relation_select_activity_need_callback"));
            extras2.putString("group_id", extras.getString("group_id"));
            extras2.putString("friend_digg_task_key", extras.getString("friend_digg_task_key"));
            extras2.putString("panel_type", extras.getString("panel_type"));
            C1GPY.LIZIZ.awemeTaskBundleMark(extras2, extras);
            C21630919eK.LIZIZ.awemeShareTaskBundleMark(extras2, extras);
            extras2.putBoolean("share_button_long_press", extras.getBoolean("share_button_long_press"));
            extras2.putString("profile_uid", extras.getString("profile_uid"));
            extras2.putString("profile_sec_uid", extras.getString("profile_sec_uid"));
            extras2.putInt("is_from_graphic_detail", extras.getInt("is_from_graphic_detail", 0));
            extras2.putBoolean("is_use_dark_mode_force", extras.getBoolean("is_use_dark_mode_force", false));
            extras2.putBoolean("use_new_style_landscape_share_panel", extras.getBoolean("use_new_style_landscape_share_panel", false));
            extras2.putString("is_landscape_status", extras.getString("is_landscape_status"));
            extras2.putString("is_landscape_first", String.valueOf(extras.getInt("is_landscape_first")));
            extras2.putString("is_fitscreen", extras.getString("is_fitscreen"));
            extras2.putBoolean("ban_all_channel", extras.getBoolean("ban_all_channel", false));
            extras2.putString("incentive_coin_task_id", (String) aweme.getOtherParam("incentive_coin_task_id"));
            Set<Integer> set = AwemeSharePackage.b;
            LJIILLIIL(aweme, extras2, enterFrom);
            if (!IMProxy.get().getExperimentService().LJJLJLI(aweme, enterFrom)) {
                str5 = "0";
            }
            extras2.putString("is_unread_share", str5);
            extras2.putString("is_boost_for_share", C411990Fys.LIZ(aweme));
            extras2.putInt("recommend_rank", extras.getInt("recommend_rank", -1));
            extras2.putString("rec_from_group_id", extras.getString("rec_from_group_id"));
            if (Intrinsics.areEqual(enterFrom, "recommend_page") || Intrinsics.areEqual(extras.getString("previous_page"), "homepage_mediumvideo")) {
                extras2.putString("previous_page", extras.getString("previous_page"));
            }
            if (extras.containsKey("pic_location")) {
                extras2.putInt("pic_location", extras.getInt("pic_location"));
            }
            if (((Boolean) ImFastShareClickToSharePanel.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(enterMethod, "click_share_to_friend")) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            if (Intrinsics.areEqual(extras.getString("from_page"), "related_video_page")) {
                Serializable serializable = extras.getSerializable(MiPushMessage.KEY_EXTRA);
                if ((serializable instanceof HashMap) && (map2 = (HashMap) serializable) != null) {
                    for (Map.Entry entry3 : map2.entrySet()) {
                        extras2.putString(entry3.getKey().toString(), entry3.getValue().toString());
                    }
                }
            }
            Serializable serializable2 = extras.getSerializable("share_icon_flip_params");
            if ((serializable2 instanceof HashMap) && (map = (HashMap) serializable2) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry4 : map.entrySet()) {
                    linkedHashMap.put(entry4.getKey().toString(), entry4.getValue().toString());
                }
                C1837340xnt.LIZJ(extras2, "share_icon_flip_params", linkedHashMap);
            }
            if (Intrinsics.areEqual(enterFrom, "listen_video")) {
                C1994307ko.b.getClass();
                String previousPage2 = C562730LvQ.LIZ(activity).getPreviousPage();
                if (previousPage2 == null) {
                    previousPage2 = "";
                }
                extras2.putString("previous_page", previousPage2);
                String previousMethod = C562730LvQ.LIZ(activity).getPreviousMethod();
                if (previousMethod != null) {
                    str3 = previousMethod;
                }
                extras2.putString("previous_method", str3);
            }
            extras2.putBoolean("is_jingxuan_content_management", extras.getBoolean("is_jingxuan_content_management", false));
            extras2.putInt("jx_content_valid_days", extras.getInt("jx_content_valid_days", 30));
            extras2.putString("page_name", extras.getString("page_name"));
            if (TextUtils.equals(extras.getString("page_name"), "ai_chat_original_page")) {
                extras2.putString("log_pb", extras.getString("log_pb"));
            }
            return awemeSharePackageLJIIIIZZ;
        }
    }

    static {
        new Companion();
        b = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1002, 2, 3});
    }

    public final void LIZLLL(C20673115oE c20673115oE) {
        if (this.a.getVideo() != null) {
            Video video = this.a.getVideo();
            Intrinsics.checkNotNull(video);
            if (video.getCover() != null) {
                Video video2 = this.a.getVideo();
                Intrinsics.checkNotNull(video2);
                UrlModel cover = video2.getCover();
                Intrinsics.checkNotNull(cover);
                c20673115oE.LIZ.putSerializable("video_cover", cover);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        String str;
        UrlModel cover;
        List<String> urlList;
        boolean z;
        String nickname;
        AbstractC20673315oG abstractC20673315oG;
        String nickname2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        String str2 = "";
        if (Intrinsics.areEqual(channel.key(), "toutiao")) {
            if (C21629519e6.LJJIJ(this.a)) {
                return new C20673215oF() { // from class: X.15o8
                };
            }
            String shareUrl = this.a.getShareInfo().getShareUrl();
            if (shareUrl == null) {
                shareUrl = "";
            }
            C20673115oE c20673115oE = new C20673115oE(shareUrl, null, null, this.a.getShareInfo().getShareTitle(), null, 22);
            LIZLLL(c20673115oE);
            User author = this.a.getAuthor();
            if (author == null || (nickname2 = author.getNickname()) == null) {
                nickname2 = "";
            }
            c20673115oE.LIZLLL("nick_name", nickname2);
            abstractC20673315oG = c20673115oE;
        } else if (Intrinsics.areEqual(channel.key(), "copy")) {
            String shareUrl2 = this.a.getShareInfo().getShareUrl();
            if (shareUrl2 == null) {
                shareUrl2 = "";
            }
            C20673115oE c20673115oE2 = new C20673115oE(shareUrl2, null, null, this.a.getShareInfo().getShareTitle(), this.a.getShareInfo().getShareDesc(), 6);
            LIZLLL(c20673115oE2);
            User author2 = this.a.getAuthor();
            if (author2 == null || (nickname = author2.getNickname()) == null) {
                nickname = "";
            }
            c20673115oE2.LIZLLL("nick_name", nickname);
            abstractC20673315oG = c20673115oE2;
        } else if (Intrinsics.areEqual(channel.key(), "lark")) {
            C1440650nU4 c1440650nU4 = new C1440650nU4(this.a.getShareInfo().getShareUrl());
            VideoShareCommandParams videoShareCommandParams = VideoShareCommandParams.INSTANCE;
            Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(getExtras().getString("ecom_share_track_params"), getItemType());
            videoShareCommandParams.getClass();
            C1094460eTh.LIZ(c1440650nU4, mapLIZ);
            String strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
            String string = getExtras().getString("ecom_share_track_params", "");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(string, "aweme", "lark", "lark", null, null);
            }
            String strLIZ = UrlShorter.LIZ(strLJ, VideoShareLinkParams.INSTANCE.LJIIJ(this));
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            ClipData clipDataNewPlainText = ClipData.newPlainText("UrlShorter", strLIZ);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, null, 6);
            AbstractC20673315oG c20673115oE3 = new C20673115oE(strLIZ, null, null, null, null, 30);
            String string2 = getExtras().getString("ecom_share_track_params");
            abstractC20673315oG = c20673115oE3;
            if (string2 != null) {
                c20673115oE3.LIZLLL("ecom_share_track_params", string2);
                abstractC20673315oG = c20673115oE3;
            }
        } else if (C207487161a.LIZIZ(channel, CommandServiceImpl.LIZJ().LIZIZ(this.a))) {
            AbstractC20673315oG c20673115oE4 = new C20673115oE(getUrl(), null, null, getTitle(), getDescription(), 6);
            Video video = this.a.getVideo();
            if (video == null || (cover = video.getCover()) == null || (urlList = cover.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                str = "";
            }
            c20673115oE4.LIZLLL("thumb_url_for_share", str);
            abstractC20673315oG = c20673115oE4;
        } else {
            abstractC20673315oG = new C20673215oF() { // from class: X.15o8
            };
        }
        Bundle bundle = getExtras();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        abstractC20673315oG.LIZ.putAll(bundle);
        abstractC20673315oG.LIZ.putSerializable("share_info", this.a.getShareInfo());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://aweme/detail/");
        sb.append(this.a.getAid());
        abstractC20673315oG.LIZLLL("uri", StringBuilderCache.release(sb));
        abstractC20673315oG.LIZ.putInt("scheme_type", CommandServiceImpl.LIZJ().LIZIZ(this.a));
        String aid = this.a.getAid();
        if (aid != null) {
            str2 = aid;
        }
        abstractC20673315oG.LIZLLL("object_id", str2);
        return abstractC20673315oG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeSharePackage(Aweme aweme, SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage, X.C14NO
    public final boolean intercept(final InterfaceC1094210eTI channel, final Context context) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (super.intercept(channel, context)) {
            return true;
        }
        if (!C21629519e6.LJJIJ(this.a)) {
            return false;
        }
        String strKey = channel.key();
        int iHashCode = strKey.hashCode();
        if (iHashCode != -929929834) {
            if (iHashCode != -791575966) {
                if (iHashCode != 3616) {
                    if (iHashCode != 113011944 || !strKey.equals("weibo")) {
                        return false;
                    }
                } else if (!strKey.equals("qq")) {
                    return false;
                }
            } else if (!strKey.equals("weixin")) {
                return false;
            }
        } else if (!strKey.equals("weixin_moments")) {
            return false;
        }
        C20724315wU c20724315wU = new C20724315wU(C1280360jJX.LIZIZ(context));
        c20724315wU.LJIILIIL = new InterfaceC20672715oA() { // from class: X.15o7
            @Override // X.InterfaceC20672715oA
            public final void LIZ(Uri uri) {
                InterfaceC1094210eTI interfaceC1094210eTI = channel;
                Intrinsics.checkNotNull(uri);
                interfaceC1094210eTI.LJIILIIL(new C20693015rR(uri, UGFileUtilsKt.mediaUriToPath(uri)), context);
            }
        };
        c20724315wU.LIZLLL(this.a, true);
        return true;
    }
}
