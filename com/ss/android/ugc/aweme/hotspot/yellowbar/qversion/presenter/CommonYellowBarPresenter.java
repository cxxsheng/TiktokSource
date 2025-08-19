package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter;

import O.O;
import X.AbstractC1321470kNq;
import X.C1025120cfr;
import X.C1229440hzP;
import X.C1700060uET;
import X.RunnableC807980Vg1;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.android.extensions.LayoutContainer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class CommonYellowBarPresenter extends QAsyncPresenter implements QIMust, LayoutContainer, ByteXGenericLifecycleObserver {
    public String g;
    public VideoItemParams h;
    public Aweme i;
    public C1700060uET l;

    /* renamed from: t, reason: collision with root package name */
    public long f10433t;
    public boolean u;
    public HotListStruct j = new HotListStruct();
    public String k = "";

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10432m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 326));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 328));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 330));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 329));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 331));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 332));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 327));
    public final String v = "hotlist_param";

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public void LJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    }

    public final Context LJJIJ() {
        return getQContext().context();
    }

    public final DmtTextView LJJIJIIJIL() {
        return (DmtTextView) this.r.getValue();
    }

    public int LJJIJLIJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.Secondary);
    }

    @Override // kotlinx.android.extensions.LayoutContainer
    public final View getContainerView() {
        View view = getView();
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        return view;
    }

    public String LJJIJL() {
        Aweme aweme;
        HotListStruct hotListStruct;
        String footer;
        VideoItemParams videoItemParams = this.h;
        Intrinsics.checkNotNull(videoItemParams);
        if (videoItemParams.isInFlowFeed || (aweme = this.i) == null || (hotListStruct = aweme.getHotListStruct()) == null || (footer = hotListStruct.getFooter()) == null) {
            return "";
        }
        return footer;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        if (this.f10433t != 0 && Intrinsics.areEqual(this.g, "homepage_hot")) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f10433t;
            String nameValue = BottomBarName.TRENDING_PAGE.getNameValue();
            if (jCurrentTimeMillis < PageSessionHandleDelay.DEFAULT) {
                C1229440hzP.LIZ(this.i, nameValue);
            }
        }
        this.f10433t = 0L;
    }

    public Map<String, Object> LJJIJIL() {
        CharSequence text;
        int ellipsisCount;
        int i;
        HashMap map = new HashMap();
        try {
            DmtTextView dmtTextViewLJJIJIIJIL = LJJIJIIJIL();
            if (dmtTextViewLJJIJIIJIL != null) {
                Layout layout = dmtTextViewLJJIJIIJIL.getLayout();
                if (layout != null) {
                    ellipsisCount = layout.getEllipsisCount(dmtTextViewLJJIJIIJIL.getLineCount() - 1);
                } else {
                    ellipsisCount = 0;
                }
                if (ellipsisCount == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                map.put("trending_topic_is_complete", Integer.valueOf(i));
                CharSequence text2 = dmtTextViewLJJIJIIJIL.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                String string = text2.subSequence(0, dmtTextViewLJJIJIIJIL.getText().length() - ellipsisCount).toString();
                if (ellipsisCount != 0) {
                    new StringBuilder();
                    string = O.C(string, "...");
                }
                map.put("trending_topic_show_word", string);
                return map;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.pre.com113", "gmex", "java/lang/Exception", ProfileManager.VERSION);
            map.put("trending_topic_is_complete", 1);
            DmtTextView dmtTextViewLJJIJIIJIL2 = LJJIJIIJIL();
            if (dmtTextViewLJJIJIIJIL2 == null || (text = dmtTextViewLJJIJIIJIL2.getText()) == null) {
                text = "";
            }
            map.put("trending_topic_show_word", text);
        }
        return map;
    }

    public void LJJJI(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f082549);
        }
    }

    public void LJJJJ(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0813e5);
        }
    }

    public final void LJJIL(QModel qModel) {
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.h = videoItemParams;
        this.i = videoItemParams.getAweme();
        this.g = videoItemParams.getEventType();
    }

    public void LJJJ(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJ(), R.color.__res_0x7f060035));
        }
    }

    public void LJJJJIZL(DmtTextView dmtTextView) {
        if (dmtTextView != null) {
            String titile = this.j.getTitile();
            if (titile == null) {
                titile = "";
            }
            dmtTextView.setText(titile);
            dmtTextView.setTextColor(LJJIJLIJ());
        }
    }

    public void LJJJIL(DmtTextView dmtTextView) {
        int rank;
        String header;
        String strRelease;
        if (dmtTextView != null) {
            int rank2 = this.j.getRank();
            if (1 <= rank2 && rank2 < 21) {
                rank = this.j.getRank();
            } else {
                rank = -1;
            }
            HotListStruct hotListStruct = this.j;
            String header2 = hotListStruct.getHeader();
            if (header2 != null && !StringsKt__StringsKt.isBlank(header2)) {
                header = this.j.getHeader();
            } else {
                header = "热榜";
            }
            hotListStruct.setHeader(header);
            if (this.j.getType() != 3) {
                if (rank > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.j.getHeader());
                    sb.append("TOP");
                    sb.append(rank);
                    sb.append((char) 65306);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.j.getHeader());
                    sb2.append((char) 65306);
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else {
                strRelease = "";
            }
            dmtTextView.setText(strRelease);
            dmtTextView.setTextColor(LJJIJLIJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public void LJJIIZ(QModel qModel) {
        HotListStruct hotListStruct;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        VideoItemParams videoItemParams;
        QLiveData<Boolean> qLiveData;
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoItemParams videoItemParams2 = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams2 = (VideoItemParams) qModel;
        }
        this.h = videoItemParams2;
        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null && !this.u) {
            this.u = true;
            VideoItemParams videoItemParams3 = this.h;
            if ((videoItemParams3 == null || videoItemParams3.LJIILIIL() == null) && ((videoItemParams = this.h) == null || videoItemParams.LJJIII() == null)) {
                QContext qContext = getQContext();
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
                VideoItemParams videoItemParams4 = (VideoItemParams) qModel;
                C1025120cfr feedItemFragment = videoItemParams4.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    C1025120cfr feedItemFragment2 = videoItemParams4.feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
                    qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0Vib
                        @Override // X.AbstractC1321470kNq
                        public final void LIZ(Boolean bool) {
                            if (bool.booleanValue()) {
                                CommonYellowBarPresenter commonYellowBarPresenter = this.a;
                                commonYellowBarPresenter.getClass();
                                QExecutor.INSTANCE.main().post(new RunnableC807980Vg1(commonYellowBarPresenter));
                                return;
                            }
                            this.a.getClass();
                        }
                    });
                }
            }
            this.l = (C1700060uET) ViewModelProviders.of(activity).get(C1700060uET.class);
        }
        LJJIL(qModel);
        Aweme aweme = this.i;
        if (aweme != null && (hotListStruct = aweme.getHotListStruct()) != null) {
            this.j = hotListStruct;
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0kMP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException, UnsupportedEncodingException {
                    String strReplace$default;
                    int i;
                    int i2;
                    String eventType;
                    String eventType2;
                    String groupId;
                    String groupId2;
                    String eventType3;
                    String str;
                    String string;
                    String strRelease;
                    String strEncode;
                    Aweme aweme2;
                    Aweme aweme3;
                    CommonYellowBarPresenter commonYellowBarPresenter = this.a;
                    VideoItemParams videoItemParams5 = commonYellowBarPresenter.h;
                    HotListStruct hotListStruct2 = commonYellowBarPresenter.j;
                    Intrinsics.checkNotNullParameter(hotListStruct2, "hotListStruct");
                    String schema = hotListStruct2.getSchema();
                    Intrinsics.checkNotNull(schema);
                    String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) schema, new char[]{'?'}, false, 0, 6, (Object) null), 0);
                    if (str2 == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "sslocal://", "aweme://", false, 4, (Object) null)) == null) {
                        strReplace$default = "";
                    }
                    String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) schema, new char[]{'?'}, false, 0, 6, (Object) null), 1);
                    if (str3 == null) {
                        str3 = "";
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = StringsKt__StringsKt.split$default((CharSequence) str3, new char[]{'&'}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new char[]{'='}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() == 2) {
                            linkedHashMap.put(listSplit$default.get(0), listSplit$default.get(1));
                        }
                    }
                    String header = hotListStruct2.getHeader();
                    Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
                    try {
                        String strEncode2 = URLEncoder.encode(header, "UTF-8");
                        Intrinsics.checkNotNull(strEncode2);
                        header = strEncode2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ye.qv.ut.yel1", "encuricom2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    linkedHashMap.put("header", header);
                    linkedHashMap.put("sentence_id", hotListStruct2.getSentenceId());
                    if (hotListStruct2.getType() != 9 && hotListStruct2.getType() != 12) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    linkedHashMap.put("is_nearby_style", Integer.valueOf(i));
                    linkedHashMap.put("enter_method", "hot_search_video_guide");
                    linkedHashMap.put("entry_word_type", 0);
                    linkedHashMap.put("entry_type", 1);
                    linkedHashMap.put("entry_name", "hot_list_bar");
                    linkedHashMap.put("to_video_list", "true");
                    if (hotListStruct2.getPatternType() == 2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    linkedHashMap.put("hide_keyboard", Integer.valueOf(i2));
                    if (videoItemParams5 == null || (eventType = videoItemParams5.getEventType()) == null) {
                        eventType = "";
                    }
                    linkedHashMap.put("from", eventType);
                    if (videoItemParams5 == null || (eventType2 = videoItemParams5.getEventType()) == null) {
                        eventType2 = "";
                    }
                    linkedHashMap.put("previous_page", eventType2);
                    if (videoItemParams5 == null || (aweme3 = videoItemParams5.getAweme()) == null || (groupId = aweme3.getGroupId()) == null) {
                        groupId = "";
                    }
                    linkedHashMap.put("gid", groupId);
                    JSONObject jSONObject = new JSONObject();
                    if (videoItemParams5 == null || (aweme2 = videoItemParams5.getAweme()) == null || (groupId2 = aweme2.getGroupId()) == null) {
                        groupId2 = "";
                    }
                    jSONObject.putOpt("gid", groupId2);
                    if (videoItemParams5 == null || (eventType3 = videoItemParams5.getEventType()) == null) {
                        eventType3 = "";
                    }
                    jSONObject.putOpt("previous_page", eventType3);
                    jSONObject.putOpt("enter_method", "hot_search_video_guide");
                    jSONObject.putOpt("hotlist_param", linkedHashMap.get("hotlist_param"));
                    HashMap<String, String> extra = hotListStruct2.getExtra();
                    if (extra == null || (str = extra.get("board_name")) == null) {
                        str = "";
                    }
                    jSONObject.putOpt("board_name", str);
                    linkedHashMap.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    AhaUtil.Companion.getClass();
                    Json json = Json.INSTANCE;
                    Object obj = linkedHashMap.get("log_extra");
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "{}";
                    }
                    JSONObject jSONObjectString2JSONObject = json.string2JSONObject(string);
                    if (jSONObjectString2JSONObject != null) {
                        C1027510cji.LIZIZ(jSONObjectString2JSONObject, hotListStruct2.getExtra());
                    }
                    linkedHashMap.put("log_extra", String.valueOf(jSONObjectString2JSONObject));
                    if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "/^https?:\\/\\//", false, 2, (Object) null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://webview/?url=");
                        try {
                            strEncode = URLEncoder.encode(schema, "UTF-8");
                            Intrinsics.checkNotNull(strEncode);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.hot.ye.qv.ut.yel1", "encuricom2", "java/lang/Exception", ProfileManager.VERSION);
                            strEncode = schema;
                        }
                        sb.append(strEncode);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strReplace$default);
                        sb2.append('?');
                        strRelease = StringBuilderCache.release(sb2);
                        for (String str4 : linkedHashMap.keySet()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append('&');
                            sb3.append(str4);
                            sb3.append('=');
                            sb3.append(linkedHashMap.get(str4));
                            strRelease = StringBuilderCache.release(sb3);
                        }
                    }
                    Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                    commonYellowBarPresenter.k = strRelease;
                }
            });
            View view = (View) this.f10432m.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            ImageView imageView = (ImageView) this.n.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) this.o.getValue();
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            View view2 = (View) this.q.getValue();
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = (View) this.q.getValue();
            if (view3 != null) {
                view3.requestLayout();
            }
            View view4 = (View) this.p.getValue();
            if (view4 != null) {
                view4.requestLayout();
            }
            DmtTextView dmtTextViewLJJIJIIJIL = LJJIJIIJIL();
            if (dmtTextViewLJJIJIIJIL != null) {
                dmtTextViewLJJIJIIJIL.requestLayout();
            }
            LJJJ((ViewGroup) this.f10432m.getValue());
            LJJJI((ImageView) this.n.getValue());
            LJJJIL((DmtTextView) this.p.getValue());
            LJJJJIZL(LJJIJIIJIL());
            LJJJJI((DmtTextView) this.q.getValue(), (View) this.s.getValue());
            LJJJJ((ImageView) this.o.getValue());
            View containerView = getContainerView();
            if (containerView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(containerView, new ACListenerS65S0100000_28(this, 42));
            }
            VideoItemParams videoItemParams5 = this.h;
            Intrinsics.checkNotNull(videoItemParams5);
            if (videoItemParams5.isInFlowFeed) {
                QExecutor.INSTANCE.main().post(new RunnableC807980Vg1(this));
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            Schedulers.newThread().scheduleDirect(new Runnable() { // from class: X.0Ute
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis2);
                    eventMapBuilderNewBuilder.appendParam("is_native", 1);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "bind");
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("yellow_bar_view_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter", "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter$syncBind$4", "run", "()V", "0");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(final QModel qModel, QUIManager qUIManager) {
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0kMX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIL(qModel);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
        C1025120cfr c1025120cfr = ((VideoItemParams) qModel).feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.getActivity() == null) {
            return;
        }
        LJJIL(qModel);
    }

    public void LJJJJI(DmtTextView dmtTextView, View view) {
        String strLJJIJL = LJJIJL();
        if (strLJJIJL.length() == 0) {
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        if (view != null) {
            view.setVisibility(0);
        }
        if (dmtTextView != null) {
            dmtTextView.setText(strLJJIJL);
            dmtTextView.setTextColor(LJJIJLIJ());
        }
    }

    public static String LJJIZ(String str, String str2, String str3) {
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str4 : queryParameterNames) {
            if (!Intrinsics.areEqual(str4, str2)) {
                Iterator<String> it = uri.getQueryParameters(str4).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str4, it.next());
                }
            }
        }
        builderClearQuery.appendQueryParameter(str2, str3);
        String string = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
