package com.ss.android.ugc.aweme.o.comment.core.presenter;

import X.C14JF;
import X.InterfaceC20290214Kr;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.log.CommentScene;
import com.ss.android.ugc.aweme.comment.log.CommentSceneService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CommentCommonPresenter extends BaseCommentPresenter {
    public final String j;
    public final Lazy k;
    public final C14JF l;

    @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
    public final InterfaceC20290214Kr LJJIJ() {
        return this.l;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.14JF] */
    public CommentCommonPresenter(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.j = host;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(705));
        this.l = new InterfaceC20290214Kr() { // from class: X.14JF
            @Override // X.InterfaceC20290214Kr
            public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                CommentSceneService commentSceneServiceLIZJ = CommentScene.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.j);
                sb.append(" click comment icon");
                commentSceneServiceLIZJ.LIZ(StringBuilderCache.release(sb), C1053000dOp.LIZIZ(commentParam.getEnterFrom(), commentParam.getAweme().getAid()));
            }

            @Override // X.InterfaceC20290214Kr
            public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                VideoControl videoControl;
                String string;
                String strLIZ;
                Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                Aweme aweme = commentParam.getAweme();
                if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    CommentSceneService commentSceneServiceLIZJ = CommentScene.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.j);
                    sb.append(" has not agree user privacy policy");
                    commentSceneServiceLIZJ.LIZIZ(StringBuilderCache.release(sb), C1053000dOp.LIZIZ(commentParam.getEnterFrom(), aweme.getAid()));
                    return true;
                }
                if (ComplianceServiceProvider.businessService().isGuestMode()) {
                    ComplianceServiceProvider.businessService().showExitGuestModeDialog(this.LIZ.getQContext().context());
                    return true;
                }
                if (C10W6.LJIIIZ()) {
                    DuxToast.showText(this.LIZ.getQContext().context(), R.string.__res_0x7f111364);
                    return true;
                }
                boolean zLIZIZ = C2026907q4.LIZIZ(aweme);
                int i = R.string.__res_0x7f11b77c;
                if (zLIZIZ) {
                    DuxToast.showText(this.LIZ.getQContext().context(), C2026907q4.LIZ(R.string.__res_0x7f11b77c, aweme));
                    return true;
                }
                if (aweme.isCanPlay() && !aweme.isDelete()) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if (privacyPermissionService.LIZ(aweme) && !C21629519e6.LJJJJLL(aweme)) {
                        C1348260l53 c1348260l53 = (C1348260l53) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(new C1348230l50(aweme, UGCMonitor.EVENT_COMMENT), null, C1348260l53.class);
                        Context context = this.LIZ.getQContext().context();
                        if (c1348260l53 == null || (strLIZ = c1348260l53.LIZ()) == null) {
                            strLIZ = "该视频已被设置为私密";
                        }
                        DuxToast.showText(context, strLIZ);
                        return true;
                    }
                    if (!C21629519e6.LJJJJLL(aweme) && privacyPermissionService.LJIIJJI(aweme)) {
                        C1975607hn.LIZ.getClass();
                        if (!C1975607hn.LIZ(aweme)) {
                            C1348260l53 c1348260l532 = (C1348260l53) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(new C1348230l50(aweme, UGCMonitor.EVENT_COMMENT), null, C1348260l53.class);
                            Context context2 = this.LIZ.getQContext().context();
                            if (c1348260l532 == null || (string = c1348260l532.LIZ()) == null) {
                                string = this.LIZ.getQContext().context().getString(R.string.__res_0x7f11b8d6);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            DuxToast.showText(context2, string);
                            return true;
                        }
                    }
                    if (aweme.getVideoControl() == null || (videoControl = aweme.getVideoControl()) == null || videoControl.timerStatus != 0) {
                        return false;
                    }
                    DuxToast.showText(this.LIZ.getQContext().context(), "作品未发布，无法评论");
                    return true;
                }
                if (aweme.isImage()) {
                    i = R.string.__res_0x7f114dd9;
                }
                DuxToast.showText(this.LIZ.getQContext().context(), i);
                return true;
            }

            @Override // X.InterfaceC20290214Kr
            public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
            }

            @Override // X.InterfaceC20290214Kr
            public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                ICommonFeedService iCommonFeedService = (ICommonFeedService) this.LIZ.k.getValue();
                commentParam.getAweme();
                commentParam.getEnterFrom();
                iCommonFeedService.LJJIL();
            }
        };
    }
}
