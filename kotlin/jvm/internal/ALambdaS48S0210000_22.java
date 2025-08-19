package kotlin.jvm.internal;

import X.C0HPG;
import X.C2323691Fqm;
import X.C930780aDh;
import X.C933160aHX;
import X.C948380ag5;
import X.C948400ag7;
import X.C948920agx;
import X.C949110ahG;
import X.C950330ajE;
import X.C950980akH;
import X.C956180asf;
import X.InterfaceC1510050pI0;
import X.InterfaceC922840a0t;
import X.InterfaceC948580agP;
import X.InterfaceC956240asl;
import X.ViewOnAttachStateChangeListenerC941310aUg;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.browser.jsbridge.base.ShareLiveResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.dsl.recyclerview.SingleDSLViewHolder;
import com.bytedance.android.livesdk.notification.AudioLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.relax.relaxframework.ExposureEvent;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadModel;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ALambdaS48S0210000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(C948380ag5 c948380ag5, boolean z, InterfaceC948580agP interfaceC948580agP, int i) {
        super(1);
        this.$t = i;
        this.l1 = c948380ag5;
        this.z2 = z;
        this.l0 = interfaceC948580agP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(FragmentActivity fragmentActivity, FeedItem feedItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = feedItem;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(AudioLiveService audioLiveService, Room room, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = audioLiveService;
        this.l0 = room;
        this.z2 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        final C933160aHX uiState = (C933160aHX) obj;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS48S0210000_22.l0;
        final FeedItem feedItem = (FeedItem) aLambdaS48S0210000_22.l1;
        final boolean z = aLambdaS48S0210000_22.z2;
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0a0B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                RoomFeedData roomFeedData;
                LabelInfo relationLabel;
                String string2;
                LabelInfo labelInfo;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                FeedItem feedItem2 = feedItem;
                C932890aH6 c932890aH6 = uiState.LJII;
                List<FeedItem> list = null;
                if (c932890aH6 != null) {
                    list = c932890aH6.LIZ;
                }
                boolean z2 = z;
                Bundle bundle = new Bundle();
                bundle.putString("live.intent.extra.REQUEST_ID", feedItem2.requestId());
                bundle.putString("live.intent.extra.ENTER_TYPE", "click");
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((FeedItem) obj2).getRoom() != null) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Long.valueOf(((FeedItem) it.next()).getRoom().getId()));
                    }
                    bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", CollectionsKt___CollectionsKt.toLongArray(arrayList2));
                }
                if (z2) {
                    bundle.putBoolean("enter_preview_smooth", true);
                }
                bundle.putString("sub_tab_unique_label_pre_enter_from", LiveChannelLogger.LIZJ);
                bundle.putString("sub_tab_unique_label_pre_enter_from_tag", LiveChannelLogger.LIZIZ);
                Room room = feedItem2.getRoom();
                String str = "";
                if (room == null || (labelInfo = room.dynamicLabel) == null || (string = Long.valueOf(labelInfo.getLabelType()).toString()) == null) {
                    string = "";
                }
                bundle.putString("live_tab_skylight_tag_type", string);
                Room room2 = feedItem2.getRoom();
                if (room2 != null && (roomFeedData = room2.roomFeedData) != null && (relationLabel = roomFeedData.getRelationLabel()) != null && (string2 = Long.valueOf(relationLabel.getLabelType()).toString()) != null) {
                    str = string2;
                }
                bundle.putString("live_tab_skylight_sub_tag_type", str);
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                Room room3 = feedItem2.getRoom();
                Intrinsics.checkNotNullExpressionValue(room3, "getRoom(...)");
                C923160a1P c923160a1P = new C923160a1P(fragmentActivity2, room3);
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = "homepage_tablive";
                abstractC922680a0d.LJFF = "live_cover";
                c923160a1P.LIZ(EntranceTag.TAG_LIVE_CHANNEL_SKYLIGHT);
                c923160a1P.LIZIZ.LJII = bundle;
                c937470aOU.LIZJ(c923160a1P);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        ALogger.i("AudioLiveService", "showNotification, load cover fail, show default notification");
        ((AudioLiveService) aLambdaS48S0210000_22.l1).LJFF((Room) aLambdaS48S0210000_22.l0, aLambdaS48S0210000_22.z2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) throws Throwable {
        Class<? extends VHWidget> it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VHWidgetManager vHWidgetManager = (VHWidgetManager) aLambdaS48S0210000_22.l1;
        VHWidget vHWidgetZV = vHWidgetManager.zV(it);
        vHWidgetZV.h = (VHWidget) aLambdaS48S0210000_22.l0;
        vHWidgetManager.EV(vHWidgetZV, aLambdaS48S0210000_22.z2, null);
        return vHWidgetZV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ALogger.i("AudioLiveService", "showNotification, load cover success, begin show");
        if (bitmap != null && !bitmap.isRecycled()) {
            ((AudioLiveService) aLambdaS48S0210000_22.l1).LJFF((Room) aLambdaS48S0210000_22.l0, aLambdaS48S0210000_22.z2, bitmap);
        } else {
            ((AudioLiveService) aLambdaS48S0210000_22.l1).LJFF((Room) aLambdaS48S0210000_22.l0, aLambdaS48S0210000_22.z2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        String asString;
        String asString2;
        String str;
        String str2;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        ShareLiveResultModel res = (ShareLiveResultModel) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        ShareLiveResultModel.Code codeLIZ = res.LIZ();
        if (codeLIZ != null && codeLIZ.getValue() == 1) {
            JsonObject jsonObjectLIZIZ = res.LIZIZ();
            if (jsonObjectLIZIZ != null && (jsonElement2 = jsonObjectLIZIZ.get("button")) != null) {
                asString = jsonElement2.getAsString();
            } else {
                asString = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(asString, "chat_merge");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JsonObject jsonObjectLIZIZ2 = res.LIZIZ();
            if (jsonObjectLIZIZ2 == null || (jsonElement = jsonObjectLIZIZ2.get("button")) == null || (asString2 = jsonElement.getAsString()) == null) {
                asString2 = "";
            }
            linkedHashMap.put("share_platform", asString2);
            if (zAreEqual) {
                str = "instation";
            } else {
                str = "outside";
            }
            linkedHashMap.put("share_type", str);
            if (aLambdaS48S0210000_22.z2) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap.put("is_anchor", str2);
            linkedHashMap.put("discussion_volume", ((Function0) aLambdaS48S0210000_22.l0).invoke());
            UtilsReportKt.LIZIZ("livesdk_live_trend_page_share_success", linkedHashMap, (InterfaceC948580agP) aLambdaS48S0210000_22.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0asw] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        InterfaceC956240asl interfaceC956240asl;
        if (((Integer) obj).intValue() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindDSLItem ");
            sb.append(((C956180asf) aLambdaS48S0210000_22.l0).LJI);
            sb.append(" update:");
            sb.append(aLambdaS48S0210000_22.z2);
            ALogger.d("Live_Slice", StringBuilderCache.release(sb));
            final SingleDSLViewHolder singleDSLViewHolder = (SingleDSLViewHolder) aLambdaS48S0210000_22.l1;
            InterfaceC956240asl interfaceC956240asl2 = singleDSLViewHolder.e;
            if (interfaceC956240asl2 != 0) {
                final C956180asf c956180asf = (C956180asf) aLambdaS48S0210000_22.l0;
                interfaceC956240asl2.LIZ(new InterfaceC1510050pI0() { // from class: X.0asw
                    @Override // X.InterfaceC1510050pI0
                    public final boolean LIZ(IAction action, View targetView, InterfaceC1510010pHw curTemplateHolder) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        Intrinsics.checkNotNullParameter(targetView, "targetView");
                        Intrinsics.checkNotNullParameter(curTemplateHolder, "curTemplateHolder");
                        C956040asR c956040asR = singleDSLViewHolder.b;
                        C956180asf c956180asf2 = c956180asf;
                        c956040asR.getClass();
                        InterfaceC956380asz interfaceC956380asz = c956040asR.LJ.get(action.getType());
                        if (interfaceC956380asz != null) {
                            interfaceC956380asz.LIZ(c956180asf2, action, targetView, curTemplateHolder);
                            return true;
                        }
                        return false;
                    }
                });
            }
            InterfaceC956240asl interfaceC956240asl3 = ((SingleDSLViewHolder) aLambdaS48S0210000_22.l1).e;
            if (interfaceC956240asl3 != null) {
                C956180asf c956180asf2 = (C956180asf) aLambdaS48S0210000_22.l0;
                if (c956180asf2.LJFF == null) {
                    HashMap<String, Object> mapLJII = C950980akH.LJII(c956180asf2.LIZ);
                    c956180asf2.LJFF = mapLJII;
                    HashMap<String, Object> map = c956180asf2.LJII;
                    if (map != null && mapLJII != null) {
                        mapLJII.putAll(map);
                    }
                }
                interfaceC956240asl3.LIZJ(0, null, c956180asf2.LJFF);
            }
            if (!aLambdaS48S0210000_22.z2 && (interfaceC956240asl = ((SingleDSLViewHolder) aLambdaS48S0210000_22.l1).e) != null) {
                interfaceC956240asl.LIZIZ(C2323691Fqm.LIZIZ, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        long jLongValue;
        String anchorId;
        ExposureEvent e = (ExposureEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_anchor", Integer.valueOf(aLambdaS48S0210000_22.z2 ? 1 : 0));
        String strLJI = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke().LJI();
        String str = "";
        if (strLJI == null) {
            strLJI = "";
        }
        linkedHashMap.put("fans_selected_content_id", strLJI);
        Long lLIZLLL = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke().LIZLLL();
        long jLongValue2 = 0;
        if (lLIZLLL != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        linkedHashMap.put("like_counts", Long.valueOf(jLongValue));
        Long lLIZJ = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke().LIZJ();
        if (lLIZJ != null) {
            jLongValue2 = lLIZJ.longValue();
        }
        linkedHashMap.put("comment_counts", Long.valueOf(jLongValue2));
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS48S0210000_22.l0;
        if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        String strLIZIZ = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke().LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        linkedHashMap.put("topic_id", str);
        UtilsReportKt.LIZIZ("livesdk_fans_selected_feed_show", linkedHashMap, (InterfaceC948580agP) aLambdaS48S0210000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        boolean z;
        String str;
        Long userId;
        Long appointmentId;
        String str2;
        EntItemStruct entItemStruct = (EntItemStruct) aLambdaS48S0210000_22.l0;
        EntWebcastInfo webcastSpInfo = entItemStruct.getWebcastSpInfo();
        boolean zIsAppointment = false;
        if (webcastSpInfo != null && webcastSpInfo.isAppointment()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "booking";
        if (z) {
            str = "booking";
        } else {
            str = "not_booking";
        }
        if (aLambdaS48S0210000_22.z2) {
            str3 = "cancel";
        }
        HashMap map = new HashMap();
        map.put("enter_from_merge", "lvideo_page");
        map.put("enter_method", "living_zone");
        Long appointmentId2 = null;
        EntWebcastInfo webcastSpInfo2 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo2 != null) {
            userId = webcastSpInfo2.getUserId();
        } else {
            userId = null;
        }
        map.put("anchor_id", String.valueOf(userId));
        map.put("booking_status", str);
        EntWebcastInfo webcastSpInfo3 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo3 != null) {
            appointmentId = webcastSpInfo3.getAppointmentId();
        } else {
            appointmentId = null;
        }
        map.put("appointment_id", String.valueOf(appointmentId));
        EntWebcastInfo webcastSpInfo4 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo4 != null && webcastSpInfo4.isVs()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_vs", str2);
        map.put("click_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click_success", map, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobAnnounceCardClickSuccess", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;Ljava/lang/String;Ljava/lang/String;)V", "0");
        EntWebcastInfo webcastSpInfo5 = ((EntItemStruct) aLambdaS48S0210000_22.l0).getWebcastSpInfo();
        if (webcastSpInfo5 != null) {
            zIsAppointment = webcastSpInfo5.isAppointment();
        }
        EntWebcastInfo webcastSpInfo6 = ((EntItemStruct) aLambdaS48S0210000_22.l0).getWebcastSpInfo();
        if (webcastSpInfo6 != null) {
            webcastSpInfo6.setAppointment(!zIsAppointment);
        }
        ((ViewOnAttachStateChangeListenerC941310aUg) aLambdaS48S0210000_22.l1).k2((EntItemStruct) aLambdaS48S0210000_22.l0);
        StringBuilder sb = StringBuilderCache.get();
        EntWebcastInfo webcastSpInfo7 = ((EntItemStruct) aLambdaS48S0210000_22.l0).getWebcastSpInfo();
        if (webcastSpInfo7 != null) {
            appointmentId2 = webcastSpInfo7.getAppointmentId();
        }
        sb.append(appointmentId2);
        sb.append(" subscribe success");
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        C930780aDh c930780aDh = (C930780aDh) obj;
        if (((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).i6 && !aLambdaS48S0210000_22.z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position:");
            sb.append(((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).getPosition());
            sb.append(", cardInfo: ");
            sb.append(c930780aDh.LJFF);
            sb.append(", currentBottomCard: ");
            sb.append(((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).j6);
            IMLog.i("ShareLiveViewHolder", StringBuilderCache.release(sb));
            int i = c930780aDh.LJFF;
            if (i != -1) {
                if (i != 1) {
                    if (i == 2) {
                        ((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).p4((Room) aLambdaS48S0210000_22.l0);
                        ((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).j6 = c930780aDh.LJI;
                    }
                } else {
                    ((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).p4((Room) aLambdaS48S0210000_22.l0);
                    ((ShareLiveViewHolder) aLambdaS48S0210000_22.l1).j6 = c930780aDh.LJI;
                }
            } else {
                ShareLiveViewHolder shareLiveViewHolder = (ShareLiveViewHolder) aLambdaS48S0210000_22.l1;
                shareLiveViewHolder.j6 = c930780aDh.LJI;
                shareLiveViewHolder.p4((Room) aLambdaS48S0210000_22.l0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS48S0210000_22 r12, java.lang.Object r13) {
        /*
            kotlin.Pair r13 = (kotlin.Pair) r13
            r6 = 0
            if (r13 == 0) goto L23
            java.lang.Object r0 = r13.getSecond()
            com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse r0 = (com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse) r0
            if (r0 == 0) goto L23
            com.google.gson.JsonObject r1 = r0.getData()
            if (r1 == 0) goto L23
            java.lang.String r0 = "ticket"
            com.google.gson.JsonObject r5 = r1.getAsJsonObject(r0)     // Catch: java.lang.Exception -> L20
            java.lang.String r0 = "seq"
            com.google.gson.JsonArray r0 = r1.getAsJsonArray(r0)     // Catch: java.lang.Exception -> L2a
            goto L37
        L20:
            r4 = move-exception
            r5 = r6
            goto L2b
        L23:
            java.lang.String r0 = "开播将提醒你，可在「我-我的预约」中查看"
            X.C858630XfW.LIZIZ(r0)
            goto Ld6
        L2a:
            r4 = move-exception
        L2b:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.l.dis20.liv457"
            java.lang.String r0 = "hatic"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = r6
        L37:
            if (r5 == 0) goto L23
            if (r0 == 0) goto L23
            int r0 = r0.size()
            if (r0 <= 0) goto L23
            com.ss.android.ugc.aweme.live.ILiveOuterService r7 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            java.lang.Object r8 = r12.l0
            android.content.Context r8 = (android.content.Context) r8
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            java.lang.String r10 = ""
            if (r13 == 0) goto L5b
            java.lang.Object r0 = r13.getSecond()
            com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse r0 = (com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse) r0
            if (r0 == 0) goto L5b
            com.google.gson.JsonObject r6 = r0.getData()
        L5b:
            java.lang.String r11 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r6)
            boolean r3 = r12.z2
            java.lang.Object r5 = r12.l1
            java.util.HashMap r5 = (java.util.HashMap) r5
            java.lang.String r0 = "user_id"
            java.lang.Object r6 = r5.get(r0)
            java.lang.String r4 = ""
            if (r6 != 0) goto L70
            r6 = r4
        L70:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "push_guide_share_scene"
            java.lang.String r0 = "after_live_reservation"
            r2.put(r1, r0)
            java.lang.String r1 = "jump_title"
            java.lang.String r0 = "我也去预约"
            r2.put(r1, r0)
            r0 = 151(0x97, float:2.12E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "activity_video_type"
            r2.put(r0, r1)
            java.lang.String r0 = "booking_anchor_id"
            r2.put(r0, r6)
            java.lang.String r0 = "anchor_id"
            r2.put(r0, r6)
            java.lang.String r1 = "enter_from_merge"
            java.lang.Object r0 = r5.get(r1)
            if (r0 != 0) goto La1
            r0 = r4
        La1:
            r2.put(r1, r0)
            java.lang.String r1 = "enter_method"
            java.lang.Object r0 = r5.get(r1)
            if (r0 == 0) goto Lad
            r4 = r0
        Lad:
            r2.put(r1, r4)
            if (r3 == 0) goto Ld9
            java.lang.String r1 = "booking"
        Lb4:
            java.lang.String r0 = "booking_status"
            r2.put(r0, r1)
            java.lang.String r12 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            r7.LJJJJJL(r8, r9, r10, r11, r12)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r3.<init>()
            java.lang.String r0 = "LiveDistributeCardActionHandler$handleSubscribeLive$4_invoke"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r3, r0)
            X.0aWO r2 = new java.lang.Runnable() { // from class: X.0aWO
                public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                static {
                    /*
                        X.0aWO r0 = new X.0aWO
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0aWO) X.0aWO.a X.0aWO
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC942370aWO.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC942370aWO.<init>():void");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "开播将提醒你，可在「我-我的预约」中查看"
                        X.C858630XfW.LIZIZ(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC942370aWO.run():void");
                }
            }
            r0 = 600(0x258, double:2.964E-321)
            r3.postDelayed(r2, r0)
        Ld6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld9:
            java.lang.String r1 = "not_booking"
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS48S0210000_22.invoke$8(kotlin.jvm.internal.ALambdaS48S0210000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0210000_22 aLambdaS48S0210000_22, Object obj) {
        ArrayList arrayListLJIIL;
        long jLongValue;
        String anchorId;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        C948400ag7 c948400ag7Invoke = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke();
        if (c948400ag7Invoke.LJI() != null) {
            ArrayList<String> arrayListInvoke = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZIZ.invoke();
            int iIndexOf = arrayListInvoke.indexOf(c948400ag7Invoke.LJI());
            C948920agx.LJIIJJI(new String[0]);
            if (iIndexOf >= 0) {
                int i = C949110ahG.LIZ;
                arrayListLJIIL = C948920agx.LJIIL(arrayListInvoke, iIndexOf, Math.min(iIndexOf + 50, arrayListInvoke.size()));
            } else {
                int i2 = C949110ahG.LIZ;
                arrayListLJIIL = C948920agx.LJIIL(arrayListInvoke, 0, Math.min(50, arrayListInvoke.size()));
            }
            String strLJI = c948400ag7Invoke.LJI();
            Intrinsics.checkNotNull(strLJI, "null cannot be cast to non-null type kotlin.String");
            String strLJI2 = C948920agx.LJI(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayListLJIIL);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detaillist?id=");
            sb.append(strLJI);
            sb.append("&ids=");
            sb.append(C0HPG.LIZ(strLJI2));
            sb.append("&enter_from=live_dynamic_fans_create&previous_page=live_cell&refer=live_dynamic_fans_create");
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", StringBuilderCache.release(sb)));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(22));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_anchor", Integer.valueOf(aLambdaS48S0210000_22.z2 ? 1 : 0));
            linkedHashMap.put("fans_selected_content_id", strLJI);
            Long lLIZLLL = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke().LIZLLL();
            long jLongValue2 = 0;
            if (lLIZLLL != null) {
                jLongValue = lLIZLLL.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap.put("like_counts", Long.valueOf(jLongValue));
            Long lLIZJ = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZ.invoke().LIZJ();
            if (lLIZJ != null) {
                jLongValue2 = lLIZJ.longValue();
            }
            linkedHashMap.put("comment_counts", Long.valueOf(jLongValue2));
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS48S0210000_22.l0;
            String str = "";
            if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
                anchorId = "";
            }
            linkedHashMap.put("anchor_id", anchorId);
            String strInvoke = ((C948380ag5) aLambdaS48S0210000_22.l1).LIZLLL.invoke();
            if (strInvoke != null) {
                str = strInvoke;
            }
            linkedHashMap.put("topic_id", str);
            UtilsReportKt.LIZIZ("livesdk_fans_selected_feed_click", linkedHashMap, (InterfaceC948580agP) aLambdaS48S0210000_22.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS48S0210000_22 r12, java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS48S0210000_22.invoke$9(kotlin.jvm.internal.ALambdaS48S0210000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0210000_22(boolean z, boolean z2, Function0<String> function0, InterfaceC948580agP interfaceC948580agP) {
        super(1);
        this.$t = interfaceC948580agP;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(boolean z, C948380ag5 c948380ag5, InterfaceC948580agP interfaceC948580agP, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = c948380ag5;
        this.l0 = interfaceC948580agP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(ShareLiveViewHolder shareLiveViewHolder, boolean z, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareLiveViewHolder;
        this.z2 = z;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(VHWidgetManager vHWidgetManager, boolean z, VHWidget vHWidget, int i) {
        super(1);
        this.$t = i;
        this.l1 = vHWidgetManager;
        this.z2 = z;
        this.l0 = vHWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0210000_22(Context context, Context context2, boolean z, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = context;
        this.z2 = context2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(C956180asf c956180asf, boolean z, SingleDSLViewHolder singleDSLViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c956180asf;
        this.z2 = z;
        this.l1 = singleDSLViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(MultiTabPreloadModel multiTabPreloadModel, boolean z, InterfaceC922840a0t interfaceC922840a0t, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiTabPreloadModel;
        this.z2 = z;
        this.l0 = interfaceC922840a0t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0210000_22(EntItemStruct entItemStruct, boolean z, ViewOnAttachStateChangeListenerC941310aUg viewOnAttachStateChangeListenerC941310aUg, int i) {
        super(1);
        this.$t = i;
        this.l0 = entItemStruct;
        this.z2 = z;
        this.l1 = viewOnAttachStateChangeListenerC941310aUg;
    }
}
