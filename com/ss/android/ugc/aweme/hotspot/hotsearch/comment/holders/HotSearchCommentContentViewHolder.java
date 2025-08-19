package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C1042290d7Y;
import X.C1052040dNH;
import X.C1052070dNK;
import X.C1053320dPL;
import X.C1067570dmK;
import X.C1067610dmO;
import X.C2164408Tf;
import X.C566000M1r;
import X.C859310Xgc;
import Y.ACListenerS16S0400000_24;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ContentComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$1;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$2;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$3;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$4;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$5;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.UserInfoComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.SortType;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class HotSearchCommentContentViewHolder extends EzViewHolder<HotFlowCardItem> {
    public C1053320dPL a;
    public ContentComponent b;
    public C2164408Tf c;
    public C1042290d7Y d;
    public C566000M1r e;
    public View f;
    public TextView g;
    public DuxTextView h;
    public UserInfoComponent i;
    public String k;
    public DuxTextView n;
    public C1067610dmO o;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 464));
    public final Map<String, Object> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<String, String> f10420m = new HashMap<>();

    public final C859310Xgc j2() {
        return (C859310Xgc) this.j.getValue();
    }

    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder$onViewCreated$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<HashMap<String, String>> {
        public AnonymousClass4(Object obj) {
            super(0, obj, HotSearchCommentContentViewHolder.class, "getMobEvent", "getMobEvent()Ljava/util/HashMap;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, String> invoke() {
            HotSearchCommentContentViewHolder hotSearchCommentContentViewHolder = (HotSearchCommentContentViewHolder) this.receiver;
            hotSearchCommentContentViewHolder.getClass();
            HashMap<String, String> map = new HashMap<>(hotSearchCommentContentViewHolder.f10420m);
            Map<String, String> map2 = hotSearchCommentContentViewHolder.j2().g;
            if (map2 != null) {
                map.putAll(map2);
            }
            return map;
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        String str = this.k;
        if (str != null) {
            if (!j2().p.contains(str)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(j2().g);
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.f10420m);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_discussion_item_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder", "onViewAttachedToWindow", "()V", "0");
            }
            j2().p.add(str);
        }
    }

    public final void k2(String str) {
        HashMap<String, String> logData;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        HotSearchCommentParam hotSearchCommentParam = j2().h;
        if (hotSearchCommentParam != null) {
            logData = hotSearchCommentParam.getLogData();
        } else {
            logData = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) logData);
        eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_reply_button");
        eventMapBuilderNewBuilder.appendParam("comment_category", "reply");
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        for (String str2 : ((LinkedHashMap) this.l).keySet()) {
            eventMapBuilderNewBuilder.appendParam(str2, ((LinkedHashMap) this.l).get(str2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder", "mobEnterText", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = new C1053320dPL(itemView, new AnonymousClass1(this));
        this.b = new ContentComponent(itemView, false, false, new AnonymousClass2(this), 6);
        this.c = new C2164408Tf(itemView, new AnonymousClass3(this));
        this.d = new C1042290d7Y(itemView, new AnonymousClass4(this));
        this.e = new C566000M1r(itemView, new AnonymousClass5(this));
        this.i = new UserInfoComponent(itemView, new AnonymousClass6(this));
        this.o = new C1067610dmO(itemView);
    }

    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder$onViewCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, HotSearchCommentContentViewHolder.class, "sendMobEvent", "sendMobEvent(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HotSearchCommentContentViewHolder) this.receiver).m2(p0, map);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder$onViewCreated$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
        public AnonymousClass2(Object obj) {
            super(2, obj, HotSearchCommentContentViewHolder.class, "sendMobEvent", "sendMobEvent(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HotSearchCommentContentViewHolder) this.receiver).m2(p0, map);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder$onViewCreated$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
        public AnonymousClass3(Object obj) {
            super(2, obj, HotSearchCommentContentViewHolder.class, "sendMobEvent", "sendMobEvent(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HotSearchCommentContentViewHolder) this.receiver).m2(p0, map);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder$onViewCreated$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
        public AnonymousClass5(Object obj) {
            super(2, obj, HotSearchCommentContentViewHolder.class, "sendMobEvent", "sendMobEvent(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HotSearchCommentContentViewHolder) this.receiver).m2(p0, map);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder$onViewCreated$6, reason: invalid class name */
    public /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
        public AnonymousClass6(Object obj) {
            super(2, obj, HotSearchCommentContentViewHolder.class, "sendMobEvent", "sendMobEvent(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HotSearchCommentContentViewHolder) this.receiver).m2(p0, map);
        }
    }

    public final void m2(String key, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(key, "key");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(j2().g);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.f10420m);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(key, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public final void h2(Aweme aweme, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (comment.getReplyCommentTotal() > 0) {
            View view = this.f;
            if (view != null) {
                ViewExtentionKt.LIZIZ(view, true);
            }
            DuxTextView duxTextView = this.h;
            if (duxTextView != null) {
                duxTextView.setText(getContext().getString(R.string.__res_0x7f1139f3, Long.valueOf(comment.getReplyCommentTotal())));
            }
        } else {
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        View view3 = this.f;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0400000_24(view3, comment, aweme, this, 8));
        }
    }

    public final void i2(Aweme aweme, Comment comment) {
        EzListAdapter<Object, HotFlowCardItem> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter");
        HotSearchCommentListFragment hotSearchCommentListFragment = ((HotSpotSearchCommentListAdapter) adapter).f10424m;
        FragmentActivity activity = hotSearchCommentListFragment.getActivity();
        if (activity == null) {
            return;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(comment.getGroupIdStr(), "hotspot_discussion", 0, CommentListScene.HOT_SPOT);
        videoCommentPageParam.setLongPanelStrategy("default");
        C1052040dNH c1052040dNH = new C1052040dNH(aweme, comment);
        if (c1052040dNH.getGroupId().length() == 0) {
            return;
        }
        CommentRoot<?> commentRoot = new CommentRoot<>(c1052040dNH.getGroupId(), String.valueOf(comment.getServiceId()));
        commentRoot.setGroupData(c1052040dNH);
        commentRoot.setGroupDataAccessor(new C1052070dNK(c1052040dNH));
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLFFF(activity, hotSearchCommentListFragment, comment, commentRoot, videoCommentPageParam, 0);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1600, parent, false);
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n_m_res_0x7f0a5f39);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kug);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kuh);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kud);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /* renamed from: l2, reason: merged with bridge method [inline-methods] */
    public void onBind(final HotFlowCardItem item, final int i, List<? extends Object> list) {
        Comment comment;
        final Comment comment2;
        final Aweme aweme;
        Boolean boolValueOf;
        String previousPage;
        Object obj;
        String cid;
        String uid;
        String searchParam;
        String hotspotParam;
        String cid2;
        String uid2;
        String aid;
        String uid3;
        String cid3;
        String previousPage2;
        Comment comment3;
        String cid4;
        Comment comment4;
        Aweme aweme2;
        User author;
        Aweme aweme3;
        Comment comment5;
        User user;
        Comment comment6;
        Comment comment7;
        User user2;
        Comment comment8;
        String searchParam2;
        String hotspotParam2;
        UserInfoComponent userInfoComponent;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        HotFlowCardInfoStruct data = item.getData();
        if (data != null) {
            comment = data.getComment();
        } else {
            comment = null;
        }
        if (comment == null) {
            ViewUtils.LJIILIIL(this.itemView, 8);
            return;
        }
        HotFlowCardInfoStruct data2 = item.getData();
        if (data2 != null && (comment2 = data2.getComment()) != null) {
            this.k = comment2.getCid();
            HotFlowCardInfoStruct data3 = item.getData();
            if (data3 != null && (aweme = data3.getAweme()) != null) {
                ViewUtils.LJIILIIL(this.itemView, 0);
                User user3 = comment2.getUser();
                if (user3 != null && (userInfoComponent = this.i) != null) {
                    HashMap<String, String> map = j2().l;
                    if (map != null) {
                        str = map.get(user3.getUid());
                    } else {
                        str = null;
                    }
                    userInfoComponent.LIZ(user3, str);
                }
                ContentComponent contentComponent = this.b;
                if (contentComponent != null) {
                    contentComponent.LIZLLL(aweme, comment2);
                }
                C1053320dPL c1053320dPL = this.a;
                if (c1053320dPL != null) {
                    boolValueOf = Boolean.valueOf(c1053320dPL.LIZ(comment2));
                } else {
                    boolValueOf = null;
                }
                C2164408Tf c2164408Tf = this.c;
                if (c2164408Tf != null) {
                    HotSearchCommentParam hotSearchCommentParam = j2().h;
                    if (hotSearchCommentParam != null) {
                        hotspotParam2 = hotSearchCommentParam.getHotspotParam();
                    } else {
                        hotspotParam2 = null;
                    }
                    c2164408Tf.LJII = hotspotParam2;
                }
                C2164408Tf c2164408Tf2 = this.c;
                if (c2164408Tf2 != null) {
                    HotSearchCommentParam hotSearchCommentParam2 = j2().h;
                    if (hotSearchCommentParam2 != null) {
                        searchParam2 = hotSearchCommentParam2.getSearchParam();
                    } else {
                        searchParam2 = null;
                    }
                    c2164408Tf2.LJI = searchParam2;
                }
                C2164408Tf c2164408Tf3 = this.c;
                if (c2164408Tf3 != null) {
                    c2164408Tf3.LIZ(comment2, boolValueOf, aweme);
                }
                C1042290d7Y c1042290d7Y = this.d;
                if (c1042290d7Y != null) {
                    c1042290d7Y.LIZIZ(i, comment2, aweme, j2().h);
                }
                C566000M1r c566000M1r = this.e;
                AFLambdaS322S0000000_24 aFLambdaS322S0000000_24 = UGCMonitor.TYPE_VIDEO;
                String str2 = "";
                if (c566000M1r != null) {
                    HotSearchCommentParam hotSearchCommentParam3 = j2().h;
                    HashMap<String, String> map2 = j2().f2445m;
                    Map<String, String> map3 = j2().g;
                    if (map3 != null) {
                        String str3 = this.k;
                        if (str3 == null) {
                            str3 = "";
                        }
                        map3.put("comment_id", str3);
                        map3.put("comment_object", UGCMonitor.TYPE_VIDEO);
                    } else {
                        map3 = null;
                    }
                    c566000M1r.LIZ(item, hotSearchCommentParam3, map2, map3);
                }
                C1067610dmO c1067610dmO = this.o;
                if (c1067610dmO != null) {
                    final C859310Xgc viewModel = j2();
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    RecyclerView recyclerView = c1067610dmO.LIZ;
                    if (recyclerView != null) {
                        recyclerView.setLayoutManager(new LinearLayoutManager(UGFileUtilsKt.getContext()));
                    }
                    RecyclerView recyclerView2 = c1067610dmO.LIZ;
                    if (recyclerView2 != null) {
                        recyclerView2.setNestedScrollingEnabled(false);
                    }
                    RecyclerView.Adapter<C1067570dmK> adapter = new RecyclerView.Adapter<C1067570dmK>(item, i, viewModel) { // from class: X.0dmL
                        public final HotFlowCardItem a;
                        public final int b;
                        public final C859310Xgc c;

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final int getItemCount() {
                            ArrayList<Comment> replyCommentList;
                            HotFlowCardInfoStruct data4 = this.a.getData();
                            if (data4 != null && (replyCommentList = data4.getReplyCommentList()) != null) {
                                return replyCommentList.size();
                            }
                            return 0;
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                            C1067570dmK holder = (C1067570dmK) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            super.onViewAttachedToWindow(holder);
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam(this.c.g);
                            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) holder.j);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_discussion_item_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter", "onViewAttachedToWindow", "(Lcom/ss/android/ugc/aweme/hotspot/hotsearch/comment/holders/HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder;)V", "0");
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1606, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            return new C1067570dmK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
                            final Aweme aweme4;
                            Comment comment9;
                            final Comment comment10;
                            Boolean boolValueOf2;
                            String previousPage3;
                            Object obj2;
                            AFLambdaS322S0000000_24 aFLambdaS322S0000000_242;
                            String uid4;
                            String searchParam3;
                            String hotspotParam3;
                            String uid5;
                            String aid2;
                            String uid6;
                            String previousPage4;
                            User author2;
                            String hotspotParam4;
                            String searchParam4;
                            UserInfoComponent userInfoComponent2;
                            ArrayList<Comment> replyCommentList;
                            final C1067570dmK holder = (C1067570dmK) viewHolder;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            HotFlowCardInfoStruct data4 = this.a.getData();
                            if (data4 != null) {
                                aweme4 = data4.getAweme();
                            } else {
                                aweme4 = null;
                            }
                            HotFlowCardInfoStruct data5 = this.a.getData();
                            if (data5 != null) {
                                comment9 = data5.getComment();
                            } else {
                                comment9 = null;
                            }
                            HotFlowCardInfoStruct data6 = this.a.getData();
                            if (data6 != null && (replyCommentList = data6.getReplyCommentList()) != null) {
                                comment10 = replyCommentList.get(i2);
                            } else {
                                comment10 = null;
                            }
                            int i3 = this.b;
                            C859310Xgc hotSearchCommentListViewModel = this.c;
                            holder.getClass();
                            Intrinsics.checkNotNullParameter(hotSearchCommentListViewModel, "hotSearchCommentListViewModel");
                            if (comment10 != null && comment9 != null) {
                                View itemView = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                holder.a = new C1053320dPL(itemView, new HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$1(holder));
                                View itemView2 = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                holder.b = new ContentComponent(itemView2, false, true, new HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$2(holder), 2);
                                View itemView3 = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                                holder.c = new C2164408Tf(itemView3, new HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$3(holder));
                                View itemView4 = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                                holder.d = new C1042290d7Y(itemView4, new HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$4(holder));
                                View itemView5 = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
                                holder.e = new UserInfoComponent(itemView5, new HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$5(holder));
                                holder.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kui);
                                holder.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kub);
                                holder.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kud);
                                holder.k = hotSearchCommentListViewModel;
                                User user4 = comment10.getUser();
                                if (user4 != null && (userInfoComponent2 = holder.e) != null) {
                                    userInfoComponent2.LIZ(user4, null);
                                }
                                ContentComponent contentComponent2 = holder.b;
                                if (contentComponent2 != null) {
                                    contentComponent2.LIZLLL(aweme4, comment10);
                                }
                                C1053320dPL c1053320dPL2 = holder.a;
                                if (c1053320dPL2 != null) {
                                    boolValueOf2 = Boolean.valueOf(c1053320dPL2.LIZ(comment10));
                                } else {
                                    boolValueOf2 = null;
                                }
                                C2164408Tf c2164408Tf4 = holder.c;
                                if (c2164408Tf4 != null) {
                                    C859310Xgc c859310Xgc = holder.k;
                                    if (c859310Xgc == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        c859310Xgc = null;
                                    }
                                    HotSearchCommentParam hotSearchCommentParam4 = c859310Xgc.h;
                                    if (hotSearchCommentParam4 != null) {
                                        searchParam4 = hotSearchCommentParam4.getSearchParam();
                                    } else {
                                        searchParam4 = null;
                                    }
                                    c2164408Tf4.LJI = searchParam4;
                                }
                                C2164408Tf c2164408Tf5 = holder.c;
                                if (c2164408Tf5 != null) {
                                    C859310Xgc c859310Xgc2 = holder.k;
                                    if (c859310Xgc2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        c859310Xgc2 = null;
                                    }
                                    HotSearchCommentParam hotSearchCommentParam5 = c859310Xgc2.h;
                                    if (hotSearchCommentParam5 != null) {
                                        hotspotParam4 = hotSearchCommentParam5.getHotspotParam();
                                    } else {
                                        hotspotParam4 = null;
                                    }
                                    c2164408Tf5.LJII = hotspotParam4;
                                }
                                C2164408Tf c2164408Tf6 = holder.c;
                                if (c2164408Tf6 != null) {
                                    c2164408Tf6.LIZ(comment10, boolValueOf2, aweme4);
                                }
                                C1042290d7Y c1042290d7Y2 = holder.d;
                                if (c1042290d7Y2 != null) {
                                    C859310Xgc c859310Xgc3 = holder.k;
                                    if (c859310Xgc3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        c859310Xgc3 = null;
                                    }
                                    c1042290d7Y2.LIZIZ(i3, comment10, aweme4, c859310Xgc3.h);
                                }
                                Map<String, Object> map4 = holder.i;
                                C859310Xgc c859310Xgc4 = holder.k;
                                if (c859310Xgc4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    c859310Xgc4 = null;
                                }
                                HotSearchCommentParam hotSearchCommentParam6 = c859310Xgc4.h;
                                String str4 = "";
                                if (hotSearchCommentParam6 == null || (previousPage3 = hotSearchCommentParam6.getPreviousPage()) == null) {
                                    previousPage3 = "";
                                }
                                map4.put("previous_page", previousPage3);
                                C859310Xgc c859310Xgc5 = holder.k;
                                if (c859310Xgc5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    c859310Xgc5 = null;
                                }
                                SortType sortType = c859310Xgc5.f;
                                SortType sortType2 = SortType.MIX;
                                String str5 = "general";
                                if (sortType == sortType2) {
                                    obj2 = "general";
                                } else {
                                    obj2 = "latest";
                                }
                                map4.put("tab_name", obj2);
                                String cid5 = comment9.getCid();
                                if (cid5 == null) {
                                    cid5 = "";
                                }
                                map4.put("comment_id", cid5);
                                String str6 = UGCMonitor.TYPE_VIDEO;
                                if (aweme4 != null) {
                                    aFLambdaS322S0000000_242 = UGCMonitor.TYPE_VIDEO;
                                } else {
                                    aFLambdaS322S0000000_242 = UGCMonitor.TYPE_VIDEO;
                                    str6 = "trending_topic";
                                }
                                map4.put("comment_object", str6);
                                String cid6 = comment9.getCid();
                                if (cid6 == null) {
                                    cid6 = "";
                                }
                                map4.put("reply_comment_id", cid6);
                                User user5 = comment9.getUser();
                                if (user5 == null || (uid4 = user5.getUid()) == null) {
                                    uid4 = "";
                                }
                                map4.put("reply_comment_user_id", uid4);
                                C859310Xgc c859310Xgc6 = holder.k;
                                if (c859310Xgc6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    c859310Xgc6 = null;
                                }
                                HotSearchCommentParam hotSearchCommentParam7 = c859310Xgc6.h;
                                if (hotSearchCommentParam7 == null || (searchParam3 = hotSearchCommentParam7.getSearchParam()) == null) {
                                    searchParam3 = "";
                                }
                                map4.put("search_params", searchParam3);
                                C859310Xgc c859310Xgc7 = holder.k;
                                if (c859310Xgc7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    c859310Xgc7 = null;
                                }
                                HotSearchCommentParam hotSearchCommentParam8 = c859310Xgc7.h;
                                if (hotSearchCommentParam8 == null || (hotspotParam3 = hotSearchCommentParam8.getHotspotParam()) == null) {
                                    hotspotParam3 = "";
                                }
                                map4.put("hotspot_params", hotspotParam3);
                                HashMap<String, String> map5 = holder.j;
                                map5.put("item_rank", ProfileManager.VERSION);
                                C859310Xgc c859310Xgc8 = holder.k;
                                if (c859310Xgc8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    c859310Xgc8 = null;
                                }
                                if (c859310Xgc8.f != sortType2) {
                                    str5 = "latest";
                                }
                                map5.put("tab_name", str5);
                                String cid7 = comment10.getCid();
                                if (cid7 == null) {
                                    cid7 = "";
                                }
                                map5.put("comment_id", cid7);
                                User user6 = comment10.getUser();
                                if (user6 == null || (uid5 = user6.getUid()) == null) {
                                    uid5 = "";
                                }
                                map5.put("comment_user_id", uid5);
                                if (aweme4 == null) {
                                    aFLambdaS322S0000000_242 = AFLambdaS322S0000000_24.get$arr$(475);
                                }
                                map5.put("comment_object", aFLambdaS322S0000000_242.toString());
                                if (aweme4 == null || (aid2 = aweme4.getAid()) == null) {
                                    aid2 = "";
                                }
                                map5.put("group_id", aid2);
                                if (aweme4 == null || (author2 = aweme4.getAuthor()) == null || (uid6 = author2.getUid()) == null) {
                                    uid6 = "";
                                }
                                map5.put("author_id", uid6);
                                map5.put("comment_category", "reply");
                                String cid8 = comment9.getCid();
                                if (cid8 == null) {
                                    cid8 = "";
                                }
                                map5.put("one_level_comment_id", cid8);
                                String cid9 = comment9.getCid();
                                if (cid9 != null) {
                                    str4 = cid9;
                                }
                                map5.put("parent_comment_id", str4);
                                map5.put("parent_position", String.valueOf(i3));
                                map5.put("contain_image", String.valueOf(Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) ? 1 : 0));
                                HotSearchCommentParam hotSearchCommentParam9 = hotSearchCommentListViewModel.h;
                                if (hotSearchCommentParam9 != null && (previousPage4 = hotSearchCommentParam9.getPreviousPage()) != null) {
                                    map5.put("previous_page", previousPage4);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.itemView, new View.OnLongClickListener() { // from class: X.08Q1
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            return LIZ(this, view);
                                        }
                                        OperateMonitor.onLongClick(view, C08Q1.class.getName());
                                        return LIZ(this, view);
                                    }

                                    public static boolean LIZ(C08Q1 c08q1, View view) {
                                        String simpleName;
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",3,");
                                                sb.append(c08q1.toString());
                                                sb.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$9", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        holder.h2(comment10);
                                        holder.i2("tap_comment", null);
                                        if (Boolean.TRUE != null) {
                                            return true;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }
                                });
                                C1053320dPL c1053320dPL3 = holder.a;
                                if (c1053320dPL3 != null) {
                                    c1053320dPL3.LIZIZ(new ALambdaS529S0200000_4(holder, comment10, 68));
                                }
                                View itemView6 = holder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView6, "itemView");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView6, new ACListenerS16S0400000_24(itemView6, comment9, aweme4, holder, 9));
                                TextView textView = holder.f;
                                if (textView != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0400000_24(textView, comment9, aweme4, holder, 10));
                                }
                                TextView textView2 = holder.g;
                                if (textView2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0400000_24(textView2, comment9, aweme4, holder, 11));
                                }
                                final TextView textView3 = holder.h;
                                if (textView3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: X.0dmJ
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            ViewEventTracker.onViewClick(view);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view);
                                            } else {
                                                OperateMonitor.onClick(view, ViewOnClickListenerC1067560dmJ.class.getName());
                                                LIZ(this, view);
                                            }
                                        }

                                        public static void LIZ(ViewOnClickListenerC1067560dmJ viewOnClickListenerC1067560dmJ, View view) {
                                            String sentence;
                                            String sentenceId;
                                            HashMap<String, String> logData;
                                            String simpleName = null;
                                            if (!NoDoubleClickUtils.isDoubleClick(textView3)) {
                                                CommentListScene commentListScene = CommentListScene.HOT_SPOT;
                                                Comment comment11 = comment10;
                                                Aweme aweme5 = aweme4;
                                                C859310Xgc c859310Xgc9 = holder.k;
                                                if (c859310Xgc9 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                                    c859310Xgc9 = null;
                                                }
                                                HotSearchCommentParam hotSearchCommentParam10 = c859310Xgc9.h;
                                                if (hotSearchCommentParam10 == null || (sentence = hotSearchCommentParam10.getSentence()) == null) {
                                                    sentence = "";
                                                }
                                                C859310Xgc c859310Xgc10 = holder.k;
                                                if (c859310Xgc10 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                                    c859310Xgc10 = null;
                                                }
                                                HotSearchCommentParam hotSearchCommentParam11 = c859310Xgc10.h;
                                                if (hotSearchCommentParam11 == null || (sentenceId = hotSearchCommentParam11.getSentenceId()) == null) {
                                                    sentenceId = "";
                                                }
                                                CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment11, "click_reply_button", true, aweme5, sentence, sentenceId, null, holder.i);
                                                C1067570dmK c1067570dmK = holder;
                                                HashMap<String, String> map6 = new HashMap<>();
                                                map6.put("click_target", "click_reply");
                                                c1067570dmK.i2("hotspot_discussion_item_click", map6);
                                                C1067570dmK c1067570dmK2 = holder;
                                                c1067570dmK2.getClass();
                                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                C859310Xgc c859310Xgc11 = c1067570dmK2.k;
                                                if (c859310Xgc11 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                                    c859310Xgc11 = null;
                                                }
                                                HotSearchCommentParam hotSearchCommentParam12 = c859310Xgc11.h;
                                                if (hotSearchCommentParam12 != null) {
                                                    logData = hotSearchCommentParam12.getLogData();
                                                } else {
                                                    logData = null;
                                                }
                                                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) logData);
                                                eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
                                                eventMapBuilderNewBuilder.appendParam("enter_method", "click_reply_button");
                                                eventMapBuilderNewBuilder.appendParam("comment_category", "reply");
                                                eventMapBuilderNewBuilder.appendParam("group_id", (String) null);
                                                for (String str7 : ((LinkedHashMap) c1067570dmK2.i).keySet()) {
                                                    eventMapBuilderNewBuilder.appendParam(str7, ((LinkedHashMap) c1067570dmK2.i).get(str7));
                                                }
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder", "mobEnterText", "(Ljava/lang/String;)V", "0");
                                            }
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(viewOnClickListenerC1067560dmJ.toString());
                                                    sb.append(',');
                                                    if (view != null) {
                                                        simpleName = view.getClass().getSimpleName();
                                                    }
                                                    sb.append(simpleName);
                                                    sb.append(',');
                                                    sb.append(strLIZ);
                                                    C0XNL.LIZJ.LIZ(sb.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            ViewUtils.LJIILIIL(holder.itemView, 8);
                        }

                        {
                            Intrinsics.checkNotNullParameter(item, "item");
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            this.a = item;
                            this.b = i;
                            this.c = viewModel;
                        }
                    };
                    RecyclerView recyclerView3 = c1067610dmO.LIZ;
                    if (recyclerView3 != null) {
                        recyclerView3.setAdapter(adapter);
                    }
                }
                if (item.isInserted() && j2().f == SortType.MIX) {
                    DuxTextView duxTextView = this.n;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(0);
                    }
                } else {
                    DuxTextView duxTextView2 = this.n;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(8);
                    }
                }
                h2(aweme, comment2);
                Map<String, Object> map4 = this.l;
                HotSearchCommentParam hotSearchCommentParam4 = j2().h;
                if (hotSearchCommentParam4 == null || (previousPage = hotSearchCommentParam4.getPreviousPage()) == null) {
                    previousPage = "";
                }
                map4.put("previous_page", previousPage);
                SortType sortType = j2().f;
                SortType sortType2 = SortType.MIX;
                String str4 = "general";
                if (sortType == sortType2) {
                    obj = "general";
                } else {
                    obj = "latest";
                }
                map4.put("tab_name", obj);
                map4.put("comment_object", UGCMonitor.TYPE_VIDEO);
                String cid5 = comment2.getCid();
                if (cid5 == null) {
                    cid5 = "";
                }
                map4.put("comment_id", cid5);
                HotFlowCardInfoStruct data4 = item.getData();
                if (data4 == null || (comment8 = data4.getComment()) == null || (cid = comment8.getCid()) == null) {
                    cid = "";
                }
                map4.put("reply_comment_id", cid);
                HotFlowCardInfoStruct data5 = item.getData();
                if (data5 == null || (comment7 = data5.getComment()) == null || (user2 = comment7.getUser()) == null || (uid = user2.getUid()) == null) {
                    uid = "";
                }
                map4.put("reply_comment_user_id", uid);
                HotSearchCommentParam hotSearchCommentParam5 = j2().h;
                if (hotSearchCommentParam5 == null || (searchParam = hotSearchCommentParam5.getSearchParam()) == null) {
                    searchParam = "";
                }
                map4.put("search_params", searchParam);
                HotSearchCommentParam hotSearchCommentParam6 = j2().h;
                if (hotSearchCommentParam6 == null || (hotspotParam = hotSearchCommentParam6.getHotspotParam()) == null) {
                    hotspotParam = "";
                }
                map4.put("hotspot_params", hotspotParam);
                HashMap<String, String> map5 = this.f10420m;
                map5.put("item_rank", "0");
                if (j2().f != sortType2) {
                    str4 = "latest";
                }
                map5.put("tab_name", str4);
                HotFlowCardInfoStruct data6 = item.getData();
                if (data6 == null || (comment6 = data6.getComment()) == null || (cid2 = comment6.getCid()) == null) {
                    cid2 = "";
                }
                map5.put("comment_id", cid2);
                HotFlowCardInfoStruct data7 = item.getData();
                if (data7 == null || (comment5 = data7.getComment()) == null || (user = comment5.getUser()) == null || (uid2 = user.getUid()) == null) {
                    uid2 = "";
                }
                map5.put("comment_user_id", uid2);
                HotFlowCardInfoStruct data8 = item.getData();
                if (data8 == null || data8.getAweme() == null) {
                    aFLambdaS322S0000000_24 = AFLambdaS322S0000000_24.get$arr$(474);
                }
                map5.put("comment_object", aFLambdaS322S0000000_24.toString());
                HotFlowCardInfoStruct data9 = item.getData();
                if (data9 == null || (aweme3 = data9.getAweme()) == null || (aid = aweme3.getAid()) == null) {
                    aid = "";
                }
                map5.put("group_id", aid);
                HotFlowCardInfoStruct data10 = item.getData();
                if (data10 == null || (aweme2 = data10.getAweme()) == null || (author = aweme2.getAuthor()) == null || (uid3 = author.getUid()) == null) {
                    uid3 = "";
                }
                map5.put("author_id", uid3);
                map5.put("comment_category", "original");
                HotFlowCardInfoStruct data11 = item.getData();
                if (data11 == null || (comment4 = data11.getComment()) == null || (cid3 = comment4.getCid()) == null) {
                    cid3 = "";
                }
                map5.put("one_level_comment_id", cid3);
                HotFlowCardInfoStruct data12 = item.getData();
                if (data12 != null && (comment3 = data12.getComment()) != null && (cid4 = comment3.getCid()) != null) {
                    str2 = cid4;
                }
                map5.put("parent_comment_id", str2);
                map5.put("parent_position", String.valueOf(i));
                map5.put("contain_image", String.valueOf(Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 1 : 0));
                HotSearchCommentParam hotSearchCommentParam7 = j2().h;
                if (hotSearchCommentParam7 != null && (previousPage2 = hotSearchCommentParam7.getPreviousPage()) != null) {
                    map5.put("previous_page", previousPage2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.08Pz
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2156008Pz.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC2156008Pz viewOnLongClickListenerC2156008Pz, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC2156008Pz.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSearchCommentContentViewHolder$onBind$5", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSearchCommentContentViewHolder$onBind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC2156008Pz.a.i2(aweme, comment2);
                        viewOnLongClickListenerC2156008Pz.a.m2("tap_comment", null);
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                C1053320dPL c1053320dPL2 = this.a;
                if (c1053320dPL2 != null) {
                    c1053320dPL2.LIZIZ(new ALambdaS279S0300000_4(this, comment2, aweme, 6));
                }
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0400000_24(itemView, comment2, aweme, this, 6));
                TextView textView = this.g;
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0400000_24(textView, comment2, aweme, this, 7));
                }
                if (i == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.itemView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0dmP
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            C1077980e37.LIZ(HotSpotPageState.FIRST_FRAME, true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.itemView.getViewTreeObserver(), this);
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            }
        }
    }
}
