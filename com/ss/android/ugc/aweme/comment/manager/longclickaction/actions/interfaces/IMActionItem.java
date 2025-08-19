package com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.interfaces;

import X.C0G0D;
import X.C1044620dBJ;
import X.C1047100dFJ;
import X.C1050670dL4;
import X.C1052020dNF;
import X.InterfaceC1050680dL5;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMActionItem extends CommentLongPressItemModel {
    @Override // X.InterfaceC1064760dhn
    public final String getTag() {
        return "im";
    }

    @Override // X.InterfaceC1064760dhn
    public final void onShow(int i) {
    }

    @Override // X.InterfaceC1064760dhn
    public final CharSequence getTitle() {
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f1124a1);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final Drawable LJIIZILJ() {
        LJIILJJIL(this.j.LJFF);
        if (LJIJJ()) {
            return null;
        }
        return CommentColorUtil.LIZJ(R.drawable.__res_0x7f082ab3, R.color.TextReverse, getActivity());
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final boolean LJJI() {
        String uid;
        User userLIZIZ;
        CommentRoot<?> commentRoot = this.j.LJI;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        boolean zEquals = TextUtils.equals(uid, AccountProxyService.userService().getCurUserId());
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        boolean zLJII = C1047100dFJ.LJII(this.j.LJI);
        if (TextUtils.equals(C1044620dBJ.LJIIIIZZ(this.j.LJIIIIZZ), AccountProxyService.userService().getCurUserId()) || zLJII || !SharePrefCache.inst().getImCommentForwardEnabled() || iIMServiceCreateIIMServicebyMonsterPlugin == null || iIMServiceCreateIIMServicebyMonsterPlugin.isImReduction() || !C1050670dL4.LIZ(this.j.LJIIJJI) || !zEquals) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel
    public final void LJJ(int i) {
        final UrlModel cover;
        super.LJJ(i);
        CommentActionParams commentActionParams = this.j;
        final FragmentActivity fragmentActivity = commentActionParams.LJFF;
        final Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentActionParams.LJI);
        CommentActionParams commentActionParams2 = this.j;
        final Comment comment = commentActionParams2.LJIIIIZZ;
        final String str = commentActionParams2.LJIIIZ;
        VideoCommentPageParam videoCommentPageParam = commentActionParams2.LJIIL;
        final String enterMethod = null;
        if (videoCommentPageParam != null) {
            enterMethod = videoCommentPageParam.getEnterMethod();
        }
        if (fragmentActivity != null && awemeLIZIZ != null) {
            if (awemeLIZIZ.getAwemeType() == 2) {
                List listLIZ = C0G0D.LIZ(awemeLIZIZ.getImageInfos());
                if (!CollectionUtils.isEmpty(listLIZ)) {
                    cover = ((ImageInfo) listLIZ.get(0)).getLabelThumb();
                } else {
                    return;
                }
            } else {
                Video video = awemeLIZIZ.getVideo();
                if (video == null) {
                    return;
                } else {
                    cover = video.getCover();
                }
            }
            if (cover != null) {
                Runnable runnable = new Runnable() { // from class: X.0cxs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CommentDependService.Companion.getClass();
                        CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).commentReplyToIM(fragmentActivity, comment, cover, awemeLIZIZ.getAid(), awemeLIZIZ.getAwemeType(), awemeLIZIZ.getAuthorUid(), str, enterMethod);
                    }
                };
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    runnable.run();
                } else {
                    ThreadUtils.runOnUiThread(runnable);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMActionItem(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        super(actionParams, interfaceC1050680dL5);
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
    }
}
