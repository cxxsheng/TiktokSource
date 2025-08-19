package com.ss.android.ugc.aweme.forward.comment.longpress.item;

import X.C1035760cx1;
import X.C1044620dBJ;
import X.C1052020dNF;
import X.C1067330dlw;
import X.C1067350dly;
import X.C1084430eDW;
import X.C1093580eSH;
import X.InterfaceC1050680dL5;
import X.InterfaceC1064770dho;
import X.InterfaceC1214770hbk;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.forward.share.DisableReason;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class ForwardAsStoryActionItem extends CommentLongPressItemModel implements InterfaceC1064770dho {

    /* renamed from: m, reason: collision with root package name */
    public final C1067350dly f10250m;

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "forward_comment_as_story";
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082bc3, R.color.TextReverse, this.j.LJFF);
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        return C1093580eSH.LIZIZ.LIZJ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final int[] LJIJ() {
        float f = 24;
        return new int[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))};
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJIJI() {
        if (!C1093580eSH.LIZIZ.getCommonService().LJIIIIZZ()) {
            return false;
        }
        return !r1.LIZJ().LIZ(C1052020dNF.LIZIZ(this.j.LJI), this.j.LJIIIIZZ).LIZ;
    }

    @Override // X.InterfaceC1064770dho
    public final LightenImageRequestBuilder LIZIZ() {
        String str;
        List<String> urlList;
        UrlModel avatarThumb = AccountProxyService.get().userService().getCurUser().getAvatarThumb();
        if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
            str = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        ScaleType scaleType = ScaleType.FIT_CENTER;
        lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f084242;
        lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
        lightenImageRequestBuilderLoad.LJIILL = R.drawable.__res_0x7f084242;
        lightenImageRequestBuilderLoad.LJIJ = scaleType;
        return lightenImageRequestBuilderLoad;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        int size;
        List<CommentImageStruct> imageList;
        Comment comment = this.j.LJIIIIZZ;
        if (comment != null && (imageList = comment.getImageList()) != null) {
            size = imageList.size();
        } else {
            size = 0;
        }
        if (size > 1) {
            return false;
        }
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.getCommonService().LJIIIIZZ()) {
            boolean zLIZLLL = c1093580eSH.LIZJ().LIZLLL(C1052020dNF.LIZIZ(this.j.LJI));
            if (ABManager.getInstance().getBooleanValue(true, "forward_comment_entrance_landscape_check", 31744, true)) {
                if (!zLIZLLL) {
                    return false;
                }
                CommentService.LIZ.getClass();
                if (!CommentServiceImpl.LLLL().LJJLIIIJJI(this.j.LJIIJJI)) {
                    return false;
                }
                return true;
            }
            return zLIZLLL;
        }
        if (XrtcProxyServiceImpl.LJJIJ().LJIIJJI() || XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            return false;
        }
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ()) {
            return false;
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.j.LJI);
        Comment comment2 = this.j.LJIIIIZZ;
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LJJLIIIJJI(this.j.LJIIJJI) || !c1093580eSH.LIZJ().LJ(awemeLIZIZ, comment2)) {
            return false;
        }
        return true;
    }

    public final void LJJIII() {
        String str;
        String str2;
        String aid;
        final Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.j.LJI);
        CommentActionParams commentActionParams = this.j;
        final Comment comment = commentActionParams.LJIIIIZZ;
        if (comment == null) {
            return;
        }
        final C1067350dly c1067350dly = this.f10250m;
        final FragmentActivity context = commentActionParams.LJFF;
        final String str3 = commentActionParams.LJIIIZ;
        CommentActionParams.ShareDialogShowFrom shareDialogShowFrom = commentActionParams.LJIJ;
        c1067350dly.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (shareDialogShowFrom == CommentActionParams.ShareDialogShowFrom.LONG_PRESS) {
            str = "comment_long_press_panel";
        } else if (shareDialogShowFrom == CommentActionParams.ShareDialogShowFrom.COMMENT_ASIDE_SHARE) {
            str = "beside_comment";
        } else {
            str = "unknown";
        }
        Pair[] pairArr = new Pair[3];
        boolean z = false;
        pairArr[0] = TuplesKt.to("share_to_story_enter_method", str);
        String str4 = "";
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("share_to_story_enter_from", str2);
        if (awemeLIZIZ != null && (aid = awemeLIZIZ.getAid()) != null) {
            str4 = aid;
        }
        pairArr[2] = TuplesKt.to("share_group_id", str4);
        final Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        Bitmap bitmapLIZJ = null;
        c1067350dly.LIZIZ = null;
        if (C1067330dlw.LIZ(comment) != null) {
            z = true;
        }
        c1067350dly.LIZJ = z;
        if (awemeLIZIZ != null) {
            if (z) {
                InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
                if (interfaceC1214770hbkLIZ != null) {
                    bitmapLIZJ = interfaceC1214770hbkLIZ.LIZJ(C1067330dlw.LIZ(comment));
                }
                if (bitmapLIZJ != null) {
                    CrashlyticsWrapper.log(4, "ForwardCommentAsStoryPresenter", "forward comment: use preloaded image");
                    c1067350dly.LIZIZ = bitmapLIZJ;
                    c1067350dly.LIZ(context, comment, awemeLIZIZ, str3, mapMapOf);
                    return;
                }
                CrashlyticsWrapper.log(4, "ForwardCommentAsStoryPresenter", "forward comment: try download image");
                String strLIZIZ = C1067330dlw.LIZIZ(comment);
                if (strLIZIZ == null) {
                    return;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
                lightenImageRequestBuilderLoad.LIZLLL = c1067350dly.LIZ;
                lightenImageRequestBuilderLoad.callerId(UGCMonitor.EVENT_COMMENT);
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0dlx
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        CrashlyticsWrapper.log(6, "ForwardCommentAsStoryPresenter", "forward comment: download image failed, use low quality image");
                        c1067350dly.LIZ(context, comment, awemeLIZIZ, str3, mapMapOf);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        CrashlyticsWrapper.log(4, "ForwardCommentAsStoryPresenter", "forward comment: download image successfully");
                        c1067350dly.LIZIZ = bitmap;
                        InterfaceC1214770hbk interfaceC1214770hbkLIZ2 = Lighten.LIZ();
                        if (interfaceC1214770hbkLIZ2 != null) {
                            interfaceC1214770hbkLIZ2.LJ(bitmap, C1067330dlw.LIZ(comment));
                        }
                        c1067350dly.LIZ(context, comment, awemeLIZIZ, str3, mapMapOf);
                    }
                });
                return;
            }
            c1067350dly.LIZ(context, comment, awemeLIZIZ, str3, mapMapOf);
        }
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
        String aid;
        String authorUid;
        String cid;
        String strLIZ;
        Object objValueOf;
        Integer numValueOf;
        User user;
        String uid;
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.j.LJI);
        Comment comment = this.j.LJIIIIZZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "comment_share");
        String str = "";
        if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (awemeLIZIZ == null || (authorUid = awemeLIZIZ.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (comment == null || (cid = comment.getCid()) == null) {
            cid = "";
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (comment == null || (strLIZ = C1035760cx1.LIZ(comment)) == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("share_comment_type", strLIZ);
        if (comment == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(comment.getDiggCount());
        }
        eventMapBuilderNewBuilder.appendParam("comment_like_cnt", objValueOf);
        if (comment != null && (user = comment.getUser()) != null && (uid = user.getUid()) != null) {
            str = uid;
        }
        eventMapBuilderNewBuilder.appendParam("share_comment_to_user_id", str);
        if (comment != null) {
            numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_user_comment", numValueOf);
        eventMapBuilderNewBuilder.appendParam("share_to_story_type", C1093580eSH.LIZIZ.LJFF().LJIIIIZZ(awemeLIZIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_to_diary", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.comment.statistics.ForwardCommentStatistics", "com.ss.android.ugc.aweme.forward.comment.statistics.ForwardCommentStatistics", "mobForwardAsStoryItemShow", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        String aid;
        String authorUid;
        String cid;
        String strLIZ;
        Object objValueOf;
        Integer numValueOf;
        User user;
        String uid;
        super.LJJ(i);
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.getCommonService().LJIIIIZZ()) {
            C1084430eDW c1084430eDWLIZ = c1093580eSH.LIZJ().LIZ(C1052020dNF.LIZIZ(this.j.LJI), this.j.LJIIIIZZ);
            if (c1084430eDWLIZ.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("perform click comment long press item: ");
                sb.append("forward_comment_as_story");
                CrashlyticsWrapper.log(4, "forward_comment_as_story", StringBuilderCache.release(sb));
                if (!NetworkUtils.isNetworkAvailable(this.j.LJFF)) {
                    DmtToast.makeNeutralToast(this.j.LJFF, DisableReason.NETWORK_ERROR.getReason()).show();
                    return;
                }
                LJJIII();
            } else {
                DmtToast.makeNeutralToast(this.j.LJFF, c1084430eDWLIZ.LIZIZ.getReason()).show();
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("perform click comment long press item: ");
            sb2.append("forward_comment_as_story");
            CrashlyticsWrapper.log(4, "forward_comment_as_story", StringBuilderCache.release(sb2));
            LJJIII();
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(this.j.LJI);
        Comment comment = this.j.LJIIIIZZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "comment_share");
        String str = "";
        if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (awemeLIZIZ == null || (authorUid = awemeLIZIZ.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (comment == null || (cid = comment.getCid()) == null) {
            cid = "";
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (comment == null || (strLIZ = C1035760cx1.LIZ(comment)) == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("share_comment_type", strLIZ);
        if (comment == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(comment.getDiggCount());
        }
        eventMapBuilderNewBuilder.appendParam("comment_like_cnt", objValueOf);
        if (comment != null && (user = comment.getUser()) != null && (uid = user.getUid()) != null) {
            str = uid;
        }
        eventMapBuilderNewBuilder.appendParam("share_comment_to_user_id", str);
        if (comment != null) {
            numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_user_comment", numValueOf);
        eventMapBuilderNewBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(awemeLIZIZ));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        c1093580eSH.LJFF().cacheMob(null, mapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.forward.comment.statistics.ForwardCommentStatistics", "com.ss.android.ugc.aweme.forward.comment.statistics.ForwardCommentStatistics", "mobForwardAsStoryItemClick", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardAsStoryActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        this.f10250m = new C1067350dly(actionParams.LJFF);
    }
}
