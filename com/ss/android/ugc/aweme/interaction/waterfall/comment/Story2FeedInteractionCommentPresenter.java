package com.ss.android.ugc.aweme.interaction.waterfall.comment;

import X.AbstractC1078480e3v;
import X.C0XNL;
import X.C1044620dBJ;
import X.C1051520dMR;
import X.C1056150dTu;
import X.C1062630deM;
import X.C1078470e3u;
import X.InterfaceC1051330dM8;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2FeedInteractionCommentPresenter extends AbstractC1078480e3v {
    public DuxImageView n;
    public Story2CommentPostViewModel o;
    public C1062630deM p;

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        DuxImageView duxImageView = this.n;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, Story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(Story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1 story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1, View view) {
                    InterfaceC1051330dM8 interfaceC1051330dM8Yk1;
                    String aid;
                    C1056150dTu c1056150dTuLIZLLL;
                    InterfaceC1051330dM8 interfaceC1051330dM8Yk12;
                    C1051520dMR c1051520dMRLIZ;
                    String simpleName = null;
                    if (!NetworkUtils.isNetworkAvailable(story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.d)) {
                        DmtToast.makeNegativeToast(story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.d, R.string.network_unavailable).show();
                    } else {
                        Story2CommentPostViewModel story2CommentPostViewModel = story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.o;
                        if (story2CommentPostViewModel != null && (interfaceC1051330dM8Yk12 = story2CommentPostViewModel.Yk1()) != null && (c1051520dMRLIZ = interfaceC1051330dM8Yk12.LIZ()) != null) {
                            c1051520dMRLIZ.LIZ(AFLambdaS382S0000000_24.get$arr$(97));
                            c1051520dMRLIZ.LJI(AFLambdaS422S0000000_9.get$arr$(12));
                        }
                        Story2CommentPostViewModel story2CommentPostViewModel2 = story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.o;
                        if (story2CommentPostViewModel2 != null && (interfaceC1051330dM8Yk1 = story2CommentPostViewModel2.Yk1()) != null) {
                            Fragment fragment = story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.f;
                            User author = null;
                            BravoInputConfig bravoInputConfig = new BravoInputConfig(CommentPublishScene.FRIENDS, null, new InputAreaConfig(true, "评论", -1, null), new RichEditorConfig(false, false, false, true, false, true, true, true, true, true, null, new ArrayList(), false), new FastEmojiConfig(CollectionsKt__CollectionsKt.emptyList(), false), new ExtConfig(false, false, false, true, false, null), new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig(null, true, null, null, 32));
                            Story2FeedInteractionCommentPresenter story2FeedInteractionCommentPresenter = story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a;
                            String str = story2FeedInteractionCommentPresenter.h;
                            Aweme aweme = story2FeedInteractionCommentPresenter.j;
                            if (aweme == null || (aid = aweme.getAid()) == null) {
                                aid = "";
                            }
                            Aweme aweme2 = story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.j;
                            if (aweme2 != null) {
                                author = aweme2.getAuthor();
                            }
                            InputControllerImpl inputControllerImplLJ = interfaceC1051330dM8Yk1.LJ(fragment, new BravoConfig("0", aid, str, author, story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a.j, null, null, 96), bravoInputConfig, null, null, null, null);
                            if (inputControllerImplLJ != null && (c1056150dTuLIZLLL = inputControllerImplLJ.LIZLLL()) != null) {
                                c1056150dTuLIZLLL.LJFF = new ALambdaS908S0100000_24(story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.a, 547);
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.wat6.com4.Story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1", "com_ss_android_ugc_aweme_interaction_waterfall_comment_Story2FeedInteractionCommentPresenter$bindCommentReplyIcon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (rootView instanceof DuxImageView) {
            duxImageView = (DuxImageView) rootView;
        } else {
            duxImageView = null;
        }
        this.n = duxImageView;
        if (TiktokSkinHelper.isNightMode()) {
            DuxImageView duxImageView2 = this.n;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f081e0e);
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.n;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setImageResource(R.drawable.__res_0x7f081e0d);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        InterfaceC1051330dM8 interfaceC1051330dM8Yk1;
        C1051520dMR c1051520dMRLIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (C1044620dBJ.LJJJJJ(fragment) && fragment.getActivity() != null) {
            Story2CommentPostViewModel story2CommentPostViewModel = (Story2CommentPostViewModel) ViewModelProviders.of(fragment).get(Story2CommentPostViewModel.class);
            this.o = story2CommentPostViewModel;
            if (story2CommentPostViewModel != null && (interfaceC1051330dM8Yk1 = story2CommentPostViewModel.Yk1()) != null && (c1051520dMRLIZ = interfaceC1051330dM8Yk1.LIZ()) != null) {
                c1051520dMRLIZ.LJ = new ALambdaS908S0100000_24(this, 548);
                c1051520dMRLIZ.LJFF(new ALambdaS961S0100000_24(this, 63));
                c1051520dMRLIZ.LIZJ(new ALambdaS1010S0100000_24(this, 15));
                c1051520dMRLIZ.LJI = new ALambdaS908S0100000_24(this, 549);
            }
            this.p = (C1062630deM) ViewModelProviders.of(fragment).get(C1062630deM.class);
        }
    }
}
