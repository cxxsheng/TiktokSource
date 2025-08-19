package kotlin.jvm.internal;

import X.C1052020dNF;
import X.C1064410dhE;
import X.C1069070dok;
import X.C1069510dpS;
import X.C1082370eAC;
import X.C1897280zMZ;
import X.C817760Vvn;
import android.content.Context;
import android.view.View;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedPostManager;
import com.ss.android.ugc.aweme.comment.service.embed.DefaultCommentEmbedInputController;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactsPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ALambdaS143S0400000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S0400000_24 aLambdaS143S0400000_24) {
        LPPControlSpeedModule lPPControlSpeedModule = (LPPControlSpeedModule) aLambdaS143S0400000_24.l3;
        C1897280zMZ c1897280zMZ = (C1897280zMZ) aLambdaS143S0400000_24.l1;
        lPPControlSpeedModule.LJJJJL((Context) aLambdaS143S0400000_24.l0, ((LongPressPanelCommonItemView) aLambdaS143S0400000_24.l2).getWidth(), c1897280zMZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS143S0400000_24 aLambdaS143S0400000_24) {
        IMShareContactsPresenter iMShareContactsPresenter = (IMShareContactsPresenter) aLambdaS143S0400000_24.l3;
        C1082370eAC c1082370eAC = (C1082370eAC) aLambdaS143S0400000_24.l1;
        final Function2 function2 = (Function2) aLambdaS143S0400000_24.l0;
        final Ref.IntRef intRef = (Ref.IntRef) aLambdaS143S0400000_24.l2;
        iMShareContactsPresenter.LIZIZ(c1082370eAC, "load_miss", new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactsPresenter$loadMissContactsAndFill$1$1$tryLoadAllContacts$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                List<IMContact> unCheckedList = list;
                Intrinsics.checkNotNullParameter(unCheckedList, "unCheckedList");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : unCheckedList) {
                    String singleId = ((IMContact) obj).getSingleId();
                    Object arrayList = linkedHashMap.get(singleId);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(singleId, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((List) entry.getValue()).size() > 1) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap2.keySet();
                if (!setKeySet.isEmpty()) {
                    IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Duplicate singleId found in newList: ");
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(setKeySet, null, null, null, 0, null, null, 63, null));
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                } else {
                    function2.invoke(unCheckedList, Integer.valueOf(intRef.element));
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S0400000_24 aLambdaS143S0400000_24) {
        Long groupId;
        DefaultCommentEmbedInputController defaultCommentEmbedInputController = (DefaultCommentEmbedInputController) ((CommentEmbedPostManager) aLambdaS143S0400000_24.l3).LJI.getValue();
        Comment comment = (Comment) aLambdaS143S0400000_24.l0;
        User user = (User) aLambdaS143S0400000_24.l2;
        CommentMobParameters commentMobParameters = (CommentMobParameters) aLambdaS143S0400000_24.l1;
        defaultCommentEmbedInputController.getClass();
        if (comment != null && (groupId = comment.getGroupId()) != null) {
            long jLongValue = groupId.longValue();
            defaultCommentEmbedInputController.LJFF = comment;
            defaultCommentEmbedInputController.LIZ(String.valueOf(jLongValue), user, commentMobParameters);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS143S0400000_24 aLambdaS143S0400000_24) {
        Map<String, Object> linkedHashMap;
        String authorUid;
        VideoCommentPageParam videoCommentPageParam = C1064410dhE.LIZ((C1069070dok) aLambdaS143S0400000_24.l0).LJIIL;
        if (videoCommentPageParam == null || (linkedHashMap = videoCommentPageParam.getExtra()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = (CommentSharePanelHorSharePanelViewHolder) aLambdaS143S0400000_24.l3;
        CommentLongPressImModel commentLongPressImModel = (CommentLongPressImModel) aLambdaS143S0400000_24.l1;
        View view = (View) aLambdaS143S0400000_24.l2;
        commentSharePanelHorSharePanelViewHolder.getClass();
        if (C1069510dpS.LJI(commentSharePanelHorSharePanelViewHolder, commentLongPressImModel, view, linkedHashMap)) {
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder2 = (CommentSharePanelHorSharePanelViewHolder) aLambdaS143S0400000_24.l3;
            CommentLongPressImModel commentLongPressImModel2 = (CommentLongPressImModel) aLambdaS143S0400000_24.l1;
            commentSharePanelHorSharePanelViewHolder2.LIZ(commentLongPressImModel2.l, commentLongPressImModel2.k, commentLongPressImModel2.f10671m, commentLongPressImModel2.j, "click_share_comment", linkedHashMap);
            ((Set) ((CommentLongPressImModel) aLambdaS143S0400000_24.l1).p.getValue()).add(((CommentLongPressImModel) aLambdaS143S0400000_24.l1).f10671m);
            ((CommentSharePanelHorSharePanelViewHolder) aLambdaS143S0400000_24.l3).LIZLLL(CommentSharePanelHorSharePanelViewHolder.ShareStatus.SEND_MSG_STATE, (CommentLongPressImModel) aLambdaS143S0400000_24.l1, (View) aLambdaS143S0400000_24.l2);
            DuxToast.showText(((View) aLambdaS143S0400000_24.l2).getContext(), C817760Vvn.LJFF(R.string.__res_0x7f117ac9));
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder3 = (CommentSharePanelHorSharePanelViewHolder) aLambdaS143S0400000_24.l3;
            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(((CommentLongPressImModel) aLambdaS143S0400000_24.l1).k);
            String str = ((CommentLongPressImModel) aLambdaS143S0400000_24.l1).j;
            commentSharePanelHorSharePanelViewHolder3.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "comment_long_press");
            String aid = null;
            if (awemeLIZIZ != null) {
                authorUid = awemeLIZIZ.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (awemeLIZIZ != null) {
                aid = awemeLIZIZ.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("panel_type", "long_press");
            eventMapBuilderNewBuilder.appendParam("postscript_type", "share_comment");
            eventMapBuilderNewBuilder.appendParam("button_name", "捎句话");
            eventMapBuilderNewBuilder.appendParam("button_type", "under_portrait");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder", "com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder", "mobShowPostScript", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS143S0400000_24(IMShareContactsPresenter iMShareContactsPresenter, IMShareContactsPresenter iMShareContactsPresenter2, C1082370eAC c1082370eAC, Function2<? super List<IMContact>, ? super Integer, Unit> function2, Ref.IntRef intRef) {
        super(0);
        this.$t = intRef;
        this.l3 = iMShareContactsPresenter;
        this.l1 = iMShareContactsPresenter2;
        this.l0 = c1082370eAC;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0400000_24(C1069070dok c1069070dok, CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder, CommentLongPressImModel commentLongPressImModel, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1069070dok;
        this.l3 = commentSharePanelHorSharePanelViewHolder;
        this.l1 = commentLongPressImModel;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0400000_24(LPPControlSpeedModule lPPControlSpeedModule, C1897280zMZ c1897280zMZ, LongPressPanelCommonItemView longPressPanelCommonItemView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l3 = lPPControlSpeedModule;
        this.l1 = c1897280zMZ;
        this.l2 = longPressPanelCommonItemView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0400000_24(CommentEmbedPostManager commentEmbedPostManager, Comment comment, User user, CommentMobParameters commentMobParameters, int i) {
        super(0);
        this.$t = i;
        this.l3 = commentEmbedPostManager;
        this.l0 = comment;
        this.l2 = user;
        this.l1 = commentMobParameters;
    }
}
