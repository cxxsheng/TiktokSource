package kotlin.jvm.internal;

import O.O;
import X.C0L8H;
import X.C0LCW;
import X.C0LDZ;
import X.C0LEE;
import X.C0LF9;
import X.C530360KkJ;
import X.C543690LDw;
import X.C543710LDy;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.ugc.aweme.EditorInstancesShowType;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS3S0220000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0220000_12 aLambdaS3S0220000_12, Object obj) {
        C543710LDy c543710LDy;
        C543690LDw c543690LDw;
        C0LCW multiImageConfig;
        List<String> listLIZIZ;
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        List<C0LF9> listLJ = ((ShareDataWrapService) aLambdaS3S0220000_12.l1).LIZIZ.LJ();
        ShareDataWrapService shareDataWrapService = (ShareDataWrapService) aLambdaS3S0220000_12.l1;
        boolean z = aLambdaS3S0220000_12.z3;
        boolean z2 = false;
        int i = 0;
        for (Object obj2 : listLJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            infiniEditor.instance(new ALambdaS2S0211000_12(shareDataWrapService, i, z, (C0LF9) obj2, 1));
            i = i2;
        }
        infiniEditor.music(new ALambdaS41S0210000_12((ShareDataWrapService) aLambdaS3S0220000_12.l1, aLambdaS3S0220000_12.z2, (BaseShareContext) aLambdaS3S0220000_12.l0, 9));
        ShareDataWrapService wrap = (ShareDataWrapService) aLambdaS3S0220000_12.l1;
        boolean z3 = aLambdaS3S0220000_12.z3;
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        if ((!z3 || ((multiImageConfig = C0LEE.LIZJ().getMultiImageConfig()) != null && (listLIZIZ = multiImageConfig.LIZIZ()) != null && listLIZIZ.contains("quick_flash"))) && (c543710LDy = wrap.LIZIZ.LJJJI) != null && (c543690LDw = c543710LDy.LJ) != null && InfiniShareHelperKt.LJFF(c543690LDw)) {
            infiniEditor.globalStickers(new ALambdaS896S0100000_12(c543690LDw, 623));
        }
        if (aLambdaS3S0220000_12.z2 && !((Boolean) ((ShareDataWrapService) aLambdaS3S0220000_12.l1).LIZIZ.LJIILL.getValue()).booleanValue()) {
            infiniEditor.setShowType(EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO);
        }
        C0LDZ c0ldz = ((ShareDataWrapService) aLambdaS3S0220000_12.l1).LIZIZ.LJJJLL;
        if (c0ldz != null && IMExtensionsKt.isNonNullOrEmpty(c0ldz.LIZ)) {
            infiniEditor.effect(new ALambdaS896S0100000_12(c0ldz, 619));
        }
        if (C0LEE.LIZJ().getSupportLivePhoto() == 1) {
            z2 = true;
        }
        infiniEditor.setSupportLivePhoto(z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0220000_12 aLambdaS3S0220000_12, Object obj) {
        String creationId;
        String shootWay;
        String shootWay2;
        String str;
        Map<String, String> passThrough;
        int i;
        String str2;
        Map<String, String> publishTrackJson;
        Map<String, String> coreTrackParams;
        Map map;
        String str3;
        String creationId2;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        Boolean asStory = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getAsStory();
        if (asStory == null) {
            asStory = Boolean.TRUE;
        }
        bizData.setStory(asStory);
        BizData bizdata = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getBizdata();
        String str4 = null;
        if (bizdata != null) {
            creationId = bizdata.getCreationId();
        } else {
            creationId = null;
        }
        if (!TextUtils.isEmpty(creationId)) {
            BizData bizdata2 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getBizdata();
            if (bizdata2 != null) {
                creationId2 = bizdata2.getCreationId();
            } else {
                creationId2 = null;
            }
            Intrinsics.checkNotNull(creationId2);
            bizData.setCreationId(creationId2);
        }
        String str5 = "";
        if (Intrinsics.areEqual(((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getEnterFrom(), "flashback")) {
            bizData.setContentSource("upload");
            bizData.setContentType("share");
            bizData.setShootWay("self_share");
            bizData.setEnterFrom("flashback");
        } else {
            bizData.setContentType("share");
            if (aLambdaS3S0220000_12.z2) {
                shootWay2 = "share_button_long_press";
            } else {
                BizData bizdata3 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getBizdata();
                if (bizdata3 != null) {
                    shootWay = bizdata3.getShootWay();
                } else {
                    shootWay = null;
                }
                if (TextUtils.isEmpty(shootWay)) {
                    shootWay2 = "others_share";
                } else {
                    BizData bizdata4 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getBizdata();
                    if (bizdata4 != null) {
                        shootWay2 = bizdata4.getShootWay();
                    } else {
                        shootWay2 = null;
                    }
                    Intrinsics.checkNotNull(shootWay2);
                }
            }
            bizData.setShootWay(shootWay2);
            String enterFrom = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            bizData.setEnterFrom(enterFrom);
            String shootEnterFrom = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getShootEnterFrom();
            if (shootEnterFrom == null) {
                shootEnterFrom = "";
            }
            bizData.setShootEnterFrom(shootEnterFrom);
            Map<String, String> extraInfo = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getExtraInfo();
            if (extraInfo != null) {
                str = extraInfo.get("authorUid");
            } else {
                str = null;
            }
            bizData.setOwnVideo(Boolean.valueOf(Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS3S0220000_12.l0;
            if (!TextUtils.isEmpty(shareVideoToStoryModel.getUnmodifiablePublishParams())) {
                String unmodifiablePublishParams = shareVideoToStoryModel.getUnmodifiablePublishParams();
                Intrinsics.checkNotNull(unmodifiablePublishParams);
                linkedHashMap.put("vs_extra", unmodifiablePublishParams);
            }
            BizData bizdata5 = shareVideoToStoryModel.getBizdata();
            if (bizdata5 != null && (passThrough = bizdata5.getPassThrough()) != null) {
                String str6 = passThrough.get("is_share_from_share");
                String str7 = "0";
                if (str6 == null) {
                    str6 = "0";
                }
                linkedHashMap.put("is_share_from_share", str6);
                String str8 = passThrough.get("is_from_slide");
                if (str8 != null) {
                    str7 = str8;
                }
                linkedHashMap.put("is_from_slide", str7);
            }
            bizData.setPassThrough(linkedHashMap);
        }
        if (aLambdaS3S0220000_12.z3) {
            str4 = "music";
        }
        bizData.setGroupType(str4);
        bizData.setStorySourceType(Integer.valueOf(((C0L8H) aLambdaS3S0220000_12.l1).LJ));
        Map<String, String> extraInfo2 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getExtraInfo();
        int length = 0;
        if (extraInfo2 != null && (str3 = extraInfo2.get("open_platform_client_key")) != null && !StringsKt__StringsKt.isBlank(str3)) {
            i = 29;
        } else if (((C0L8H) aLambdaS3S0220000_12.l1).LJIIIZ) {
            i = 9;
        } else {
            i = 10;
        }
        bizData.setCategoryDa(Integer.valueOf(i));
        bizData.setSocialExpress(7);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String unmodifiablePublishParams2 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getUnmodifiablePublishParams();
        if (unmodifiablePublishParams2 != null) {
            ShareVideoToStoryModel shareVideoToStoryModel2 = (ShareVideoToStoryModel) aLambdaS3S0220000_12.l0;
            try {
                for (Object obj2 : JsonExtKt.toList(new JSONArray(new JSONObject(unmodifiablePublishParams2).get("related_review_content").toString()))) {
                    if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                        linkedHashMap2.put(Integer.valueOf(Integer.parseInt(String.valueOf(map.get("biz")))), String.valueOf(map.get(MiPushMessage.KEY_CONTENT)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.AwemeShareVideoComposerKt$getAwemeShareViewComposerNew$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C530360KkJ.LIZIZ, O.C("related_review_content parse error: ", shareVideoToStoryModel2.getUnmodifiablePublishParams()));
            }
        }
        bizData.setMusicSelectedFrom("others_share");
        if (!linkedHashMap2.containsKey(5)) {
            String relatedReviewContent = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getRelatedReviewContent();
            if (relatedReviewContent == null) {
                relatedReviewContent = "";
            }
            linkedHashMap2.put(5, relatedReviewContent);
        }
        bizData.setRelatedReviewContents(linkedHashMap2);
        if (Intrinsics.areEqual(ProfileManager.VERSION, ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getShareFromType())) {
            bizData.setShareFrom(((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getShareFromKey());
        } else if ("10".equals(((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getShareFromType()) || "10".equals(((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getShareFromType())) {
            Map<String, String> extraInfo3 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getExtraInfo();
            if (extraInfo3 != null && (str2 = extraInfo3.get("origin_item_id")) != null) {
                str5 = str2;
            }
            bizData.setShareFrom(str5);
        }
        Activity activity = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getActivity();
        if (activity != null) {
            Activity activity2 = new Activity(null, null, null, null);
            activity2.setActivityVideoType(activity.getActivityVideoType());
            activity2.setActivityMobJson(activity.getActivityMobJson());
            activity2.setActivityExtraJson(activity.getActivityExtraJson());
            activity2.setActivityFeedJson(activity.getActivityFeedJson());
            bizData.setActivity(activity2);
        }
        BizData bizdata6 = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getBizdata();
        if (bizdata6 == null) {
            bizdata6 = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        bizData.setExternalBizData(bizdata6);
        BizData externalBizData = bizData.getExternalBizData();
        if (externalBizData != null && (coreTrackParams = externalBizData.getCoreTrackParams()) != null) {
            coreTrackParams.put("is_from_share", ProfileManager.VERSION);
            coreTrackParams.put("share_to_story_type", UGCMonitor.TYPE_VIDEO);
        }
        BizData externalBizData2 = bizData.getExternalBizData();
        if (externalBizData2 != null && (publishTrackJson = externalBizData2.getPublishTrackJson()) != null) {
            String publishTitle = ((ShareVideoToStoryModel) aLambdaS3S0220000_12.l0).getPublishTitle();
            if (publishTitle != null) {
                length = publishTitle.length();
            }
            publishTrackJson.put("caption_text_num", String.valueOf(length));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0220000_12(ShareVideoToStoryModel shareVideoToStoryModel, boolean z, boolean z2, C0L8H c0l8h, int i) {
        super(1);
        this.$t = i;
        this.l0 = shareVideoToStoryModel;
        this.z2 = z;
        this.z3 = z2;
        this.l1 = c0l8h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0220000_12(ShareDataWrapService shareDataWrapService, boolean z, boolean z2, BaseShareContext baseShareContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareDataWrapService;
        this.z3 = z;
        this.z2 = z2;
        this.l0 = baseShareContext;
    }
}
