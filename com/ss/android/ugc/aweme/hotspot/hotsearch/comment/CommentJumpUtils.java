package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import X.AbstractC1054570dRM;
import X.C0CVR;
import X.C1051150dLq;
import X.C1052030dNG;
import X.C1053320dPL;
import X.C207520162h;
import X.C2082707z4;
import X.InterfaceC1051180dLt;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotFlowDetail;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ContentComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.UserInfoComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentJumpUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventType, CommentListScene scene, final Comment comment, String source, boolean z, final Aweme aweme, String sentence, String sentenceId, String str, final Map map) {
        Object obj;
        String str2;
        String uid;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        Intrinsics.checkNotNullParameter(sentenceId, "sentenceId");
        final Activity currentActivity = ApplicationHolder.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(comment.getCid(), eventType, 0, scene);
        videoCommentPageParam.setForceOpenReply(z);
        videoCommentPageParam.setForceHideKeyboard(!z);
        videoCommentPageParam.setEnterMethod(source);
        videoCommentPageParam.setEnterFullScreen(false);
        if (map != null) {
            videoCommentPageParam.getMobExtra().putAll(map);
        }
        videoCommentPageParam.setEnterFrom(eventType);
        CommentRoot commentRoot = null;
        if (map != null) {
            obj = map.get("previous_page");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        videoCommentPageParam.setPreviousPage(str2);
        if (str != null) {
            videoCommentPageParam.setInsertCids(str, false, false);
        }
        videoCommentPageParam.setOpenFromType(5);
        videoCommentPageParam.setHeaderDependency(new IHeaderViewDependency() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils$openFullCommentPanel$videoCommentPageParam$1$2
            @Override // com.ss.android.ugc.aweme.comment.IHeaderViewDependency
            public View getCmtHeaderView(LifecycleOwner lifecycleOwner) {
                View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d15d6, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                Aweme aweme2 = aweme;
                Comment comment2 = comment;
                ContentComponent contentComponent = new ContentComponent(viewInflate, true, false, null, 12);
                C1053320dPL c1053320dPL = new C1053320dPL(viewInflate, null);
                CommentViewHolderParam commentViewHolderParam = comment2.getCommentViewHolderParam();
                if (commentViewHolderParam != null) {
                    commentViewHolderParam.setLongComment(Boolean.FALSE);
                    commentViewHolderParam.setFolded(null);
                }
                contentComponent.LIZLLL(aweme2, comment2);
                c1053320dPL.LIZ(comment2);
                User user = comment2.getUser();
                if (user != null) {
                    new UserInfoComponent(viewInflate, null).LIZ(user, null);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kui);
                Context context = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strLIZ = C207520162h.LIZ(comment2.getCreateTime() * 1000, context);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
                textView.setText(strLIZ);
                textView.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(12.0f, UGCMonitor.EVENT_COMMENT));
                return viewInflate;
            }
        });
        User user = comment.getUser();
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        videoCommentPageParam.setAuthorUid(uid);
        videoCommentPageParam.setEnableComment(true);
        videoCommentPageParam.setAdCommentStruct(null);
        videoCommentPageParam.setCommentClose(false);
        videoCommentPageParam.setCommentLimited(false);
        videoCommentPageParam.setCustomColorMode(CommentColorMode.MODE_LIGHT);
        videoCommentPageParam.setCommentCount(comment.getReplyCommentTotal());
        videoCommentPageParam.setCustomHeight(Long.valueOf((long) (ScreenUtil.INSTANCE.getScreenHeight() * 0.73d)));
        String cid = videoCommentPageParam.getCid();
        if (cid != null) {
            videoCommentPageParam.setInsertCids(cid, false, false);
        }
        videoCommentPageParam.setCommentTrackNode(new AbstractC1054570dRM() { // from class: X.02zk
            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
                    }
                }
            }
        });
        videoCommentPageParam.setExternalAbility(new InterfaceC1051180dLt() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils$openFullCommentPanel$videoCommentPageParam$1$5
            @Override // X.InterfaceC1051180dLt
            public final Function1<Boolean, Unit> LJJJJL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C1051150dLq, Unit> LLFZ() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLJIL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C0CVR, Unit> LLLLJ() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLZZIL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> f() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C2082707z4, Unit> LL() {
                return new ALambdaS908S0100000_24(videoCommentPageParam, 506);
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLIIZ() {
                return new ALambdaS855S0100000_24(videoCommentPageParam, 605);
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLZL() {
                return new ALambdaS855S0100000_24(videoCommentPageParam, 606);
            }
        });
        if (aweme != null && aweme.getAid() != null) {
            videoCommentPageParam.getMobExtra().put("is_video_comment_card", ProfileManager.VERSION);
            final C1052030dNG c1052030dNG = new C1052030dNG(aweme, comment, sentence);
            if (c1052030dNG.getGroupId().length() != 0) {
                CommentRoot commentRoot2 = new CommentRoot(c1052030dNG.getGroupId(), "0");
                commentRoot2.setGroupData(c1052030dNG);
                commentRoot2.setGroupDataAccessor(new GroupDataAccessor<C1052030dNG>(c1052030dNG) { // from class: X.0dNJ
                    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                    public final User getGroupAuthor() {
                        Aweme aweme2;
                        C1052030dNG groupData = getGroupData();
                        if (groupData != null && (aweme2 = groupData.LIZ) != null) {
                            return aweme2.getAuthor();
                        }
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                    public final boolean isSelf() {
                        User user2;
                        Comment comment2;
                        C1052030dNG groupData = getGroupData();
                        if (groupData != null && (comment2 = groupData.LIZJ) != null) {
                            user2 = comment2.getUser();
                        } else {
                            user2 = null;
                        }
                        return C10W6.LJIL(user2);
                    }

                    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                    public final long getCommentCount(long j) {
                        Comment comment2;
                        C1052030dNG groupData = getGroupData();
                        if (groupData != null && (comment2 = groupData.LIZJ) != null) {
                            return comment2.getReplyCommentTotal();
                        }
                        return j;
                    }
                });
                Activity currentActivity2 = ApplicationHolder.getCurrentActivity();
                if (currentActivity2 != null) {
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LLIIIL(currentActivity2, comment, commentRoot2, videoCommentPageParam);
                    return;
                }
                return;
            }
            return;
        }
        videoCommentPageParam.setLongPressSupportShareIm(false);
        HotFlowDetail hotFlowDetail = new HotFlowDetail();
        hotFlowDetail.setSentence(sentence);
        hotFlowDetail.setSentenceId(sentenceId);
        String awemeId = comment.getAwemeId();
        if (awemeId != null) {
            str3 = awemeId;
        }
        HotSpotPageGroupData hotSpotPageGroupData = new HotSpotPageGroupData(comment, hotFlowDetail, str3, 0, 0, 0, 48, null);
        if (hotSpotPageGroupData.getGroupId().length() != 0) {
            commentRoot = new CommentRoot(hotSpotPageGroupData.getGroupId(), String.valueOf(comment.getServiceId()));
            commentRoot.setGroupData(hotSpotPageGroupData);
            commentRoot.setGroupDataAccessor(hotSpotPageGroupData.createGroupDataAccessor());
        }
        Activity currentActivity3 = ApplicationHolder.getCurrentActivity();
        if (currentActivity3 == null) {
            return;
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJIILJJIL(currentActivity3, videoCommentPageParam, commentRoot);
    }
}
