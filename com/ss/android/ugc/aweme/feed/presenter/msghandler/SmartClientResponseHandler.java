package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C0G0D;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C1021120cZP;
import X.C1021150cZS;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import android.text.TextUtils;
import com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class SmartClientResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        String string;
        Integer numValueOf;
        int i;
        String string2;
        String string3;
        String nickname;
        String nickname2;
        String nickname3;
        String nickname4;
        String nickname5;
        String nickname6;
        String nickname7;
        Aweme aweme;
        C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
        C1020630cYc c1020630cYcLIZIZ = interfaceC1020340cY9.LIZIZ();
        FeedItemList feedItemList = c1020750cYoRequest.LIZ;
        if (c1020630cYcLIZIZ.getData() != null && c1020630cYcLIZIZ.getListQueryType() == 4) {
            int i2 = c1020630cYcLIZIZ.o;
            if (i2 == 2) {
                if (feedItemList != null && feedItemList.getLogPb() != null) {
                    RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
                    LogPbBean logPb = feedItemList.getLogPb();
                    Intrinsics.checkNotNull(logPb);
                    String imprId = logPb.getImprId();
                    recommendFeedAIHelper.getClass();
                    if (imprId != null) {
                        RecommendFeedAIHelper.LJIIJJI.add(imprId);
                    }
                }
                Intrinsics.checkNotNull(feedItemList);
                if (feedItemList.getPitayaType() != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FeedFetchModel - handleQueryType one: server return pitayaType = ");
                    sb.append(feedItemList.getPitayaType());
                    sb.append("is error ");
                    System.out.print((Object) StringBuilderCache.release(sb));
                }
                RecommendFeedAIHelper recommendFeedAIHelper2 = RecommendFeedAIHelper.LIZ;
                FeedItemList data = c1020630cYcLIZIZ.getData();
                Intrinsics.checkNotNull(data);
                List currentItems = C0G0D.LIZIZ(data.getItems());
                List loadMoreItems = C0G0D.LIZIZ(feedItemList.getItems());
                recommendFeedAIHelper2.getClass();
                Intrinsics.checkNotNullParameter(currentItems, "currentItems");
                Intrinsics.checkNotNullParameter(loadMoreItems, "loadMoreItems");
                if (!SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
                    System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：isOpenRecommendFeedLoadMoreAI = false");
                }
                C1021120cZP c1021120cZP = RecommendFeedAIHelper.LIZLLL;
                if (c1021120cZP != null && c1021120cZP.LIZIZ != null) {
                    int size = currentItems.size();
                    boolean z = false;
                    int i3 = 0;
                    int i4 = -1;
                    while (true) {
                        string = null;
                        if (i3 >= size) {
                            break;
                        }
                        String aid = ((Aweme) currentItems.get(i3)).getAid();
                        if (aid != null) {
                            C1021120cZP c1021120cZP2 = RecommendFeedAIHelper.LIZLLL;
                            if (c1021120cZP2 != null && (aweme = c1021120cZP2.LIZIZ) != null) {
                                string = aweme.getAid();
                            }
                            if (TextUtils.equals(aid, string)) {
                                i4 = i3;
                            }
                        }
                        i3++;
                    }
                    if (i4 == -1) {
                        System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：decisionPosition == -1 error");
                    } else if (i4 + 2 >= currentItems.size()) {
                        System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：(decisionPosition + 2) >= currentItems.size  addall");
                    } else {
                        C1021120cZP c1021120cZP3 = RecommendFeedAIHelper.LIZLLL;
                        if (c1021120cZP3 == null || i4 != c1021120cZP3.LIZ) {
                            StringBuilder sb2 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：decisionPosition = ");
                            sb2.append(i4);
                            sb2.append(" , refreshDecisionResultFeed.position = ");
                            C1021120cZP c1021120cZP4 = RecommendFeedAIHelper.LIZLLL;
                            if (c1021120cZP4 != null) {
                                numValueOf = Integer.valueOf(c1021120cZP4.LIZ);
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            sb2.append(" warn");
                            System.out.print((Object) sb2.toString());
                        }
                        C1021120cZP c1021120cZP5 = RecommendFeedAIHelper.LIZJ;
                        if (c1021120cZP5 != null) {
                            i = c1021120cZP5.LIZ;
                        } else {
                            i = -1;
                        }
                        System.out.print((Object) ("SmartClientHelper - handleRefreshDecisionResult：currentPosition = " + i + " ,decisionPosition = " + i4));
                        if (i == -1) {
                            System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：currentPosition == -1 error");
                        }
                        int size2 = currentItems.size();
                        int i5 = -1;
                        while (i4 < size2) {
                            C1021150cZS c1021150cZS = RecommendFeedAIHelper.LJII.get(((Aweme) currentItems.get(i4)).getAid());
                            if (c1021150cZS == null) {
                                StringBuilder sb3 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：recommendFeedRecordEntry == null, aid = ");
                                sb3.append(((Aweme) currentItems.get(i4)).getAid());
                                sb3.append(" , ");
                                User author = ((Aweme) currentItems.get(i4)).getAuthor();
                                if (author != null) {
                                    nickname7 = author.getNickname();
                                } else {
                                    nickname7 = null;
                                }
                                sb3.append(nickname7);
                                sb3.append(" ,i = ");
                                sb3.append(i4);
                                sb3.append(" error");
                                System.out.print((Object) sb3.toString());
                            } else if (c1021150cZS.LIZ) {
                                if (SmartClientExperiment.isOpenDeleteIndexSetting()) {
                                    i5 = i4 + 2;
                                    StringBuilder sb4 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：OpenDeleteIndex(+2), aid = ");
                                    sb4.append(((Aweme) currentItems.get(i4)).getAid());
                                    sb4.append(" , ");
                                    User author2 = ((Aweme) currentItems.get(i4)).getAuthor();
                                    if (author2 != null) {
                                        nickname6 = author2.getNickname();
                                    } else {
                                        nickname6 = null;
                                    }
                                    sb4.append(nickname6);
                                    sb4.append(" ,i = ");
                                    sb4.append(i4);
                                    sb4.append(" ,deleteIndex = ");
                                    sb4.append(i5);
                                    System.out.print((Object) sb4.toString());
                                } else if (i == -1) {
                                    i5 = i4 + 2;
                                    StringBuilder sb5 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：currentPosition == -1(+2), aid = ");
                                    sb5.append(((Aweme) currentItems.get(i4)).getAid());
                                    sb5.append(" , ");
                                    User author3 = ((Aweme) currentItems.get(i4)).getAuthor();
                                    if (author3 != null) {
                                        nickname5 = author3.getNickname();
                                    } else {
                                        nickname5 = null;
                                    }
                                    sb5.append(nickname5);
                                    sb5.append(" ,i = ");
                                    sb5.append(i4);
                                    sb5.append("  ,deleteIndex = ");
                                    sb5.append(i5);
                                    System.out.print((Object) sb5.toString());
                                } else if (i == i4) {
                                    i5 = i4 + 2;
                                    StringBuilder sb6 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：currentPosition == deleteIndex(+2), aid = ");
                                    sb6.append(((Aweme) currentItems.get(i4)).getAid());
                                    sb6.append(" , ");
                                    User author4 = ((Aweme) currentItems.get(i4)).getAuthor();
                                    if (author4 != null) {
                                        nickname4 = author4.getNickname();
                                    } else {
                                        nickname4 = null;
                                    }
                                    sb6.append(nickname4);
                                    sb6.append(" ,i = ");
                                    sb6.append(i4);
                                    sb6.append(" ,deleteIndex = ");
                                    sb6.append(i5);
                                    System.out.print((Object) sb6.toString());
                                } else if (i < i4) {
                                    if (i4 - i >= 1) {
                                        i5 = i4 + 1;
                                        StringBuilder sb7 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：  deleteIndex - currentPosition == 1(+1), aid = ");
                                        sb7.append(((Aweme) currentItems.get(i4)).getAid());
                                        sb7.append(" , ");
                                        User author5 = ((Aweme) currentItems.get(i4)).getAuthor();
                                        if (author5 != null) {
                                            nickname3 = author5.getNickname();
                                        } else {
                                            nickname3 = null;
                                        }
                                        sb7.append(nickname3);
                                        sb7.append(" ,i = ");
                                        sb7.append(i4);
                                        sb7.append(" ,deleteIndex = ");
                                        sb7.append(i5);
                                        System.out.print((Object) sb7.toString());
                                    } else {
                                        i5 = i4 + 2;
                                        StringBuilder sb8 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：  deleteIndex - currentPosition <= 0(+2), aid = ");
                                        sb8.append(((Aweme) currentItems.get(i4)).getAid());
                                        sb8.append(" , ");
                                        User author6 = ((Aweme) currentItems.get(i4)).getAuthor();
                                        if (author6 != null) {
                                            nickname2 = author6.getNickname();
                                        } else {
                                            nickname2 = null;
                                        }
                                        sb8.append(nickname2);
                                        sb8.append(" ,i = ");
                                        sb8.append(i4);
                                        sb8.append(" ,deleteIndex = ");
                                        sb8.append(i5);
                                        System.out.print((Object) sb8.toString());
                                    }
                                } else {
                                    i5 = i + 2;
                                    StringBuilder sb9 = new StringBuilder("SmartClientHelper - handleRefreshDecisionResult：  currentPosition > deleteIndex <= 0(currentIndex+2), aid = ");
                                    sb9.append(((Aweme) currentItems.get(i4)).getAid());
                                    sb9.append(" , ");
                                    User author7 = ((Aweme) currentItems.get(i4)).getAuthor();
                                    if (author7 != null) {
                                        nickname = author7.getNickname();
                                    } else {
                                        nickname = null;
                                    }
                                    sb9.append(nickname);
                                    sb9.append(" ,i = ");
                                    sb9.append(i4);
                                    sb9.append(" ,deleteIndex = ");
                                    sb9.append(i5);
                                    System.out.print((Object) sb9.toString());
                                }
                            }
                            i4++;
                        }
                        if (i5 == -1) {
                            System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：deleteIndex == -1 error");
                        } else if (i5 >= currentItems.size()) {
                            System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：deleteIndex >= currentItems.size addAll");
                        } else {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            Aweme aweme2 = (Aweme) currentItems.get(i5);
                            Iterator it = currentItems.iterator();
                            while (it.hasNext()) {
                                Aweme aweme3 = (Aweme) it.next();
                                if (TextUtils.equals(aweme2.getAid(), aweme3.getAid())) {
                                    z = true;
                                } else if (z) {
                                }
                                String str = "";
                                if (aweme3.isAd()) {
                                    String aid2 = aweme3.getAid();
                                    if (aid2 != null) {
                                        str = aid2;
                                    }
                                    arrayList2.add(str);
                                } else if (aweme3.isLive()) {
                                    String aid3 = aweme3.getAid();
                                    if (aid3 != null) {
                                        str = aid3;
                                    }
                                    arrayList3.add(str);
                                } else {
                                    String aid4 = aweme3.getAid();
                                    if (aid4 != null) {
                                        str = aid4;
                                    }
                                    arrayList.add(str);
                                }
                                RecommendFeedAIHelper.LJIIJ.put(aweme3.getAid(), aweme3.getAid());
                                System.out.print((Object) ("SmartClientHelper - handleRefreshDecisionResult：delete video aid = " + aweme3.getAid() + " ,desc = " + aweme3.getDesc()));
                                it.remove();
                            }
                            if (arrayList.size() <= 0) {
                                string2 = null;
                            } else {
                                string2 = arrayList.toString();
                            }
                            if (arrayList3.size() <= 0) {
                                string3 = null;
                            } else {
                                string3 = arrayList3.toString();
                            }
                            if (arrayList2.size() > 0) {
                                string = arrayList2.toString();
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("normal_video", string2);
                            eventMapBuilderNewBuilder.appendParam("normal_video_count", arrayList.size());
                            eventMapBuilderNewBuilder.appendParam("live_video", string3);
                            eventMapBuilderNewBuilder.appendParam("live_video_count", arrayList3.size());
                            eventMapBuilderNewBuilder.appendParam("ad_video", string);
                            eventMapBuilderNewBuilder.appendParam("ad_video_count", arrayList2.size());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("smart_client_delete_aweme", eventMapBuilderNewBuilder.builder(), "com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper", "com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper", "handleRefreshAndDropDecisionResult", "(Ljava/util/List;Ljava/util/List;)V", "0");
                            System.out.print((Object) ("SmartClientHelper - handleRefreshDecisionResult：delete - normal_video = " + string2 + " , live_video = " + string3 + " , ad_video = " + string));
                        }
                    }
                } else {
                    System.out.print((Object) "SmartClientHelper - handleRefreshDecisionResult：refreshDecisionResultFeed == null || refreshDecisionResultFeed?.aweme == null");
                }
            } else if (i2 == 1) {
                if (feedItemList != null && feedItemList.getLogPb() != null) {
                    RecommendFeedAIHelper recommendFeedAIHelper3 = RecommendFeedAIHelper.LIZ;
                    LogPbBean logPb2 = feedItemList.getLogPb();
                    Intrinsics.checkNotNull(logPb2);
                    String imprId2 = logPb2.getImprId();
                    recommendFeedAIHelper3.getClass();
                    if (imprId2 != null) {
                        RecommendFeedAIHelper.LJIIJJI.add(imprId2);
                    }
                }
                Intrinsics.checkNotNull(feedItemList);
                if (feedItemList.getPitayaType() != 1) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("FeedFetchModel - handleQueryType two: server return pitayaType = ");
                    sb10.append(feedItemList.getPitayaType());
                    sb10.append("is error ");
                    System.out.print((Object) StringBuilderCache.release(sb10));
                } else {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("FeedFetchModel - handleQueryType two: server return pitayaType = ");
                    sb11.append(feedItemList.getPitayaType());
                    System.out.print((Object) StringBuilderCache.release(sb11));
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
