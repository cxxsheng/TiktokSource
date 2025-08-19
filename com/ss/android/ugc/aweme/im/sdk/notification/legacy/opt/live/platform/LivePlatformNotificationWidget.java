package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform;

import X.C0XNL;
import X.C0YGY;
import X.C0YU2;
import X.C0ZTR;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1854550yFe;
import X.C20553215Nv;
import X.C2246721Cpv;
import X.C2246761Cpz;
import X.C2246781Cq1;
import X.C904350ZTa;
import X.C904420ZTh;
import X.C904430ZTi;
import X.C916150Zq6;
import X.InterfaceC1866230yYU;
import X.InterfaceC19498211Ab;
import X.InterfaceC2245341Cnh;
import X.InterfaceC916180Zq9;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamCutPosition;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.avatarpreview.LiveAvatarPreviewManager;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class LivePlatformNotificationWidget extends BaseBannerViewNormative {
    public final Function0<Unit> a;
    public final View b;
    public final FrameLayout c;
    public final CircleImageView d;
    public final FrameLayout e;
    public final RemoteImageView f;
    public final FrameLayout g;
    public final LiveCircleView h;
    public InterfaceC19498211Ab i;
    public Function1<? super Integer, Unit> j;
    public InnerPushContent k;
    public LivePushExtraMessage l;

    /* renamed from: m, reason: collision with root package name */
    public Room f10789m;
    public InterfaceC2245341Cnh n;
    public String o;
    public String p;
    public String q;
    public String r;
    public HashMap<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    public final C904350ZTa f10790t;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.a;
    }

    public final boolean isDynamicAvatar() {
        return C2246761Cpz.LIZJ(this.f10789m, this.l);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object obj = this.n;
        if (obj != null) {
            ((C0YU2) obj).LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object obj = this.n;
        if (obj != null) {
            ((C0YU2) obj).LIZJ();
        }
        InterfaceC19498211Ab interfaceC19498211Ab = this.i;
        if (interfaceC19498211Ab != null) {
            interfaceC19498211Ab.unbind();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismissNoConsume() {
        Long lValueOf;
        super.onWindowDismissNoConsume();
        if (C904430ZTi.LIZ()) {
            Room room = this.f10789m;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            EventBusWrapper.post(new C904420ZTh(lValueOf));
        }
    }

    public final void showAvatarLabel() {
        String avatarStyle;
        int i;
        this.f.setVisibility(0);
        String value = LivePushExtraMessage.AVATAR_STYLE.LIVE_AVATAR_PREMIERE_CIRCLE.getVALUE();
        LivePushExtraMessage livePushExtraMessage = this.l;
        if (livePushExtraMessage != null) {
            avatarStyle = livePushExtraMessage.getAvatarStyle();
        } else {
            avatarStyle = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(value, avatarStyle);
        C0YGY.LIZ(zAreEqual, this.h);
        RemoteImageView remoteImageView = this.f;
        if (zAreEqual) {
            i = R.drawable.im_ic_im_live_avatar_premiere;
        } else {
            i = R.drawable.im_ic_im_live_avatar;
        }
        remoteImageView.setBackgroundResource(i);
    }

    public final void showAvatarPreview() {
        String str;
        RoomFeedData roomFeedData;
        C0ZTR c0ztrLIZIZ;
        LiveAvatarPreviewManager liveAvatarPreviewManagerLLIZ;
        if (this.g == null || !isDynamicAvatar()) {
            return;
        }
        InterfaceC19498211Ab interfaceC19498211Ab = this.i;
        StreamCutPosition cutPosition = null;
        if (interfaceC19498211Ab == null) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                liveAvatarPreviewManagerLLIZ = iLiveOuterServiceLLLLLLIL.LLIZ(getContext());
            } else {
                liveAvatarPreviewManagerLLIZ = null;
            }
            this.i = liveAvatarPreviewManagerLLIZ;
        } else {
            interfaceC19498211Ab.unbind();
        }
        InterfaceC19498211Ab interfaceC19498211Ab2 = this.i;
        if (interfaceC19498211Ab2 != null && (c0ztrLIZIZ = interfaceC19498211Ab2.LIZIZ()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
            this.g.addView(c0ztrLIZIZ);
        }
        Room room = this.f10789m;
        if (room != null && (roomFeedData = room.roomFeedData) != null) {
            cutPosition = roomFeedData.getCutPosition();
        }
        if (ABManager.getInstance().getIntValue(true, "live_inner_push_preview_opt", 31744, 0) == 1) {
            str = "ld";
        } else {
            str = "";
        }
        C916150Zq6 c916150Zq6 = new C916150Zq6(cutPosition, false, str, C904430ZTi.LIZIZ(), C904430ZTi.LIZ(), 2);
        InterfaceC19498211Ab interfaceC19498211Ab3 = this.i;
        if (interfaceC19498211Ab3 != null) {
            interfaceC19498211Ab3.LIZ(this.f10789m, c916150Zq6, this.f10790t);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams providerMobParams() {
        /*
            r18 = this;
            com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams r7 = new com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams
            r9 = 0
            r8 = 1
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            java.util.LinkedHashMap r16 = new java.util.LinkedHashMap
            r16.<init>()
            java.lang.String r17 = ""
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0 = r18
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent r6 = r0.k
            if (r6 == 0) goto L99
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.lang.String r1 = r6.getExtraStr()
            java.lang.String r4 = "chat_type"
            java.lang.String r3 = "push_type"
            if (r1 == 0) goto L78
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L78
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L60
            r2.<init>(r1)     // Catch: java.lang.Exception -> L60
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Exception -> L60
            r1.<init>()     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r2.optString(r3)     // Catch: java.lang.Exception -> L60
            r1.put(r3, r0)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r2.optString(r4)     // Catch: java.lang.Exception -> L60
            r1.put(r4, r0)     // Catch: java.lang.Exception -> L60
            goto L7c
        L60:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.no.leg.op.l.pla.liv277"
            java.lang.String r0 = "gparfexstr2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = r4.getMessage()
            if (r2 == 0) goto L78
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJFF(r2, r0, r0, r0, r1)
        L78:
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
        L7c:
            r5.putAll(r1)
            java.lang.String r1 = r6.getBusinessType()
            java.lang.String r0 = "fans_groups"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9a
            java.lang.String r1 = "enter_fans_group"
        L8d:
            java.lang.String r0 = "im_push_type"
            r5.put(r0, r1)
            java.util.Map r0 = r7.getGeneralParams()
            r0.putAll(r5)
        L99:
            return r7
        L9a:
            java.lang.String r1 = ""
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget.providerMobParams():com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams");
    }

    private final Map<String, String> getCommonParams() {
        Long lValueOf;
        String anchorType;
        Long lValueOf2;
        String logId;
        String pushSource;
        Integer numValueOf;
        String privacyStatus;
        String functionType;
        Long lValueOf3;
        Long lValueOf4;
        String str;
        Integer numValueOf2;
        HashMap map = new HashMap();
        map.put("enter_from_merge", "inner_push");
        map.put("enter_method", "inner_push");
        map.put("action_type", "click");
        LivePushExtraMessage livePushExtraMessage = this.l;
        Long lValueOf5 = null;
        if (livePushExtraMessage != null) {
            lValueOf = Long.valueOf(livePushExtraMessage.getAuthorId());
        } else {
            lValueOf = null;
        }
        map.put("anchor_id", String.valueOf(lValueOf));
        LivePushExtraMessage livePushExtraMessage2 = this.l;
        if (livePushExtraMessage2 != null) {
            anchorType = livePushExtraMessage2.getAnchorType();
        } else {
            anchorType = null;
        }
        map.put("anchor_type", String.valueOf(anchorType));
        LivePushExtraMessage livePushExtraMessage3 = this.l;
        if (livePushExtraMessage3 != null) {
            lValueOf2 = Long.valueOf(livePushExtraMessage3.getRoomId());
        } else {
            lValueOf2 = null;
        }
        map.put("room_id", String.valueOf(lValueOf2));
        InterfaceC1866230yYU liveProxy = C1754270vdu.LIZ().getProxy().getLiveProxy();
        if (liveProxy != null) {
            map.put("request_page", ((C2246721Cpv) liveProxy).LIZ());
        }
        LivePushExtraMessage livePushExtraMessage4 = this.l;
        if (livePushExtraMessage4 != null) {
            logId = livePushExtraMessage4.getLogId();
        } else {
            logId = null;
        }
        map.put("request_id", String.valueOf(logId));
        map.put("push_type", this.p);
        map.put("push_event", this.q);
        LivePushExtraMessage livePushExtraMessage5 = this.l;
        if (livePushExtraMessage5 != null) {
            pushSource = livePushExtraMessage5.getPushSource();
        } else {
            pushSource = null;
        }
        map.put("push_source", String.valueOf(pushSource));
        LivePushExtraMessage livePushExtraMessage6 = this.l;
        if (livePushExtraMessage6 != null) {
            numValueOf = Integer.valueOf(livePushExtraMessage6.getIsPaidLive());
        } else {
            numValueOf = null;
        }
        map.put("is_paidlive", String.valueOf(numValueOf));
        LivePushExtraMessage livePushExtraMessage7 = this.l;
        if (livePushExtraMessage7 != null && livePushExtraMessage7.getLiveRoomMode() == 5) {
            LivePushExtraMessage livePushExtraMessage8 = this.l;
            if (livePushExtraMessage8 != null) {
                privacyStatus = livePushExtraMessage8.getPrivacyStatus();
            } else {
                privacyStatus = null;
            }
            map.put("privacy_status", String.valueOf(privacyStatus));
            LivePushExtraMessage livePushExtraMessage9 = this.l;
            if (livePushExtraMessage9 != null) {
                functionType = livePushExtraMessage9.getFunctionType();
            } else {
                functionType = null;
            }
            map.put("function_type", String.valueOf(functionType));
            LivePushExtraMessage livePushExtraMessage10 = this.l;
            if (livePushExtraMessage10 != null) {
                lValueOf3 = Long.valueOf(livePushExtraMessage10.getAuthorId());
            } else {
                lValueOf3 = null;
            }
            LivePushExtraMessage livePushExtraMessage11 = this.l;
            if (livePushExtraMessage11 != null) {
                lValueOf4 = Long.valueOf(livePushExtraMessage11.getDistributeUserId());
            } else {
                lValueOf4 = null;
            }
            if (Intrinsics.areEqual(lValueOf3, lValueOf4)) {
                str = "anchor";
            } else {
                str = "chat_guest";
            }
            map.put("distribute_source", str);
            LivePushExtraMessage livePushExtraMessage12 = this.l;
            if (livePushExtraMessage12 != null) {
                numValueOf2 = Integer.valueOf(livePushExtraMessage12.getLiveRoomMode());
            } else {
                numValueOf2 = null;
            }
            map.put("live_room_mode", String.valueOf(numValueOf2));
            LivePushExtraMessage livePushExtraMessage13 = this.l;
            if (livePushExtraMessage13 != null) {
                lValueOf5 = Long.valueOf(livePushExtraMessage13.getDistributeUserId());
            }
            map.put("user_id", String.valueOf(lValueOf5));
        }
        return map;
    }

    public final void LIZ() {
        InterfaceC19498211Ab interfaceC19498211Ab;
        String schema;
        String strLIZ;
        String pushSource;
        String logId;
        String anchorType;
        JsonObject jsonObjectLJ;
        boolean z;
        String str;
        LivePushExtraMessage livePushExtraMessage = this.l;
        if (livePushExtraMessage != null && livePushExtraMessage.getLiveRoomMode() == 5) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_rec_enter", getCommonParams(), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget", "onPushClick", "()V", "0");
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            InnerPushContent innerPushContent = this.k;
            String string = null;
            if (innerPushContent != null) {
                schema = innerPushContent.getSchema();
            } else {
                schema = null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
            InterfaceC1866230yYU liveProxy = C1754270vdu.LIZ().getProxy().getLiveProxy();
            if (liveProxy != null) {
                strLIZ = ((C2246721Cpv) liveProxy).LIZ();
            } else {
                strLIZ = null;
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("request_page", strLIZ);
            LivePushExtraMessage livePushExtraMessage2 = this.l;
            if (livePushExtraMessage2 != null) {
                pushSource = livePushExtraMessage2.getPushSource();
            } else {
                pushSource = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("push_source", String.valueOf(pushSource));
            LivePushExtraMessage livePushExtraMessage3 = this.l;
            if (livePushExtraMessage3 != null) {
                logId = livePushExtraMessage3.getLogId();
            } else {
                logId = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("request_id", String.valueOf(logId));
            LivePushExtraMessage livePushExtraMessage4 = this.l;
            if (livePushExtraMessage4 != null) {
                anchorType = livePushExtraMessage4.getAnchorType();
            } else {
                anchorType = null;
            }
            Uri uriBuild = builderAppendQueryParameter3.appendQueryParameter("anchor_type", String.valueOf(anchorType)).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            String queryParameter = uriBuild.getQueryParameter("source_params");
            if (queryParameter != null) {
                jsonObjectLJ = UExKt.LJ(queryParameter);
            } else {
                jsonObjectLJ = null;
            }
            if (jsonObjectLJ != null && !jsonObjectLJ.has("enter_from_merge")) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (jsonObjectLJ != null) {
                    jsonObjectLJ.addProperty("enter_from_merge", "inner_push");
                }
                Uri.Builder builderBuildUpon2 = Uri.parse(removeQueryParameterSafely(uriBuild, "source_params").toString()).buildUpon();
                if (jsonObjectLJ != null) {
                    string = jsonObjectLJ.toString();
                }
                uriBuild = builderBuildUpon2.appendQueryParameter("source_params", string).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", uriBuild.toString());
            btmSDK.externalEvoke(startNodeInfo);
            Uri.Builder builderAppendQueryParameter4 = Uri.parse(removeQueryParameterSafely(removeQueryParameterSafely(removeQueryParameterSafely(removeQueryParameterSafely(removeQueryParameterSafely(removeQueryParameterSafely(uriBuild, "enter_from_merge"), "enter_method"), "push_type"), "event_type"), "item_type"), "template_id").toString()).buildUpon().appendQueryParameter("enter_from_merge", "inner_push").appendQueryParameter("enter_method", "inner_push").appendQueryParameter("push_type", this.p).appendQueryParameter("event_type", this.q).appendQueryParameter("item_type", this.r).appendQueryParameter("template_id", this.o);
            if (isDynamicAvatar()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            Uri uriBuild2 = builderAppendQueryParameter4.appendQueryParameter("is_dynamic_preview", str).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null) {
                proxy.openLiveUrl(activityLJ, uriBuild2.toString());
            }
        }
        HashMap<String, String> map = this.s;
        if (StringExtKt.isNotNullOrEmpty(this.q)) {
            map.put("push_reason", this.q);
            map.put("event_type", this.q);
        }
        if (StringExtKt.isNotNullOrEmpty(this.p)) {
            map.put("push_type", this.p);
        }
        if (StringExtKt.isNotNullOrEmpty(this.r)) {
            map.put("item_type", this.r);
        }
        if (StringExtKt.isNotNullOrEmpty(this.o)) {
            map.put("template_id", this.o);
        }
        C1854550yFe.LLII("click", map);
        LivePushExtraMessage livePushExtraMessage5 = this.l;
        if (livePushExtraMessage5 != null && livePushExtraMessage5.getIsPaidLive() == 0) {
            LiveInnerPushHelper.LIZ.getClass();
            Keva keva = LiveInnerPushHelper.LIZJ;
            keva.storeInt("live_push_display_unclicked_times", 0);
            keva.storeInt("live_push_unclicked_records", 0);
        }
        if (!C904430ZTi.LIZIZ() && (interfaceC19498211Ab = this.i) != null) {
            interfaceC19498211Ab.stopPlay();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        String string;
        String str;
        LivePushExtraMessage livePushExtraMessage;
        String watchPaidliveStatus;
        super.onWindowShow();
        LivePushExtraMessage livePushExtraMessage2 = this.l;
        String watchPaidliveStatus2 = null;
        if (livePushExtraMessage2 != null) {
            string = Long.valueOf(livePushExtraMessage2.getAuthorId()).toString();
        } else {
            string = null;
        }
        String strLIZJ = C1754620veT.LIZJ(string);
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, strLIZJ);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c20553215Nv.LJII(strLIZJ, streakUIConfigParamsLIZLLL, context2, new ALambdaS1030S0100000_48(this, 14));
        LivePushExtraMessage livePushExtraMessage3 = this.l;
        if (livePushExtraMessage3 == null || livePushExtraMessage3.getIsPaidLive() != 1) {
            LiveInnerPushHelper.LIZ.getClass();
            ((ArrayList) LiveInnerPushHelper.LIZIZ).add(Long.valueOf(System.currentTimeMillis()));
        }
        HashMap<String, String> map = this.s;
        if (StringExtKt.isNotNullOrEmpty(this.q)) {
            map.put("push_reason", this.q);
            map.put("event_type", this.q);
        }
        if (StringExtKt.isNotNullOrEmpty(this.p)) {
            map.put("push_type", this.p);
        }
        if (StringExtKt.isNotNullOrEmpty(this.r)) {
            map.put("item_type", this.r);
        }
        if (StringExtKt.isNotNullOrEmpty(this.o)) {
            map.put("template_id", this.o);
        }
        LivePushExtraMessage livePushExtraMessage4 = this.l;
        if (livePushExtraMessage4 != null) {
            watchPaidliveStatus2 = livePushExtraMessage4.getWatchPaidliveStatus();
        }
        if (!StringUtils.isEmpty(watchPaidliveStatus2) && (livePushExtraMessage = this.l) != null && (watchPaidliveStatus = livePushExtraMessage.getWatchPaidliveStatus()) != null) {
            map.put("watch_paidlive_status", watchPaidliveStatus);
        }
        HashMap map2 = new HashMap();
        map2.putAll(getCommonParams());
        map2.putAll(map);
        if (isDynamicAvatar()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_dynamic_preview", str);
        LivePushExtraMessage livePushExtraMessage5 = this.l;
        if (livePushExtraMessage5 != null && livePushExtraMessage5.getLiveRoomMode() == 5) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_show", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget", "logInnerPushShow", "(Ljava/util/HashMap;)V", "0");
        } else {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
            if (!(true ^ mapCreateReportParams.isEmpty())) {
                PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                if (entry.getValue() != null) {
                    map2.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget", "logInnerPushShow", "(Ljava/util/HashMap;)V", "0");
        }
        C1854550yFe.LLII("show", map);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
        this.j = function1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.pla.liv277", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_platform_LivePlatformNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        String string;
        super.onWindowDismiss(z);
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        LivePushExtraMessage livePushExtraMessage = this.l;
        if (livePushExtraMessage != null) {
            string = Long.valueOf(livePushExtraMessage.getAuthorId()).toString();
        } else {
            string = null;
        }
        c20553215Nv.LJJIIJ(C1754620veT.LIZJ(string));
        LivePushExtraMessage livePushExtraMessage2 = this.l;
        if (livePushExtraMessage2 != null && livePushExtraMessage2.getIsPaidLive() == 0) {
            LiveInnerPushHelper.LIZ.getClass();
            LiveInnerPushHelper.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0ZTa] */
    public LivePlatformNotificationWidget(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = new ALambdaS879S0100000_48(this, 305);
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1cc1, null);
        this.b = viewInflate;
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bd5);
        this.d = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_container);
        this.f = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3z6_res_0x7f0ac27b);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bft);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o3z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (LiveCircleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = new HashMap<>();
        this.f10790t = new InterfaceC916180Zq9() { // from class: X.0ZTa
            @Override // X.InterfaceC916180Zq9
            public final void onDataReady() {
                FrameLayout frameLayout;
                final LivePlatformNotificationWidget livePlatformNotificationWidget = this.a;
                FrameLayout frameLayout2 = livePlatformNotificationWidget.g;
                if (frameLayout2 != null) {
                    TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0Zq8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC19498211Ab interfaceC19498211Ab = livePlatformNotificationWidget.i;
                            if (interfaceC19498211Ab != null) {
                                interfaceC19498211Ab.LIZJ(null, false);
                            }
                        }
                    });
                }
                if (C904430ZTi.LIZ() && (frameLayout = this.a.g) != null) {
                    frameLayout.setVisibility(0);
                }
            }

            @Override // X.InterfaceC916180Zq9
            public final void LJIL(AvatarPreviewState state) {
                FrameLayout frameLayout;
                Intrinsics.checkNotNullParameter(state, "state");
                switch (C0ZTW.LIZ[state.ordinal()]) {
                    case 1:
                        FrameLayout frameLayout2 = this.a.g;
                        if ((frameLayout2 == null || frameLayout2.getVisibility() != 0) && (frameLayout = this.a.g) != null) {
                            frameLayout.setVisibility(0);
                            break;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                        FrameLayout frameLayout3 = this.a.g;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(8);
                            break;
                        }
                        break;
                    case 5:
                        FrameLayout frameLayout4 = this.a.g;
                        if (frameLayout4 != null) {
                            frameLayout4.setVisibility(8);
                            break;
                        }
                        break;
                    case 6:
                        FrameLayout frameLayout5 = this.a.g;
                        if (frameLayout5 != null) {
                            frameLayout5.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public final void showAvatarRedCircle(boolean z) {
        C2246781Cq1 c2246781Cq1LJJLIIIJILLIZJL;
        this.h.setVisibility(0);
        if (z) {
            this.h.l = true;
            if (C1754270vdu.LIZ().getProxy().getLiveProxy() != null) {
                c2246781Cq1LJJLIIIJILLIZJL = LiveOuterService.LLLLLLIL().LJJLIIIJILLIZJL();
            } else {
                c2246781Cq1LJJLIIIJILLIZJL = null;
            }
            this.n = c2246781Cq1LJJLIIIJILLIZJL;
            if (c2246781Cq1LJJLIIIJILLIZJL != null) {
                c2246781Cq1LJJLIIIJILLIZJL.LIZIZ(this.c, this.h);
            }
            Object obj = this.n;
            if (obj != null) {
                ((C0YU2) obj).LIZLLL(0);
            }
            Object obj2 = this.n;
            if (obj2 != null) {
                ((C0YU2) obj2).LJI();
                return;
            }
            return;
        }
        updateRadius(this.c, 49.0f);
        updateRadius(this.d, 49.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0253  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo r20) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.platform.LivePlatformNotificationWidget.bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo):void");
    }

    public final void updateRadius(View view, float f) {
        if (getContext() == null || view == null) {
            return;
        }
        int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iDip2Px;
        layoutParams.width = iDip2Px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final Uri removeQueryParameterSafely(Uri uri, String str) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str2 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str2, str)) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str2, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
