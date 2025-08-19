package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C1042290d7Y;
import X.C1053320dPL;
import X.C1440650nU4;
import X.C2164408Tf;
import X.C566000M1r;
import Y.ACListenerS25S0300000_24;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotFlowDetail;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.data.HotSearchCommentDataSource;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.SortType;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSearchHotspotCommentViewHolder extends HotSearchCommentContentViewHolder {
    public final void o2(Comment comment) {
        String sentenceId;
        String sentence;
        String title;
        String string;
        String strIsGray;
        String string2;
        String sentence2;
        HashMap<String, String> logData;
        HotSearchCommentDataSource dataSource;
        EzListAdapter<Object, HotFlowCardItem> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter");
        HotSearchCommentListFragment hotSearchCommentListFragment = ((HotSpotSearchCommentListAdapter) adapter).f10424m;
        FragmentActivity activity = hotSearchCommentListFragment.getActivity();
        if (activity == null) {
            return;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(comment.getGroupIdStr(), "hotspot_discussion", 0, CommentListScene.HOT_SPOT);
        videoCommentPageParam.setLongPanelStrategy("hotspot");
        videoCommentPageParam.setLongPressSupportShareIm(false);
        C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://hotspot/comment");
        HotSearchCommentParam hotSearchCommentParam = j2().h;
        String sentenceId2 = null;
        if (hotSearchCommentParam != null) {
            sentenceId = hotSearchCommentParam.getSentenceId();
        } else {
            sentenceId = null;
        }
        c1440650nU4.LIZLLL("sentence_id", sentenceId);
        HotSearchCommentParam hotSearchCommentParam2 = j2().h;
        if (hotSearchCommentParam2 != null) {
            sentence = hotSearchCommentParam2.getSentence();
        } else {
            sentence = null;
        }
        c1440650nU4.LIZLLL("sentence", sentence);
        HotSearchCommentParam hotSearchCommentParam3 = j2().h;
        if (hotSearchCommentParam3 != null) {
            title = hotSearchCommentParam3.getTitle();
        } else {
            title = null;
        }
        c1440650nU4.LIZLLL(MiPushMessage.KEY_TITLE, title);
        HotSearchCommentParam hotSearchCommentParam4 = j2().h;
        if (hotSearchCommentParam4 != null && (dataSource = hotSearchCommentParam4.getDataSource()) != null) {
            string = dataSource.toString();
        } else {
            string = null;
        }
        c1440650nU4.LIZLLL("data_source", string);
        HotSearchCommentParam hotSearchCommentParam5 = j2().h;
        if (hotSearchCommentParam5 != null) {
            strIsGray = hotSearchCommentParam5.isGray();
        } else {
            strIsGray = null;
        }
        c1440650nU4.LIZLLL("is_gray", strIsGray);
        HotSearchCommentParam hotSearchCommentParam6 = j2().h;
        if (hotSearchCommentParam6 != null && (logData = hotSearchCommentParam6.getLogData()) != null) {
            string2 = logData.toString();
        } else {
            string2 = null;
        }
        c1440650nU4.LIZLLL("log_extra", string2);
        c1440650nU4.LIZLLL("insert_cid", comment.getCid());
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        videoCommentPageParam.setShareImSchema(strLJ);
        HotFlowDetail hotFlowDetail = new HotFlowDetail();
        HotSearchCommentParam hotSearchCommentParam7 = j2().h;
        if (hotSearchCommentParam7 != null) {
            sentence2 = hotSearchCommentParam7.getSentence();
        } else {
            sentence2 = null;
        }
        hotFlowDetail.setSentence(sentence2);
        HotSearchCommentParam hotSearchCommentParam8 = j2().h;
        if (hotSearchCommentParam8 != null) {
            sentenceId2 = hotSearchCommentParam8.getSentenceId();
        }
        hotFlowDetail.setSentenceId(sentenceId2);
        String awemeId = comment.getAwemeId();
        if (awemeId == null) {
            awemeId = "";
        }
        HotSpotCardGroupData hotSpotCardGroupData = new HotSpotCardGroupData(comment, hotFlowDetail, awemeId);
        if (hotSpotCardGroupData.getGroupId().length() == 0) {
            return;
        }
        CommentRoot<?> commentRoot = new CommentRoot<>(hotSpotCardGroupData.getGroupId(), String.valueOf(comment.getServiceId()));
        commentRoot.setGroupData(hotSpotCardGroupData);
        commentRoot.setGroupDataAccessor(hotSpotCardGroupData.createGroupDataAccessor());
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLFFF(activity, hotSearchCommentListFragment, comment, commentRoot, videoCommentPageParam, 0);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final /* bridge */ /* synthetic */ void onBind(HotFlowCardItem hotFlowCardItem, int i, List list) {
        onBind(hotFlowCardItem, i, list);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder
    /* renamed from: l2 */
    public final void onBind(HotFlowCardItem item, int i, List<? extends Object> list) {
        final Comment comment;
        Boolean boolValueOf;
        String previousPage;
        String str;
        String cid;
        String uid;
        String searchParam;
        String hotspotParam;
        String insertReplyCid;
        String insertReplyCid2;
        String insertId;
        String sentence;
        String sentenceId;
        Comment comment2;
        User user;
        Comment comment3;
        UserInfoComponent userInfoComponent;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        HotFlowCardInfoStruct data = item.getData();
        if (data != null && (comment = data.getComment()) != null) {
            ViewUtils.LJIILIIL(this.itemView, 0);
            User user2 = comment.getUser();
            String insertReplyCid3 = null;
            if (user2 != null && (userInfoComponent = this.i) != null) {
                userInfoComponent.LIZ(user2, null);
            }
            ContentComponent contentComponent = this.b;
            if (contentComponent != null) {
                contentComponent.LIZLLL(null, comment);
            }
            C1053320dPL c1053320dPL = this.a;
            if (c1053320dPL != null) {
                boolValueOf = Boolean.valueOf(c1053320dPL.LIZ(comment));
            } else {
                boolValueOf = null;
            }
            C2164408Tf c2164408Tf = this.c;
            if (c2164408Tf != null) {
                c2164408Tf.LIZ(comment, boolValueOf, null);
            }
            C1042290d7Y c1042290d7Y = this.d;
            if (c1042290d7Y != null) {
                c1042290d7Y.LIZIZ(i, comment, null, j2().h);
            }
            C566000M1r c566000M1r = this.e;
            if (c566000M1r != null) {
                c566000M1r.LIZ(item, j2().h, j2().f2445m, j2().g);
            }
            h2(null, comment);
            Map<String, Object> map = this.l;
            HotSearchCommentParam hotSearchCommentParam = j2().h;
            String str2 = "";
            if (hotSearchCommentParam == null || (previousPage = hotSearchCommentParam.getPreviousPage()) == null) {
                previousPage = "";
            }
            map.put("previous_page", previousPage);
            if (j2().f == SortType.MIX) {
                str = "general";
            } else {
                str = "latest";
            }
            map.put("tab_name", str);
            map.put("comment_object", "trending_topic");
            String cid2 = comment.getCid();
            if (cid2 == null) {
                cid2 = "";
            }
            map.put("comment_id", cid2);
            HotFlowCardInfoStruct data2 = item.getData();
            if (data2 == null || (comment3 = data2.getComment()) == null || (cid = comment3.getCid()) == null) {
                cid = "";
            }
            map.put("reply_comment_id", cid);
            HotFlowCardInfoStruct data3 = item.getData();
            if (data3 == null || (comment2 = data3.getComment()) == null || (user = comment2.getUser()) == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            map.put("reply_comment_user_id", uid);
            HotSearchCommentParam hotSearchCommentParam2 = j2().h;
            if (hotSearchCommentParam2 == null || (searchParam = hotSearchCommentParam2.getSearchParam()) == null) {
                searchParam = "";
            }
            map.put("search_params", searchParam);
            HotSearchCommentParam hotSearchCommentParam3 = j2().h;
            if (hotSearchCommentParam3 == null || (hotspotParam = hotSearchCommentParam3.getHotspotParam()) == null) {
                hotspotParam = "";
            }
            map.put("hotspot_params", hotspotParam);
            this.f10420m.put("comment_object", "trending_topic");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.08Q0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08Q0.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08Q0 c08q0, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08q0.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSearchHotspotCommentViewHolder$onBind$3", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSearchHotspotCommentViewHolder$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c08q0.a.o2(comment);
                    c08q0.a.m2("tap_comment", null);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            C1053320dPL c1053320dPL2 = this.a;
            if (c1053320dPL2 != null) {
                c1053320dPL2.LIZIZ(new ALambdaS529S0200000_4(this, comment, 67));
            }
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS25S0300000_24(itemView, comment, this, 20));
            TextView textView = this.g;
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS25S0300000_24(textView, comment, this, 21));
            }
            HotSearchCommentParam hotSearchCommentParam4 = j2().h;
            if (hotSearchCommentParam4 != null) {
                insertReplyCid = hotSearchCommentParam4.getInsertReplyCid();
            } else {
                insertReplyCid = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(insertReplyCid)) {
                HotSearchCommentParam hotSearchCommentParam5 = j2().h;
                if (hotSearchCommentParam5 != null) {
                    insertReplyCid2 = hotSearchCommentParam5.getInsertReplyCid();
                } else {
                    insertReplyCid2 = null;
                }
                if (!Intrinsics.areEqual(insertReplyCid2, "0")) {
                    HotSearchCommentParam hotSearchCommentParam6 = j2().h;
                    if (hotSearchCommentParam6 != null) {
                        insertId = hotSearchCommentParam6.getInsertId();
                    } else {
                        insertId = null;
                    }
                    if (Intrinsics.areEqual(insertId, comment.getCid())) {
                        CommentListScene commentListScene = CommentListScene.HOT_SPOT;
                        HotSearchCommentParam hotSearchCommentParam7 = j2().h;
                        if (hotSearchCommentParam7 == null || (sentence = hotSearchCommentParam7.getSentence()) == null) {
                            sentence = "";
                        }
                        HotSearchCommentParam hotSearchCommentParam8 = j2().h;
                        if (hotSearchCommentParam8 != null && (sentenceId = hotSearchCommentParam8.getSentenceId()) != null) {
                            str2 = sentenceId;
                        }
                        HotSearchCommentParam hotSearchCommentParam9 = j2().h;
                        if (hotSearchCommentParam9 != null) {
                            insertReplyCid3 = hotSearchCommentParam9.getInsertReplyCid();
                        }
                        CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "click_comment", false, null, sentence, str2, insertReplyCid3, this.l);
                    }
                }
            }
        }
    }
}
