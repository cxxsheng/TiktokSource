package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C0CZB;
import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.C963860b53;
import X.InterfaceC1081140e8D;
import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.JxContentManagerOpt;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.CommentManagerModel;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentManagerModel extends ShareChannelModel {
    public int u;
    public int v;
    public final ChannelKey w;
    public final int x;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor
    public final int LJIIIIZZ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.w;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return CommentMangerItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return new SheetAction() { // from class: X.0eDP
            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                return R.drawable.__res_0x7f082dc4;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f114f7a;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f082dc4;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.commentManager.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                boolean z;
                String str;
                List<CoCreatorStruct> list;
                CooperationInfoStruct cooperationInfoStruct;
                List<CoCreatorStruct> list2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                long jAbs = Math.abs(System.currentTimeMillis() - (C1081400e8d.LIZIZ(this.a).getCreateTime() * 1000));
                CommentManagerModel commentManagerModel = this.a;
                Integer numValueOf = null;
                boolean z2 = true;
                if (jAbs >= commentManagerModel.u * 86400000 || ((cooperationInfoStruct = C1081400e8d.LIZIZ(commentManagerModel).cooperationInfo) != null && (list2 = cooperationInfoStruct.coCreators) != null && !list2.isEmpty() && !Intrinsics.areEqual(C1081400e8d.LIZIZ(this.a).getAuthorUid(), AccountProxyService.get().userService().getCurUserId()))) {
                    z = true;
                } else {
                    z = false;
                }
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to("button_type", UGCMonitor.EVENT_COMMENT);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[1] = TuplesKt.to("is_grey", str);
                pairArr[2] = TuplesKt.to("item_id", String.valueOf(C1081400e8d.LIZ(this.a).getAid()));
                pairArr[3] = TuplesKt.to("publish_time", String.valueOf(C1081400e8d.LIZ(this.a).getCreateTime()));
                Integer num = C1081400e8d.LIZ(this.a).duration;
                if (num != null) {
                    numValueOf = Integer.valueOf(num.intValue() / 1000);
                }
                pairArr[4] = TuplesKt.to("video_duration", String.valueOf(numValueOf));
                pairArr[5] = TuplesKt.to("author_id", C1081400e8d.LIZ(this.a).getAuthorUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("content_management_more_popup_button_click", MapsKt__MapsKt.hashMapOf(pairArr), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CommentManagerModel", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.CommentManagerModel$getAction$1", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
                CooperationInfoStruct cooperationInfoStruct2 = C1081400e8d.LIZIZ(this.a).cooperationInfo;
                if (cooperationInfoStruct2 != null && (list = cooperationInfoStruct2.coCreators) != null && !list.isEmpty()) {
                    z2 = false;
                }
                if (!z2 && !Intrinsics.areEqual(C1081400e8d.LIZIZ(this.a).getAuthorUid(), AccountProxyService.get().userService().getCurUserId())) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    duxToastV2.LJFF(topActivity, new DuxToastContent.DuxToastTextContent("被邀请共创的作品暂不支持管理评论"), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                    return;
                }
                if (z) {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Activity topActivity2 = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("视频发布超过");
                    sb.append(this.a.u);
                    sb.append("天，暂不支持管理评论");
                    duxToastV22.LJFF(topActivity2, new DuxToastContent.DuxToastTextContent(StringBuilderCache.release(sb)), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                    return;
                }
                SmartRouter.buildRoute(context, "//comment/manager").open();
                VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(C1081400e8d.LIZ(this.a).getAid(), "", 0, CommentListScene.CHANNEL);
                CommentManagerModel commentManagerModel2 = this.a;
                videoCommentPageParam.setEnterMethod("");
                videoCommentPageParam.setEnterFrom("");
                videoCommentPageParam.setAuthorUid(C1081400e8d.LIZ(commentManagerModel2).getAuthorUid());
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                if (commentServiceLLLL != null) {
                    commentServiceLLLL.LJLIIIL(videoCommentPageParam, C1081400e8d.LIZ(this.a));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(R.string.__res_0x7f114f7a, "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ(R.drawable.__res_0x7f082dcc, Integer.valueOf(R.color.TextPrimary));
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        VideoControl videoControl;
        C963860b53 c963860b53 = JxContentManagerOpt.LIZ;
        if (!JxContentManagerOpt.LIZLLL || ((videoControl = C1081400e8d.LIZ(this).getVideoControl()) != null && videoControl.timerStatus == 0)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.AbstractC1069140dor, X.InterfaceC1064730dhk
    public final void LJ(int i) {
        this.v = i;
    }

    public CommentManagerModel(AbstractC1082920eB5 commonModel) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.p = commonModel;
        this.u = 30;
        this.v = ChannelUiKey.VER_LONG_TYPE.getKey();
        this.w = ChannelKey.commentManager;
        this.x = 3;
    }
}
