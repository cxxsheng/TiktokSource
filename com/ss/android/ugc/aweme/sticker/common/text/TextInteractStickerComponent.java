package com.ss.android.ugc.aweme.sticker.common.text;

import X.AbstractC1666920tN1;
import X.AbstractC946720adP;
import X.InterfaceC1665500tKj;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS16S1200000_4;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.HotspotInfoStruct;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class TextInteractStickerComponent extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final boolean LIZJ() {
        String str;
        InteractStickerStruct interactStickerStruct;
        if (ABManager.getInstance().getBooleanValue(true, "text_sticker_black_market_experiment", 31744, false)) {
            try {
                InteractStickerStruct interactStickerStruct2 = this.LIZ;
                if (interactStickerStruct2 == null || (str = interactStickerStruct2.extra) == null) {
                    str = "";
                }
                if (StringExtKt.isNotNullOrEmpty(JSONObjectProtectorUtils.getString(new JSONObject(str), "is_black_market"))) {
                    LJ("new");
                    return false;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.tex.TextInteractStickerComponent", "isDataValid", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "text_sticker_black_market_old_aweme_experiment", 31744, false) && (interactStickerStruct = this.LIZ) != null) {
            StickerUtils.INSTANCE.getClass();
            NormalTrackTimeStamp normalTrackTimeStampLJI = StickerUtils.LJI(interactStickerStruct);
            if (normalTrackTimeStampLJI != null && (normalTrackTimeStampLJI.getWidth() > ABManager.getInstance().getFloatValue(true, "text_sticker_black_market_min_width_feed", 31744, 1.2f) || normalTrackTimeStampLJI.getHeight() > ABManager.getInstance().getFloatValue(true, "text_sticker_black_market_min_height_feed", 31744, 0.8f))) {
                LJ("old");
                return false;
            }
        }
        return true;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1666920tN1 abstractC1666920tN1 = new AbstractC1666920tN1(context) { // from class: X.0tNA
            public TextBottomSheetDialogFragment n;

            @Override // X.AbstractC1666920tN1
            public final void LIZJ() {
            }

            @Override // X.AbstractC1666920tN1
            public final void LJ() {
            }

            @Override // X.AbstractC1666920tN1
            public String getBubbleTitle() {
                String string = getContext().getString(R.string.__res_0x7f1116a6);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // X.AbstractC1666920tN1
            public final View LIZ() {
                TextInteractionStickerStruct textInteractionStickerStruct;
                boolean z;
                boolean z2;
                UrlModel avatarThumb;
                String username;
                List<TextInteractionStickerStruct> textInteraction;
                InteractStickerStruct data = getData();
                if (data != null && (textInteraction = data.getTextInteraction()) != null) {
                    textInteractionStickerStruct = textInteraction.get(0);
                } else {
                    textInteractionStickerStruct = null;
                }
                LinearLayout linearLayout = new LinearLayout(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-2, -2));
                linearLayout.setOrientation(0);
                if (textInteractionStickerStruct != null && textInteractionStickerStruct.type == 1) {
                    z = true;
                } else {
                    z = false;
                }
                String string = "";
                if (z) {
                    CircleImageView circleImageView = new CircleImageView(linearLayout.getContext());
                    Context context2 = circleImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iDip2Px = (int) UIUtils.dip2Px(context2, 24.0f);
                    Context context3 = circleImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDip2Px, (int) UIUtils.dip2Px(context3, 24.0f));
                    Context context4 = circleImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    layoutParams.rightMargin = (int) UIUtils.dip2Px(context4, 4.0f);
                    Context context5 = circleImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    layoutParams.setMarginEnd((int) UIUtils.dip2Px(context5, 4.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, layoutParams);
                    circleImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f084242);
                    MentionStruct mentionStruct = textInteractionStickerStruct.mentionInfo;
                    if (mentionStruct != null) {
                        avatarThumb = mentionStruct.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                    FrescoHelper.LJIIJJI(avatarThumb, circleImageView);
                    linearLayout.addView(circleImageView);
                    DmtTextView dmtTextView = new DmtTextView(linearLayout.getContext());
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.__res_0x7f060095));
                    dmtTextView.setTextSize(13.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
                    dmtTextView.setMaxLines(1);
                    dmtTextView.setGravity(16);
                    MentionStruct mentionStruct2 = textInteractionStickerStruct.mentionInfo;
                    if (mentionStruct2 != null && (username = mentionStruct2.getUsername()) != null) {
                        string = username;
                    }
                    dmtTextView.setText(string);
                    dmtTextView.getPaint().setFakeBoldText(true);
                    linearLayout.addView(dmtTextView);
                } else if (textInteractionStickerStruct != null) {
                    if (textInteractionStickerStruct.type == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 || (textInteractionStickerStruct != null && textInteractionStickerStruct.type == 3)) {
                        DmtTextView dmtTextView2 = new DmtTextView(linearLayout.getContext());
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView2.getContext().getResources(), R.color.__res_0x7f060095));
                        dmtTextView2.setTextSize(13.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, new LinearLayout.LayoutParams(-2, -2));
                        dmtTextView2.setMaxLines(1);
                        dmtTextView2.setGravity(16);
                        int i = textInteractionStickerStruct.type;
                        if (i != 2) {
                            if (i == 3) {
                                string = dmtTextView2.getContext().getString(R.string.__res_0x7f113911);
                            }
                        } else {
                            string = dmtTextView2.getContext().getString(R.string.__res_0x7f113910);
                        }
                        dmtTextView2.setText(string);
                        dmtTextView2.getPaint().setFakeBoldText(true);
                        linearLayout.addView(dmtTextView2);
                    }
                }
                AutoRTLImageView autoRTLImageView = new AutoRTLImageView(linearLayout.getContext(), null);
                autoRTLImageView.setImageResource(R.drawable.__res_0x7f084dfd);
                linearLayout.addView(autoRTLImageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 4044));
                return linearLayout;
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZIZ() {
                final TextInteractionStickerStruct textInteractionStickerStruct;
                boolean z;
                boolean z2;
                HotspotInfoStruct hotspotInfoStruct;
                String str;
                String str2;
                String videoId;
                Integer numValueOf;
                Video video;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                String str3;
                String str4;
                String str5;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                C1665280tKN c1665280tKN5;
                C1665280tKN c1665280tKN6;
                C1665280tKN c1665280tKN7;
                String str6;
                String str7;
                String str8;
                String str9;
                MentionStruct mentionInfo;
                C1665280tKN c1665280tKN8;
                C1665280tKN c1665280tKN9;
                C1665280tKN c1665280tKN10;
                C1665280tKN c1665280tKN11;
                List<TextInteractionStickerStruct> textInteraction;
                InteractStickerStruct data = getData();
                Integer num = null;
                userId = null;
                String userId = null;
                strLJJIIJZLJL = null;
                String strLJJIIJZLJL = null;
                str = null;
                String str10 = null;
                if (data != null && (textInteraction = data.getTextInteraction()) != null) {
                    textInteractionStickerStruct = textInteraction.get(0);
                } else {
                    textInteractionStickerStruct = null;
                }
                if (textInteractionStickerStruct != null && textInteractionStickerStruct.type == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0tMr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MentionStruct mentionStruct = textInteractionStickerStruct.mentionInfo;
                            if (mentionStruct != null) {
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
                                smartRouteBuildRoute.withParam("uid", mentionStruct.getUserId());
                                smartRouteBuildRoute.withParam("sec_user_id", mentionStruct.getSecUid());
                                smartRouteBuildRoute.open();
                            }
                        }
                    }, 300L);
                    MentionStruct mentionStruct = textInteractionStickerStruct.mentionInfo;
                    if (mentionStruct != null) {
                        mentionStruct.getUserId();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "at_prop");
                    InteractStickerParams interactStickerParams = getInteractStickerParams();
                    if (interactStickerParams != null && (c1665280tKN11 = interactStickerParams.LJIJI) != null) {
                        str6 = c1665280tKN11.LIZ;
                    } else {
                        str6 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str6);
                    InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                    if (interactStickerParams2 != null && (c1665280tKN10 = interactStickerParams2.LJIJI) != null) {
                        str7 = c1665280tKN10.LIZIZ;
                    } else {
                        str7 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str7);
                    InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                    if (interactStickerParams3 != null && (c1665280tKN9 = interactStickerParams3.LJIJI) != null) {
                        str8 = c1665280tKN9.LIZJ;
                    } else {
                        str8 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", str8);
                    InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                    if (interactStickerParams4 != null && (c1665280tKN8 = interactStickerParams4.LJIJI) != null) {
                        str9 = c1665280tKN8.LIZLLL;
                    } else {
                        str9 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("log_pb", str9);
                    InteractStickerStruct data2 = getData();
                    if (data2 != null && (mentionInfo = data2.getMentionInfo()) != null) {
                        userId = mentionInfo.getUserId();
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", userId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "mobEnterPersonalDetail", "(Ljava/lang/String;)V", "0");
                    return;
                }
                if (textInteractionStickerStruct == null) {
                    return;
                }
                if (textInteractionStickerStruct.type == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    final HashtagStruct hashtagStruct = textInteractionStickerStruct.hashtagInfo;
                    if (hashtagStruct == null) {
                        return;
                    }
                    boolean zIsCommerce = hashtagStruct.isCommerce();
                    String str11 = ProfileManager.VERSION;
                    if (!zIsCommerce && C148100ai.LIZ) {
                        Aweme aweme = getAweme();
                        if (aweme == null) {
                            return;
                        }
                        InteractStickerParams interactStickerParams5 = getInteractStickerParams();
                        if (interactStickerParams5 != null && (c1665280tKN7 = interactStickerParams5.LJIJI) != null) {
                            strLJJIIJZLJL = c1665280tKN7.LIZ;
                        }
                        if (Intrinsics.areEqual(strLJJIIJZLJL, "homepage_fresh")) {
                            strLJJIIJZLJL = C2401111IsM.LIZIZ.LJJIIJZLJL();
                        }
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("search_enter_from", strLJJIIJZLJL);
                        pairArr[1] = TuplesKt.to("search_enter_method", "video_title_challenge");
                        String aid = aweme.getAid();
                        String str12 = "";
                        if (aid == null) {
                            aid = "";
                        }
                        pairArr[2] = TuplesKt.to("search_group_id", aid);
                        pairArr[3] = TuplesKt.to("search_author_id", aweme.getAuthorUid());
                        String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(pairArr));
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//search");
                        smartRouteBuildRoute.withParam("keyword", hashtagStruct.getHashtagName());
                        smartRouteBuildRoute.withParam("enter_from", strLJJIIJZLJL);
                        smartRouteBuildRoute.withParam("search_from", "video_title_challenge");
                        smartRouteBuildRoute.withParam("tab_status", 1);
                        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            str12 = aid2;
                        }
                        smartRouteBuildRoute.withParam("group_id", str12);
                        smartRouteBuildRoute.withParam("author_id", aweme.getAuthorUid());
                        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                        smartRouteBuildRoute.withParam("entrance_log", json);
                        smartRouteBuildRoute.withParam("is_challenge_hashtag", true);
                        smartRouteBuildRoute.open();
                        Task.callInBackground(new ACallableS16S1200000_4(hashtagStruct, aweme, strLJJIIJZLJL, 3));
                        return;
                    }
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0tNK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str13;
                            String str14;
                            C1665280tKN c1665280tKN12;
                            if (hashtagStruct.isCommerce()) {
                                CommerceChallengeServiceImpl.LJJ().LJIL(hashtagStruct.getHashtagName());
                            }
                            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(getContext(), "//challenge/detail");
                            smartRouteBuildRoute2.withParam("id", hashtagStruct.getHashtagName());
                            InteractStickerParams interactStickerParams6 = getInteractStickerParams();
                            if (interactStickerParams6 != null && (c1665280tKN12 = interactStickerParams6.LJIJI) != null) {
                                str13 = c1665280tKN12.LIZ;
                            } else {
                                str13 = null;
                            }
                            smartRouteBuildRoute2.withParam("extra_challenge_from", str13);
                            smartRouteBuildRoute2.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                            if (hashtagStruct.isCommerce()) {
                                str14 = ProfileManager.VERSION;
                            } else {
                                str14 = "0";
                            }
                            smartRouteBuildRoute2.withParam("is_commerce", str14);
                            smartRouteBuildRoute2.withParam("extra_challenge_is_hashtag", true);
                            smartRouteBuildRoute2.open(0);
                        }
                    }, 300L);
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_method", "tag_text");
                    InteractStickerParams interactStickerParams6 = getInteractStickerParams();
                    if (interactStickerParams6 != null && (c1665280tKN6 = interactStickerParams6.LJIJI) != null) {
                        str3 = c1665280tKN6.LIZ;
                    } else {
                        str3 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("enter_from", str3);
                    InteractStickerParams interactStickerParams7 = getInteractStickerParams();
                    if (interactStickerParams7 != null && (c1665280tKN5 = interactStickerParams7.LJIJI) != null) {
                        str4 = c1665280tKN5.LIZIZ;
                    } else {
                        str4 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("author_id", str4);
                    InteractStickerParams interactStickerParams8 = getInteractStickerParams();
                    if (interactStickerParams8 != null && (c1665280tKN4 = interactStickerParams8.LJIJI) != null) {
                        str5 = c1665280tKN4.LIZJ;
                    } else {
                        str5 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("group_id", str5);
                    InteractStickerParams interactStickerParams9 = getInteractStickerParams();
                    if (interactStickerParams9 != null && (c1665280tKN3 = interactStickerParams9.LJIJI) != null) {
                        str10 = c1665280tKN3.LIZLLL;
                    }
                    eventMapBuilderNewBuilder2.appendParam("log_pb", str10);
                    InteractStickerStruct data3 = getData();
                    if (data3 == null || data3.getType() != 12) {
                        str11 = "0";
                    }
                    eventMapBuilderNewBuilder2.appendParam("is_nearby_tag", str11);
                    eventMapBuilderNewBuilder2.appendParam("tag_id", hashtagStruct.getHashtagId());
                    eventMapBuilderNewBuilder2.appendParam("tag_name", hashtagStruct.getHashtagName());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "mobEnterHashtagDetail", "(Lcom/ss/android/ugc/aweme/sticker/data/HashtagStruct;)V", "0");
                    return;
                }
                if (textInteractionStickerStruct == null || textInteractionStickerStruct.type != 3 || (hotspotInfoStruct = textInteractionStickerStruct.hotspotInfo) == null) {
                    return;
                }
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(getContext(), "//hotspot/detail");
                smartRouteBuildRoute2.withParam("sentence_id", hotspotInfoStruct.hotspotId);
                smartRouteBuildRoute2.withParam("sentence", hotspotInfoStruct.hotspotText);
                smartRouteBuildRoute2.withParam("enter_method", "trending_topic_fire");
                InteractStickerParams interactStickerParams10 = getInteractStickerParams();
                if (interactStickerParams10 != null && (c1665280tKN2 = interactStickerParams10.LJIJI) != null) {
                    str = c1665280tKN2.LIZ;
                } else {
                    str = null;
                }
                smartRouteBuildRoute2.withParam("previous_page", str);
                smartRouteBuildRoute2.open();
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                InteractStickerParams interactStickerParams11 = getInteractStickerParams();
                if (interactStickerParams11 != null && (c1665280tKN = interactStickerParams11.LJIJI) != null) {
                    str2 = c1665280tKN.LIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder3.appendParam("enter_from", str2);
                Aweme aweme2 = getAweme();
                if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                    videoId = video.getVideoId();
                } else {
                    videoId = null;
                }
                eventMapBuilderNewBuilder3.appendParam("group_id", videoId);
                Aweme aweme3 = getAweme();
                if (aweme3 != null) {
                    numValueOf = Integer.valueOf(aweme3.getAwemeType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder3.appendParam("aweme_type", numValueOf);
                Aweme aweme4 = getAweme();
                if (aweme4 != null) {
                    num = aweme4.isTextMode;
                }
                eventMapBuilderNewBuilder3.appendParam("is_text", num);
                eventMapBuilderNewBuilder3.appendParam("trending_topic", hotspotInfoStruct.hotspotText);
                eventMapBuilderNewBuilder3.appendParam("action_type", "click");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_fire", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "handleBubbleClick", "()V", "0");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1666920tN1, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.tex.TextInteractStickerView", "com_ss_android_ugc_aweme_sticker_common_text_TextInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.AbstractC1666920tN1
            public final void LJFF(MotionEvent motionEvent) {
                List<TextInteractionStickerStruct> textInteraction;
                List<TextInteractionStickerStruct> textInteraction2;
                String str;
                String str2;
                String str3;
                String str4;
                int i;
                int i2;
                List<TextInteractionStickerStruct> textInteraction3;
                List<TextInteractionStickerStruct> textInteraction4;
                List<TextInteractionStickerStruct> textInteraction5;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                List<TextInteractionStickerStruct> textInteraction6;
                if (motionEvent == null) {
                    return;
                }
                InteractStickerStruct data = getData();
                List<TextInteractionStickerStruct> textInteraction7 = null;
                if (data != null && data.getTextInteraction() != null) {
                    InteractStickerStruct data2 = getData();
                    if ((data2 != null && (textInteraction6 = data2.getTextInteraction()) != null && textInteraction6.isEmpty()) || getSceneType() == InteractSceneType.VIEW) {
                        return;
                    }
                    InteractStickerStruct data3 = getData();
                    if (data3 != null && (textInteraction = data3.getTextInteraction()) != null && textInteraction.size() > 1) {
                        InteractStickerStruct data4 = getData();
                        if (data4 != null) {
                            textInteraction2 = data4.getTextInteraction();
                        } else {
                            textInteraction2 = null;
                        }
                        if (C410370FwG.LIZ(textInteraction2)) {
                            return;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_method", "text");
                        InteractStickerParams interactStickerParams = getInteractStickerParams();
                        if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
                            str = c1665280tKN4.LIZ;
                        } else {
                            str = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                        if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
                            str2 = c1665280tKN3.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", str2);
                        InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                        if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
                            str3 = c1665280tKN2.LIZJ;
                        } else {
                            str3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", str3);
                        InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                        if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
                            str4 = c1665280tKN.LIZLLL;
                        } else {
                            str4 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("log_pb", str4);
                        InteractStickerStruct data5 = getData();
                        if (data5 == null || (textInteraction5 = data5.getTextInteraction()) == null || ((textInteraction5 instanceof Collection) && textInteraction5.isEmpty())) {
                            i = 0;
                        } else {
                            Iterator<T> it = textInteraction5.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                it.next();
                                InteractStickerStruct data6 = getData();
                                if (data6 != null && data6.getType() == 1 && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("at_cnt", i);
                        InteractStickerStruct data7 = getData();
                        if (data7 == null || (textInteraction4 = data7.getTextInteraction()) == null || ((textInteraction4 instanceof Collection) && textInteraction4.isEmpty())) {
                            i2 = 0;
                        } else {
                            Iterator<T> it2 = textInteraction4.iterator();
                            i2 = 0;
                            while (it2.hasNext()) {
                                it2.next();
                                InteractStickerStruct data8 = getData();
                                if (data8 != null && data8.getType() == 2 && (i2 = i2 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("tag_cnt", i2);
                        InteractStickerStruct data9 = getData();
                        if (data9 != null && (textInteraction3 = data9.getTextInteraction()) != null) {
                            Iterator<T> it3 = textInteraction3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Object next = it3.next();
                                if (((TextInteractionStickerStruct) next).type == 3) {
                                    if (next != null) {
                                        eventMapBuilderNewBuilder.appendParam("has_trending_topic_fire", 1);
                                    }
                                }
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("hashtag_at_sticker_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerView", "mobInteractTextStickerClicked", "()V", "0");
                        if (this.n == null) {
                            C1667890tOa c1667890tOa = TextBottomSheetDialogFragment.Companion;
                            InteractStickerStruct data10 = getData();
                            if (data10 != null) {
                                textInteraction7 = data10.getTextInteraction();
                            }
                            Intrinsics.checkNotNull(textInteraction7);
                            ArrayList arrayList = new ArrayList(textInteraction7);
                            InteractStickerParams interactStickerParams5 = getInteractStickerParams();
                            c1667890tOa.getClass();
                            this.n = C1667890tOa.LIZ(arrayList, interactStickerParams5);
                        }
                        Context context2 = getContext();
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        ((FragmentActivity) context2).getSupportFragmentManager().executePendingTransactions();
                        TextBottomSheetDialogFragment textBottomSheetDialogFragment = this.n;
                        if (textBottomSheetDialogFragment != null && textBottomSheetDialogFragment.isAdded()) {
                            return;
                        }
                        TextBottomSheetDialogFragment textBottomSheetDialogFragment2 = this.n;
                        if (textBottomSheetDialogFragment2 != null && textBottomSheetDialogFragment2.isVisible()) {
                            return;
                        }
                        TextBottomSheetDialogFragment textBottomSheetDialogFragment3 = this.n;
                        if (textBottomSheetDialogFragment3 != null && textBottomSheetDialogFragment3.isRemoving()) {
                            return;
                        }
                        TextBottomSheetDialogFragment textBottomSheetDialogFragment4 = this.n;
                        if (textBottomSheetDialogFragment4 != null) {
                            textBottomSheetDialogFragment4.setDismissListener(new InterfaceC1667030tNC() { // from class: X.0tNB
                                @Override // X.InterfaceC1667030tNC
                                public final void onDismiss() {
                                    S9();
                                }
                            });
                        }
                        TextBottomSheetDialogFragment textBottomSheetDialogFragment5 = this.n;
                        if (textBottomSheetDialogFragment5 == null) {
                            return;
                        }
                        Context context3 = getContext();
                        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentManager supportFragmentManager = ((FragmentActivity) context3).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        textBottomSheetDialogFragment5.show(supportFragmentManager, "TextBottomSheetDialogFragment");
                        return;
                    }
                    LJIIIIZZ(motionEvent.getRawX(), motionEvent.getRawY());
                }
            }
        };
        this.LIZJ = abstractC1666920tN1;
        return abstractC1666920tN1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r16) {
        /*
            r15 = this;
            r5 = r15
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r5.LIZ
            r10 = 0
            java.lang.String r1 = ""
            if (r0 == 0) goto L2c
            java.util.List r0 = r0.getTextInteraction()
            if (r0 == 0) goto L2c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r3 = r0.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.TextInteractionStickerStruct r0 = (com.ss.ugc.aweme.TextInteractionStickerStruct) r0
            com.ss.android.ugc.aweme.sticker.data.MentionStruct r0 = r0.mentionInfo
            if (r0 == 0) goto L17
            r6.add(r2)
            goto L17
        L2c:
            r4 = r1
            goto L44
        L2e:
            java.lang.String r7 = ","
            r8 = 0
            r0 = 242(0xf2, float:3.39E-43)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r12 = kotlin.jvm.internal.AFLambdaS391S0000000_33.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r12 = (kotlin.jvm.internal.AFLambdaS391S0000000_33) r12
            r13 = 30
            r9 = r8
            r11 = r8
            r14 = r8
            java.lang.String r4 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r4 == 0) goto L2c
        L44:
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r5.LIZ
            if (r0 == 0) goto L84
            java.util.List r0 = r0.getTextInteraction()
            if (r0 == 0) goto L84
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r0.iterator()
        L57:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.TextInteractionStickerStruct r0 = (com.ss.ugc.aweme.TextInteractionStickerStruct) r0
            com.ss.android.ugc.aweme.sticker.data.HashtagStruct r0 = r0.hashtagInfo
            if (r0 == 0) goto L57
            r5.add(r2)
            goto L57
        L6c:
            java.lang.String r6 = ","
            r7 = 0
            r0 = 241(0xf1, float:3.38E-43)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r11 = kotlin.jvm.internal.AFLambdaS391S0000000_33.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r11 = (kotlin.jvm.internal.AFLambdaS391S0000000_33) r11
            r12 = 30
            r8 = r7
            r9 = r10
            r10 = r7
            r13 = r7
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 == 0) goto L84
            r1 = r0
        L84:
            java.lang.String r5 = "black_market_text_sticker_feed_forbid"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto Lc0
            java.lang.String r2 = r0.getUid()
        L98:
            java.lang.String r0 = "uid"
            r3.appendParam(r0, r2)
            java.lang.String r0 = "mention_Id"
            r3.appendParam(r0, r4)
            java.lang.String r0 = "hashtag_name"
            r3.appendParam(r0, r1)
            java.lang.String r0 = "action_type"
            r1 = r16
            r3.appendParam(r0, r1)
            java.util.Map r6 = r3.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerComponent"
            java.lang.String r8 = "com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerComponent"
            java.lang.String r9 = "mobBlackMarket"
            java.lang.String r10 = "(Ljava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        Lc0:
            r2 = 0
            goto L98
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerComponent.LJ(java.lang.String):void");
    }
}
