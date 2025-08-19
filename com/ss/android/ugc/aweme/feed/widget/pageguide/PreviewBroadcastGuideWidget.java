package com.ss.android.ugc.aweme.feed.widget.pageguide;

import O.O;
import X.AbstractC925730a5Y;
import X.C05ME;
import X.C1289670jYY;
import X.C157400cD;
import X.C1621630sBy;
import X.C1EWD;
import X.C916570Zqm;
import X.C916640Zqt;
import X.C916660Zqv;
import X.C916790Zr8;
import X.C920120ZwV;
import X.C920700ZxR;
import X.C920710ZxS;
import X.C920890Zxk;
import X.C922050Zzc;
import X.C925080a4V;
import X.C925390a50;
import X.InterfaceC916960ZrP;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewBroadCastGuideMob;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor.AnchorBroadcastGuideSetting;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastKevaUtils;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.disposables.Disposable;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreviewBroadcastGuideWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10195t = 0;
    public C05ME o;
    public Aweme p;
    public PreviewExitGuideData q;
    public int r;
    public TextView s;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewBroadcastGuideWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.uhc;
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.LIVE_BROUDCAST_GUIDE;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C916660Zqv.class, C916640Zqt.class});
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listListOf, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
            unRecyclableData.LJIIZILJ = false;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.p = null;
        this.q = null;
        C925390a50.LIZ(this);
        this.r = 0;
        ViewGroup viewGroup = this.containerView;
        if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        C1EWD.LIZJ(4, "PreviewBroadcastGuideWidget__", "clear");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        super.Yh();
        C922050Zzc unRecyclableData = getUnRecyclableData();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
            previewViewShowingStatus = c920710ZxS.LIZ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            vi("onStartPreview", true);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        super.gi();
        PreviewBroadCastGuideMob.INSTANCE.getClass();
        PreviewBroadCastGuideMob.LIZ = 0L;
        PreviewBroadCastGuideMob.LIZIZ = 0L;
        PreviewBroadCastGuideMob.LIZJ = 0L;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
            previewViewShowingStatus = c920710ZxS.LIZ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING && C157400cD.LIZ) {
            C925390a50.LIZJ(this);
        }
    }

    public final void ui() {
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        C920700ZxR c920700ZxR2;
        C920710ZxS c920710ZxS2;
        C925390a50.LIZ(this);
        C922050Zzc unRecyclableData = getUnRecyclableData();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) unRecyclableData) != null && (c920710ZxS2 = c920700ZxR2.LJJIFFI) != null) {
            previewViewShowingStatus = c920710ZxS2.LIZ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData2) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
                PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWED;
                Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                c920710ZxS.LIZ = previewViewShowingStatus2;
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        Disposable disposableSubscribe = Eh().Zk1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 560), 212));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        Disposable disposableSubscribe2 = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 561), 212));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
        Disposable disposableSubscribe3 = Eh().hl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 562), 212));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        autoDispose(disposableSubscribe3);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        C920700ZxR c920700ZxR2;
        C920710ZxS c920710ZxS2;
        PreviewViewShowingStatus previewViewShowingStatus;
        C920700ZxR c920700ZxR3;
        C920710ZxS c920710ZxS3;
        C920700ZxR c920700ZxR4;
        C920710ZxS c920710ZxS4;
        super.hi();
        PreviewBroadCastGuideMob.INSTANCE.getClass();
        PreviewBroadCastGuideMob.LIZ = 0L;
        PreviewBroadCastGuideMob.LIZIZ = 0L;
        PreviewBroadCastGuideMob.LIZJ = 0L;
        C922050Zzc unRecyclableData = getUnRecyclableData();
        PreviewViewShowingStatus previewViewShowingStatus2 = null;
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) unRecyclableData) != null && (c920710ZxS2 = c920700ZxR2.LJJIFFI) != null && !c920710ZxS2.LIZIZ) {
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && (c920700ZxR4 = (C920700ZxR) unRecyclableData2) != null && (c920710ZxS4 = c920700ZxR4.LJJIFFI) != null) {
                previewViewShowingStatus = c920710ZxS4.LIZ;
            } else {
                previewViewShowingStatus = null;
            }
            if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
                Lazy lazy = PreviewBroadcastKevaUtils.LIZ;
                Task.callInBackground(new Callable() { // from class: X.0Zxg
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        long j = PreviewBroadcastKevaUtils.LIZ().getLong("PREVIEW_BROAD_CAST_GUIDE_NOT_CLICK_LEVEL", 0L) + 1;
                        PreviewBroadcastKevaUtils.LIZ().storeLong("PREVIEW_BROAD_CAST_GUIDE_NOT_CLICK_LEVEL", j);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("recordShow   记录一次未点击  当前未点击次数  ");
                        sb.append(j);
                        StringBuilderCache.release(sb);
                        return 0;
                    }
                });
                C922050Zzc unRecyclableData3 = getUnRecyclableData();
                if ((unRecyclableData3 instanceof C920700ZxR) && (c920700ZxR3 = (C920700ZxR) unRecyclableData3) != null && (c920710ZxS3 = c920700ZxR3.LJJIFFI) != null) {
                    c920710ZxS3.LIZIZ = true;
                }
            }
        }
        C922050Zzc unRecyclableData4 = getUnRecyclableData();
        if ((unRecyclableData4 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData4) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
            previewViewShowingStatus2 = c920710ZxS.LIZ;
        }
        if (previewViewShowingStatus2 == PreviewViewShowingStatus.SHOWING && C157400cD.LIZ) {
            C925390a50.LIZ(this);
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() throws JSONException {
        String mainText;
        TextView scrollTextView;
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        C920700ZxR c920700ZxR2;
        C920710ZxS c920710ZxS2;
        String schema;
        Uri uriBuild;
        String queryParameter;
        Context context;
        PreviewExitGuideData previewExitGuideData = this.q;
        PreviewViewShowingStatus previewViewShowingStatus = null;
        String mainText2 = null;
        previewViewShowingStatus = null;
        previewViewShowingStatus = null;
        if (previewExitGuideData != null) {
            mainText = previewExitGuideData.getMainText();
        } else {
            mainText = null;
        }
        boolean z = false;
        if (TextUtils.isEmpty(mainText)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDialogAction   ");
            if (this.q == null) {
                z = true;
            }
            sb.append(z);
            sb.append("  ");
            PreviewExitGuideData previewExitGuideData2 = this.q;
            if (previewExitGuideData2 != null) {
                mainText2 = previewExitGuideData2.getMainText();
            }
            sb.append(mainText2);
            C1EWD.LIZJ(4, "PreviewBroadcastGuideWidget__", StringBuilderCache.release(sb));
            return;
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && unRecyclableData != null) {
            unRecyclableData.LJIIZILJ = true;
        }
        PreviewExitGuideData previewExitGuideData3 = this.q;
        if (previewExitGuideData3 != null) {
            if (this.o == null && (context = this.context) != null) {
                this.o = new C05ME(context);
            }
            if (((Boolean) AnchorBroadcastGuideSetting.LIZ.getValue()).booleanValue() && (schema = previewExitGuideData3.getSchema()) != null && (queryParameter = (uriBuild = Uri.parse(schema)).getQueryParameter("source_params")) != null) {
                JSONObject jSONObject = new JSONObject(URLDecoder.decode(queryParameter, "UTF-8"));
                if (!jSONObject.has("group_item_id")) {
                    jSONObject.put("group_item_id", C1289670jYY.LIZIZ());
                }
                if (!jSONObject.has("group_item_request_id")) {
                    String str = C1289670jYY.LIZLLL;
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("group_item_request_id", str);
                }
                Intrinsics.checkNotNull(uriBuild);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                String queryParameter2 = uriBuild.getQueryParameter("source_params");
                if (queryParameter2 == null) {
                    uriBuild = uriBuild.buildUpon().appendQueryParameter("source_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).build();
                    Intrinsics.checkNotNull(uriBuild);
                } else if (!Intrinsics.areEqual(queryParameter2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                    Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
                    Intrinsics.checkNotNull(queryParameterNames);
                    for (String str2 : queryParameterNames) {
                        if (Intrinsics.areEqual(str2, "source_params")) {
                            builderClearQuery.appendQueryParameter(str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else {
                            builderClearQuery.appendQueryParameter(str2, uriBuild.getQueryParameter(str2));
                        }
                    }
                    uriBuild = builderClearQuery.build();
                    Intrinsics.checkNotNull(uriBuild);
                }
                previewExitGuideData3.setSchema(uriBuild.toString());
            }
            C05ME c05me = this.o;
            if (c05me != null) {
                C05ME.LIZ(c05me, previewExitGuideData3, new PreviewBroadcastGuideWidget$showDialogAction$1$2(this), new PreviewBroadcastGuideWidget$showDialogAction$1$3(this));
            }
            C05ME c05me2 = this.o;
            if (c05me2 != null) {
                scrollTextView = c05me2.getScrollTextView();
            } else {
                scrollTextView = null;
            }
            this.s = scrollTextView;
            ViewGroup viewGroup = this.containerView;
            if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            ViewGroup viewGroup2 = this.containerView;
            if ((viewGroup2 instanceof ViewGroup) && viewGroup2 != null) {
                viewGroup2.addView(this.o);
            }
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            C922050Zzc unRecyclableData2 = getUnRecyclableData();
            if ((unRecyclableData2 instanceof C920700ZxR) && (c920700ZxR2 = (C920700ZxR) unRecyclableData2) != null && (c920710ZxS2 = c920700ZxR2.LJJIFFI) != null) {
                previewViewShowingStatus = c920710ZxS2.LIZ;
            }
            if (previewViewShowingStatus == PreviewViewShowingStatus.NOT_SHOW) {
                C922050Zzc unRecyclableData3 = getUnRecyclableData();
                if ((unRecyclableData3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData3) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
                    PreviewViewShowingStatus previewViewShowingStatus2 = PreviewViewShowingStatus.SHOWING;
                    Intrinsics.checkNotNullParameter(previewViewShowingStatus2, "<set-?>");
                    c920710ZxS.LIZ = previewViewShowingStatus2;
                }
                vi("showDialogAction", true);
                Lazy lazy = PreviewBroadcastKevaUtils.LIZ;
                Task.callInBackground(new Callable() { // from class: X.0Zxf
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String[] stringArray = PreviewBroadcastKevaUtils.LIZ().getStringArray("PREVIEW_BROAD_CAST_GUIDE_LAST_SHOW_LIST", new String[0]);
                        ArrayList arrayList = new ArrayList();
                        Intrinsics.checkNotNull(stringArray);
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
                        arrayList.add(String.valueOf(System.currentTimeMillis()));
                        PreviewBroadcastKevaUtils.LIZ().storeStringArray("PREVIEW_BROAD_CAST_GUIDE_LAST_SHOW_LIST", (String[]) arrayList.toArray(new String[0]));
                        PreviewBroadcastKevaUtils.LIZ().storeLong("PREVIEW_BROAD_CAST_GUIDE_GAP_TIMES", 0L);
                        return arrayList;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        PreviewBroadCastGuideMob.INSTANCE.getClass();
        PreviewBroadCastGuideMob.LIZ = 0L;
        PreviewBroadCastGuideMob.LIZIZ = 0L;
        PreviewBroadCastGuideMob.LIZJ = 0L;
    }

    public final void onCountDownEvent(int i) {
        String strLIZ;
        TextView textView = this.s;
        if (textView != null) {
            if (i == 0) {
                strLIZ = C1621630sBy.LJJIII(R.string.__res_0x7f1152f3);
            } else {
                strLIZ = C920890Zxk.LIZ(i);
            }
            textView.setText(strLIZ);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        C920700ZxR c920700ZxR;
        C920710ZxS c920710ZxS;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.p = aweme;
        if (this.q == null) {
            return;
        }
        C922050Zzc unRecyclableData = getUnRecyclableData();
        if ((unRecyclableData instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) unRecyclableData) != null && (c920710ZxS = c920700ZxR.LJJIFFI) != null) {
            previewViewShowingStatus = c920710ZxS.LIZ;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWING) {
            C925390a50.LIZJ(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    @Override // X.InterfaceC925810a5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r2(com.bytedance.android.livesdkapi.depend.model.live.Room r22, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r23) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastGuideWidget.r2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):boolean");
    }

    public final void vi(String str, boolean z) {
        boolean z2;
        String mainText;
        String str2;
        IRoom liveRoom;
        Room room;
        Object requestId;
        String mainText2;
        PreviewExitGuideData previewExitGuideData = this.q;
        String subText = null;
        if (previewExitGuideData == null || TextUtils.isEmpty(previewExitGuideData.getMainText())) {
            if (this.q == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z2);
            PreviewExitGuideData previewExitGuideData2 = this.q;
            if (previewExitGuideData2 != null) {
                mainText = previewExitGuideData2.getMainText();
            } else {
                mainText = null;
            }
            C1EWD.LIZJ(4, "PreviewBroadcastGuideWidget__", O.C("mobBroadcastGuide   ", str, "  ", boolValueOf, "  ", mainText));
        }
        if (z) {
            str2 = "livesdk_live_watch_recommend_show";
        } else {
            str2 = "livesdk_live_watch_recommend_click";
        }
        Aweme aweme = this.p;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", room.getOwnerUserIdString());
            eventMapBuilderNewBuilder.appendParam("room_id", Long.valueOf(room.getId()));
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Aweme aweme2 = this.p;
            if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                requestId = 0;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            eventMapBuilderNewBuilder.appendParam("from_last_room_id", PreviewBroadCastGuideMob.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("from_most_room_id", PreviewBroadCastGuideMob.LIZ);
            PreviewExitGuideData previewExitGuideData3 = this.q;
            if (previewExitGuideData3 != null) {
                mainText2 = previewExitGuideData3.getMainText();
            } else {
                mainText2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("text_title", mainText2);
            eventMapBuilderNewBuilder.appendParam("anchor_scene", "exit_anchor");
            PreviewExitGuideData previewExitGuideData4 = this.q;
            if (previewExitGuideData4 != null) {
                subText = previewExitGuideData4.getSubText();
            }
            eventMapBuilderNewBuilder.appendParam("text_content", subText);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastGuideWidget", "com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastGuideWidget", "mobBroadcastGuide", "(ZLjava/lang/String;)V", "0");
        }
    }
}
