package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0ERE;
import X.C0ME3;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1B63;
import X.C1B8J;
import X.C1B8P;
import X.C1BCQ;
import X.C21600819Yt;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.DualDedupStatsComponent;
import com.ss.android.ugc.aweme.c2page.impl.stats.DualDedupStatsApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.InteractiveFeatureHelper;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.ugc.aweme.CoverImprData;
import com.ss.ugc.aweme.ImpressionStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class DualDedupStatsComponent extends C1B8J {
    public final C1B8P b;
    public final CopyOnWriteArrayList<C0ERE> c;
    public final HashSet<String> d;
    public PthreadTimer e;
    public boolean f;
    public int g;
    public volatile C21600819Yt h;

    @Override // X.C1B8J
    public final void onDestroy() {
        C21600819Yt c21600819Yt = this.h;
        if (c21600819Yt != null) {
            c21600819Yt.cancel();
        }
        this.h = null;
        PthreadTimer pthreadTimer = this.e;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.e = null;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [X.19Yt] */
    public final void LJJIIJZLJL() {
        if (this.f && !this.c.isEmpty()) {
            long j = 1000;
            long jLIZLLL = this.b.LIZLLL() * j;
            if (this.c.size() >= this.b.LIZ()) {
                C21600819Yt c21600819Yt = this.h;
                if (c21600819Yt != null) {
                    c21600819Yt.cancel();
                }
                this.h = null;
                jLIZLLL = 0;
            }
            if (this.h == null) {
                this.h = new TransmitTimerTask() { // from class: X.19Yt
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public final void LIZ() {
                        Object objCreateFailure;
                        DualDedupStatsComponent dualDedupStatsComponent = this.b;
                        if (!dualDedupStatsComponent.c.isEmpty() && NetworkUtils.isNetworkAvailable(dualDedupStatsComponent.LJIILIIL().getContext())) {
                            Object objClone = dualDedupStatsComponent.c.clone();
                            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.c2page.impl.stats.DualDedupInfo>");
                            List list = (List) objClone;
                            dualDedupStatsComponent.c.clear();
                            try {
                                DualDedupStatsApi.Companion companion = DualDedupStatsApi.LIZ;
                                int iLIZJ = dualDedupStatsComponent.b.LIZJ();
                                companion.getClass();
                                objCreateFailure = DualDedupStatsApi.Companion.LIZ(iLIZJ, list);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.im.new8.com3.DualDedupStatsComponent", "r", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            BaseResponse baseResponse = (BaseResponse) objCreateFailure;
                            boolean z = true;
                            if (baseResponse != null && baseResponse.status_code == 0) {
                                dualDedupStatsComponent.g = 0;
                            } else {
                                int i = dualDedupStatsComponent.g;
                                if (i < 3) {
                                    dualDedupStatsComponent.g = i + 1;
                                    dualDedupStatsComponent.c.addAll(list);
                                }
                            }
                            StringBuilder sb = new StringBuilder("report: isSuccess:");
                            if (dualDedupStatsComponent.g != 0) {
                                z = false;
                            }
                            sb.append(z);
                            sb.append(", item_count:");
                            sb.append(list.size());
                            Log.d("DualDedupStats", sb.toString());
                        }
                        if (this.b.c.isEmpty()) {
                            DualDedupStatsComponent dualDedupStatsComponent2 = this.b;
                            C21600819Yt c21600819Yt2 = dualDedupStatsComponent2.h;
                            if (c21600819Yt2 != null) {
                                c21600819Yt2.cancel();
                            }
                            dualDedupStatsComponent2.h = null;
                        }
                    }
                };
                if (this.e == null) {
                    this.e = new PthreadTimer("DualDedupStatsComponent");
                }
                PthreadTimer pthreadTimer = this.e;
                Intrinsics.checkNotNull(pthreadTimer);
                pthreadTimer.schedule(this.h, jLIZLLL, this.b.LIZLLL() * j);
            }
        }
    }

    public DualDedupStatsComponent(C1B8P statsConfig) {
        Intrinsics.checkNotNullParameter(statsConfig, "statsConfig");
        this.b = statsConfig;
        this.c = new CopyOnWriteArrayList<>();
        this.d = new HashSet<>();
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.b.LJ()) {
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            Intrinsics.checkNotNull(c0me3LJIILIIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl");
            final C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI = ((C2ComposerImpl) c0me3LJIILIIL).LJI();
            final Function1<InterfaceC551120Lch, Unit> function1 = new Function1<InterfaceC551120Lch, Unit>() { // from class: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.DualDedupStatsComponent$onViewCreated$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC551120Lch interfaceC551120Lch) {
                    String strLJII;
                    InterfaceC551120Lch param = interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(param, "param");
                    C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlow = c2FeedAbsFlowLJI;
                    int i = c2FeedAbsFlow.y;
                    if (i > 0 && i < ((ArrayList) c2FeedAbsFlow.nl1()).size()) {
                        JsonArray jsonArray = new JsonArray();
                        List<Aweme> listNl1 = c2FeedAbsFlowLJI.nl1();
                        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlow2 = c2FeedAbsFlowLJI;
                        List<Aweme> listSubList = ((ArrayList) listNl1).subList(c2FeedAbsFlow2.y, ((ArrayList) c2FeedAbsFlow2.nl1()).size());
                        DualDedupStatsComponent dualDedupStatsComponent = this;
                        for (Aweme aweme : listSubList) {
                            JsonObject jsonObject = new JsonObject();
                            String aid = aweme.getAid();
                            JsonObject jsonObject2 = new JsonObject();
                            InteractiveFeatureHelper interactiveFeatureHelper = InteractiveFeatureHelper.a;
                            jsonObject2.addProperty("v_t", Long.valueOf(InteractiveFeatureHelper.LJI(aweme)));
                            jsonObject2.addProperty("type", Integer.valueOf(aweme.getAwemeType()));
                            jsonObject2.addProperty("aid", InteractiveFeatureHelper.LJII(aweme.authorUserId, aweme.getAuthorUid()));
                            if (aweme.getMusic() == null) {
                                strLJII = "";
                            } else {
                                Music music = aweme.getMusic();
                                Intrinsics.checkNotNull(music);
                                Music music2 = aweme.getMusic();
                                Intrinsics.checkNotNull(music2);
                                strLJII = InteractiveFeatureHelper.LJII(music.getMid(), Long.valueOf(music2.getId()));
                            }
                            jsonObject2.addProperty("mid", strLJII);
                            jsonObject2.addProperty("biz", dualDedupStatsComponent.LJIILIIL().getScene().getValue());
                            jsonObject.add(aid, jsonObject2);
                            jsonArray.add(jsonObject);
                        }
                        if (jsonArray.size() != 0) {
                            param.addClientExtra("unconsume_dual_feature_sequence", jsonArray);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            c2FeedAbsFlowLJI.getClass();
            c2FeedAbsFlowLJI.Il1(new InterfaceC552180LeP<InterfaceC551120Lch, Object, FlowAwemeSet>() { // from class: X.0Le2
                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, InterfaceC551120Lch param) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(param, "param");
                    function1.invoke(param);
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, Object obj) {
                    C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(Object obj, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
                }
            });
        }
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJII(new C1BCQ() { // from class: X.14uC
                @Override // X.C1BCQ
                public final void LIZ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void LIZIZ(C2ItemViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1BCQ
                public final void LIZJ(RecyclerView.ViewHolder vh) {
                    C2ItemViewHolder c2ItemViewHolder;
                    C1B9D c1b9d;
                    Aweme aweme;
                    List<Long> list;
                    List<Long> list2;
                    List<Long> list3;
                    List<Long> list4;
                    List<Long> list5;
                    List<Long> list6;
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    List<Long> list7 = null;
                    if ((vh instanceof C2ItemViewHolder) && (c2ItemViewHolder = (C2ItemViewHolder) vh) != null) {
                        C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                        if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null && !this.LIZ.d.contains(aweme.getAid())) {
                            this.LIZ.d.add(aweme.getAid());
                            CopyOnWriteArrayList<C0ERE> copyOnWriteArrayList = this.LIZ.c;
                            String groupId = aweme.getGroupId();
                            String aid = aweme.getAid();
                            ImpressionStruct impressionStruct = aweme.impressionData;
                            if (impressionStruct != null) {
                                list = impressionStruct.groupIdListA;
                                list2 = impressionStruct.groupIdListB;
                                list3 = impressionStruct.groupIdListC;
                                list4 = impressionStruct.similarIdListA;
                                list5 = impressionStruct.similarIdListB;
                            } else {
                                list = null;
                                list2 = null;
                                list3 = null;
                                list4 = null;
                                list5 = null;
                            }
                            CoverImprData coverImprData = aweme.coverImprData;
                            if (coverImprData != null) {
                                list6 = coverImprData.coverGroupIdListA;
                                list7 = coverImprData.coverGroupIdListB;
                            } else {
                                list6 = null;
                            }
                            copyOnWriteArrayList.add(new Object(groupId, aid, list, list2, list3, list4, list5, list6, list7, Long.valueOf(System.currentTimeMillis())) { // from class: X.0ERE

                                @SerializedName("gid")
                                public final String LIZ;

                                @SerializedName("item_id")
                                public final String LIZIZ;

                                @SerializedName("group_id_list_a")
                                public final List<Long> LIZJ;

                                @SerializedName("group_id_list_b")
                                public final List<Long> LIZLLL;

                                @SerializedName("group_id_list_c")
                                public final List<Long> LJ;

                                @SerializedName("sim_id_list_0")
                                public final List<Long> LJFF;

                                @SerializedName("sim_id_list_1")
                                public final List<Long> LJI;

                                @SerializedName("cover_group_id_list_a")
                                public final List<Long> LJII;

                                @SerializedName("cover_group_id_list_b")
                                public final List<Long> LJIIIIZZ;

                                @SerializedName("show_time")
                                public final Long LJIIIZ;

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C0ERE)) {
                                        return false;
                                    }
                                    C0ERE c0ere = (C0ERE) obj;
                                    return Intrinsics.areEqual(this.LIZ, c0ere.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ere.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ere.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ere.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ere.LJ) && Intrinsics.areEqual(this.LJFF, c0ere.LJFF) && Intrinsics.areEqual(this.LJI, c0ere.LJI) && Intrinsics.areEqual(this.LJII, c0ere.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0ere.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0ere.LJIIIZ);
                                }

                                public final int hashCode() {
                                    String str = this.LIZ;
                                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                                    String str2 = this.LIZIZ;
                                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                                    List<Long> list8 = this.LIZJ;
                                    int iHashCode3 = (iHashCode2 + (list8 == null ? 0 : list8.hashCode())) * 31;
                                    List<Long> list9 = this.LIZLLL;
                                    int iHashCode4 = (iHashCode3 + (list9 == null ? 0 : list9.hashCode())) * 31;
                                    List<Long> list10 = this.LJ;
                                    int iHashCode5 = (iHashCode4 + (list10 == null ? 0 : list10.hashCode())) * 31;
                                    List<Long> list11 = this.LJFF;
                                    int iHashCode6 = (iHashCode5 + (list11 == null ? 0 : list11.hashCode())) * 31;
                                    List<Long> list12 = this.LJI;
                                    int iHashCode7 = (iHashCode6 + (list12 == null ? 0 : list12.hashCode())) * 31;
                                    List<Long> list13 = this.LJII;
                                    int iHashCode8 = (iHashCode7 + (list13 == null ? 0 : list13.hashCode())) * 31;
                                    List<Long> list14 = this.LJIIIIZZ;
                                    int iHashCode9 = (iHashCode8 + (list14 == null ? 0 : list14.hashCode())) * 31;
                                    Long l = this.LJIIIZ;
                                    return iHashCode9 + (l != null ? l.hashCode() : 0);
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("DualDedupInfo(gid=");
                                    sb.append(this.LIZ);
                                    sb.append(", itemId=");
                                    sb.append(this.LIZIZ);
                                    sb.append(", groupIdListA=");
                                    sb.append(this.LIZJ);
                                    sb.append(", groupIdListB=");
                                    sb.append(this.LIZLLL);
                                    sb.append(", groupIdListC=");
                                    sb.append(this.LJ);
                                    sb.append(", simIdList0=");
                                    sb.append(this.LJFF);
                                    sb.append(", simIdList1=");
                                    sb.append(this.LJI);
                                    sb.append(", coverGroupIdListA=");
                                    sb.append(this.LJII);
                                    sb.append(", coverGroupIdListB=");
                                    sb.append(this.LJIIIIZZ);
                                    sb.append(", showTime=");
                                    sb.append(this.LJIIIZ);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = groupId;
                                    this.LIZIZ = aid;
                                    this.LIZJ = list;
                                    this.LIZLLL = list2;
                                    this.LJ = list3;
                                    this.LJFF = list4;
                                    this.LJI = list5;
                                    this.LJII = list6;
                                    this.LJIIIIZZ = list7;
                                    this.LJIIIZ = l;
                                }
                            });
                            this.LIZ.LJJIIJZLJL();
                        }
                    }
                }

                @Override // X.C1BCQ
                public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }
            });
        }
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 107));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C1229680hzn.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 108));
    }
}
