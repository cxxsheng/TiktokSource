package com.ss.android.ugc.aweme.dislike.demension;

import O.O;
import X.C1690690tzM;
import X.C679420Qe9;
import X.C840490WrM;
import X.C841390Wso;
import X.C841400Wsp;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.DislikeHelper;
import com.ss.android.ugc.aweme.dislike.api.DislikeApiImpl;
import com.ss.android.ugc.aweme.dislike.demension.PanelViewType;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.dislike.model.DislikeDimension;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class FeedDislikeDuxBasicPanel extends DuxBasicPanel {
    public final Aweme aweme;
    public final Aweme currentAweme;
    public final String enterMethod;
    public final String eventType;
    public List<DislikeDimension> itemReasonAllList;
    public final PanelViewType panelType;
    public String quitMethod;
    public List<Integer> selectList;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Aweme getCurrentAweme() {
        return this.currentAweme;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final PanelViewType getPanelType() {
        return this.panelType;
    }

    public final String getQuitMethod() {
        return this.quitMethod;
    }

    public final List<Integer> getSelectList() {
        return this.selectList;
    }

    private final void resumePlayer() {
        Aweme aweme = this.currentAweme;
        if (aweme == null || aweme.isLive()) {
            return;
        }
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().resume();
    }

    public final void closePanelV3() {
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        RecommendFeedFilterHelper.LIZ.LJ(this.aweme);
        resumePlayer();
        mobQuitDislikeReason("click_x");
        super.dismiss();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetBehavior<FrameLayout> behavior;
        super.onStart();
        if (getDialog() instanceof DuxBasePanelDialog) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            ((DuxBasePanelDialog) dialog).removeMinHeight();
            C841400Wsp c841400Wsp = C841390Wso.LIZ;
            if (C841390Wso.LIZ.LIZJ()) {
                Dialog dialog2 = getDialog();
                if ((dialog2 instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog2) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
                    behavior.f7510m = false;
                }
            }
        }
    }

    public final void setSelectList(List<Integer> list) {
        this.selectList = list;
    }

    public final void setQuitMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quitMethod = str;
    }

    public final void updateReasonList(List<DislikeDimension> reasonList) {
        Intrinsics.checkNotNullParameter(reasonList, "reasonList");
        if (!reasonList.isEmpty()) {
            this.itemReasonAllList = reasonList;
        }
    }

    private final void doDelete(final Aweme aweme) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedDislikeDuxBasicPanel_doDelete");
        transmitHandler.post(new Runnable() { // from class: X.0XhL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getPanelType() == PanelViewType.TYPE_V1) {
                    EventBusWrapper.post(new DeleteAwemeEvent(aweme, this.a.getEventType(), this.a.getEnterMethod()));
                    DuxToast.showToast(this.a.getContext(), C840490WrM.LIZIZ(), (Drawable) null);
                }
                this.a.mobDislikeReasonToastShow(aweme);
            }
        });
    }

    public final void mobDislikeReasonToastShow(Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_reason_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "mobDislikeReasonToastShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final void mobQuitDislikeReason(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventType);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("quit_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_dislike_reason", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "mobQuitDislikeReason", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.panelType == PanelViewType.TYPE_V1) {
            closePanel(this.aweme, this.itemReasonAllList, false, this.selectList, null, "click_blank");
        } else {
            resumePlayer();
            mobQuitDislikeReason(this.quitMethod);
        }
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        RecommendFeedFilterHelper.LIZ.LJ(this.aweme);
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        BasicPanelDefaultHeader basicPanelDefaultHeader;
        super.onCreate(bundle);
        this.quitMethod = "close_blank";
        Context context = getContext();
        if (context != null) {
            basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setForceSupportSwipeToClose(true);
            basicPanelDefaultHeader.switchToBlackIconStyle();
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 1894));
        } else {
            basicPanelDefaultHeader = null;
        }
        setPanelHeader(basicPanelDefaultHeader);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        PanelViewType panelViewType = this.panelType;
        if (panelViewType == PanelViewType.TYPE_V3 || panelViewType == PanelViewType.TYPE_V2) {
            C1690690tzM.LIZJ().getClass();
            DPlayerFeedUtilsKt.LJI().pause();
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        FragmentActivity activity;
        View view;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C679420Qe9.LIZ();
        Context context = getContext();
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        Dialog dialog2 = getDialog();
        if ((dialog2 == null || (view = dialog2.getCurrentFocus()) == null) && ((activity = getActivity()) == null || (view = activity.getCurrentFocus()) == null)) {
            view = new View(getContext());
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        super.onDismiss(dialog);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final String parseReasonV2(String str) {
        switch (str.hashCode()) {
            case -1406328437:
                if (str.equals("author")) {
                    return "author_id";
                }
                break;
            case 3449699:
                if (str.equals("prop")) {
                    return "sticker_ids";
                }
                break;
            case 104263205:
                if (str.equals("music")) {
                    return "music_id";
                }
                break;
            case 697547724:
                if (str.equals("hashtag")) {
                    return "challenge_id";
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_id");
        return StringBuilderCache.release(sb);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel$closePanel$1", f = "FeedDislikeDuxBasicPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel$closePanel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ List<DislikeDimension> $mobList;
        public final /* synthetic */ String $quitMethod;
        public final /* synthetic */ List<DislikeDimension> $reasonList;
        public final /* synthetic */ List<Integer> $selectList;
        public final /* synthetic */ boolean $withReason;
        public final /* synthetic */ String $withText;
        public int label;
        public final /* synthetic */ FeedDislikeDuxBasicPanel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Aweme aweme, FeedDislikeDuxBasicPanel feedDislikeDuxBasicPanel, String str, List<Integer> list, List<DislikeDimension> list2, String str2, List<DislikeDimension> list3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$withReason = z;
            this.$aweme = aweme;
            this.this$0 = feedDislikeDuxBasicPanel;
            this.$quitMethod = str;
            this.$selectList = list;
            this.$mobList = list2;
            this.$withText = str2;
            this.$reasonList = list3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$withReason, this.$aweme, this.this$0, this.$quitMethod, this.$selectList, this.$mobList, this.$withText, this.$reasonList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinkedHashMap linkedHashMap;
            String groupId;
            String str;
            Long lBoxLong;
            String str2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                if (!this.$withReason) {
                    CommonFeedServiceImpl.LJJJ().LJJIJIL();
                    RecommendFeedFilterHelper.LIZ.LJ(this.$aweme);
                    this.this$0.mobQuitDislikeReason(this.$quitMethod);
                    linkedHashMap = new LinkedHashMap();
                } else {
                    linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    List<Integer> list = this.$selectList;
                    if (list != null) {
                        List<DislikeDimension> list2 = this.$reasonList;
                        List<DislikeDimension> list3 = this.$mobList;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            DislikeDimension dislikeDimension = (DislikeDimension) CollectionsKt___CollectionsKt.getOrNull(list2, ((Number) it.next()).intValue());
                            if (dislikeDimension != null) {
                                list3.add(dislikeDimension);
                                if (!linkedHashMap3.containsKey(Boxing.boxInt(dislikeDimension.getDimension_id()))) {
                                    linkedHashMap3.put(Boxing.boxInt(dislikeDimension.getDimension_id()), CollectionsKt__CollectionsKt.mutableListOf(dislikeDimension.getServer_extra()));
                                } else {
                                    List list4 = (List) linkedHashMap3.get(Boxing.boxInt(dislikeDimension.getDimension_id()));
                                    if (list4 != null) {
                                        Boxing.boxBoolean(list4.add(dislikeDimension.getServer_extra()));
                                    }
                                    linkedHashMap3.get(Boxing.boxInt(dislikeDimension.getDimension_id()));
                                    if (list4 != null) {
                                        linkedHashMap3.put(Boxing.boxInt(dislikeDimension.getDimension_id()), list4);
                                    }
                                }
                            }
                            arrayList2.add(Unit.INSTANCE);
                        }
                    }
                    this.this$0.handleEditText(this.$mobList, linkedHashMap3, this.$withText);
                    for (Map.Entry entry : linkedHashMap3.entrySet()) {
                        int iIntValue = ((Number) entry.getKey()).intValue();
                        Object value = entry.getValue();
                        linkedHashMap2.put("dimension_id", String.valueOf(iIntValue));
                        linkedHashMap2.put("server_extras", value);
                        String json = Json.INSTANCE.toJson(linkedHashMap2);
                        if (json != null) {
                            Boxing.boxBoolean(arrayList.add(json));
                        }
                    }
                    linkedHashMap.put("dimensions", arrayList.toString());
                }
                try {
                    SchoolService schoolService = SchoolService.INSTANCE;
                    if (schoolService.LJIILL()) {
                        if (schoolService.LJIILJJIL(this.$aweme)) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        linkedHashMap.put("new_school", str2);
                    }
                    String authorUid = this.$aweme.getAuthorUid();
                    Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                    DislikeHelper.LIZ(authorUid);
                    DislikeApiImpl.LIZ(this.$aweme, this.this$0.getEventType(), this.this$0.getEnterMethod(), arrayList, "long_press", 2, null);
                    C840490WrM.LIZ = linkedHashMap;
                    ArrayList arrayList3 = new ArrayList();
                    for (DislikeDimension dislikeDimension2 : this.$mobList) {
                        switch (dislikeDimension2.getDimension_id()) {
                            case 1:
                                str = "author";
                                break;
                            case 2:
                                str = "music";
                                break;
                            case 3:
                                str = "prop";
                                break;
                            case 4:
                                str = "hashtag";
                                break;
                            case 5:
                                str = "cart";
                                break;
                            case 6:
                                str = "poi_shop";
                                break;
                            case 7:
                                str = "mp";
                                break;
                            case 8:
                            default:
                                str = "error";
                                break;
                            case 9:
                                str = "goodsclass";
                                break;
                            case 10:
                                str = Constants.PHONE_BRAND;
                                break;
                            case 11:
                                str = "ecommerce";
                                break;
                            case 12:
                                str = "subjective";
                                break;
                        }
                        CommonFeedServiceImpl.LJJJ().LJJIJIL();
                        RecommendFeedFilterHelper recommendFeedFilterHelper = RecommendFeedFilterHelper.LIZ;
                        recommendFeedFilterHelper.LJFF(this.$aweme, str);
                        CommonFeedServiceImpl.LJJJ().LJJIJIL();
                        recommendFeedFilterHelper.LJ(this.$aweme);
                        arrayList3.add(dislikeDimension2.getEn_name());
                        String reasonV2 = this.this$0.parseReasonV2(str);
                        Json json2 = Json.INSTANCE;
                        JSONObject jSONObjectString2JSONObject = json2.string2JSONObject(dislikeDimension2.getServer_extra());
                        if (jSONObjectString2JSONObject != null) {
                            lBoxLong = Boxing.boxLong(jSONObjectString2JSONObject.optLong(reasonV2));
                        } else {
                            lBoxLong = null;
                        }
                        JSONObject jSONObjectString2JSONObject2 = json2.string2JSONObject(dislikeDimension2.getServer_extra());
                        if (jSONObjectString2JSONObject2 == null) {
                            jSONObjectString2JSONObject2 = new JSONObject();
                        }
                        this.this$0.mobSubmitDislikeReason(this.$aweme, dislikeDimension2.getEn_name(), lBoxLong, jSONObjectString2JSONObject2);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.this$0.getEventType());
                    Aweme aweme = this.$aweme;
                    if (aweme == null || (groupId = aweme.getGroupId()) == null) {
                        groupId = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                    eventMapBuilderNewBuilder.appendParam("click_reason", arrayList3.toString());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_dislike_reason", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel$closePanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.demension.FeedDislikeDuxBasicPanel$closePanel$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_reason_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    public final void handleEditText(List<DislikeDimension> list, Map<Integer, List<String>> map, String str) {
        if (str != null && str.length() != 0) {
            ArrayList arrayList = new ArrayList();
            C841400Wsp c841400Wsp = C841390Wso.LIZ;
            C841400Wsp c841400Wsp2 = C841390Wso.LIZ;
            if (c841400Wsp2.LIZIZ() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{\"keyword\":\"");
                sb.append(str);
                sb.append("\"}");
                String strRelease = StringBuilderCache.release(sb);
                list.add(new DislikeDimension(8, strRelease, "keyword"));
                arrayList.add(strRelease);
                map.put(8, arrayList);
                return;
            }
            if (c841400Wsp2.LIZIZ() != 1) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{\"origin_voice\":\"");
            sb2.append(str);
            sb2.append("\"}");
            String strRelease2 = StringBuilderCache.release(sb2);
            list.add(new DislikeDimension(14, strRelease2, "origin_voice"));
            arrayList.add(strRelease2);
            map.put(14, arrayList);
        }
    }

    public final void closePanel(boolean z, List<Integer> selectList, String str, String str2) {
        Intrinsics.checkNotNullParameter(selectList, "selectList");
        if (this.panelType != PanelViewType.TYPE_V1 && !z && str == null) {
            resumePlayer();
            mobQuitDislikeReason("click_x");
        } else {
            closePanel(this.aweme, this.itemReasonAllList, z, selectList, str, str2);
            if (!z) {
            }
            super.dismiss();
        }
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        RecommendFeedFilterHelper.LIZ.LJ(this.aweme);
        super.dismiss();
    }

    public final void mobSubmitDislikeReason(Aweme aweme, String str, Long l, JSONObject jSONObject) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        if (l != null) {
            if (l.longValue() <= 2000) {
                eventMapBuilderNewBuilder.appendParam("subjective_id", l.longValue());
            } else {
                new StringBuilder();
                eventMapBuilderNewBuilder.appendParam(O.C(str, "_id"), l.longValue());
            }
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("submit_dislike_reason", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel", "mobSubmitDislikeReason", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V", "0");
    }

    public FeedDislikeDuxBasicPanel(Aweme aweme, List<DislikeDimension> itemReasonAllList, String eventType, String enterMethod, Aweme aweme2, PanelViewType panelType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemReasonAllList, "itemReasonAllList");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.aweme = aweme;
        this.itemReasonAllList = itemReasonAllList;
        this.eventType = eventType;
        this.enterMethod = enterMethod;
        this.currentAweme = aweme2;
        this.panelType = panelType;
        this.quitMethod = "close_blank";
    }

    public final void closePanel(Aweme aweme, List<DislikeDimension> reasonList, boolean z, List<Integer> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(reasonList, "reasonList");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(z, aweme, this, str2, list, new ArrayList(), str, reasonList, null), 3, null);
        doDelete(aweme);
        if (this.panelType != PanelViewType.TYPE_V1) {
            DuxToast.showToast(getContext(), C840490WrM.LIZIZ(), (Drawable) null);
            resumePlayer();
        }
    }
}
