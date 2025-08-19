package kotlin.jvm.internal;

import X.C1025120cfr;
import X.C1053000dOp;
import X.C1055130dSG;
import X.C20224513y4;
import X.C840780Wrp;
import X.InterfaceC1037010cz2;
import X.InterfaceC1038780d1t;
import X.InterfaceC1049520dJD;
import X.InterfaceC1055620dT3;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.gamecp.business.commentlynx.FeedGameCommentCardPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageAbilityImpl;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.feed.bean.DiggInfo;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS137S0110000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS137S0110000_24 aLambdaS137S0110000_24) {
        InterfaceC1055620dT3 interfaceC1055620dT3;
        C1055130dSG c1055130dSG = ((CommentInputManager) aLambdaS137S0110000_24.l0).LIZIZ;
        if (c1055130dSG != null && (interfaceC1055620dT3 = c1055130dSG.F) != null) {
            interfaceC1055620dT3.YQ0(aLambdaS137S0110000_24.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS137S0110000_24 aLambdaS137S0110000_24) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideImmediately delay end:");
        sb.append(System.currentTimeMillis());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        ((CommentPageAbilityImpl) aLambdaS137S0110000_24.l0).SW(aLambdaS137S0110000_24.z1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS137S0110000_24 aLambdaS137S0110000_24) {
        CleanModeCommand cleanModeCommandLJ;
        FeedGameCommentCardPresenter feedGameCommentCardPresenter = (FeedGameCommentCardPresenter) aLambdaS137S0110000_24.l0;
        boolean z = aLambdaS137S0110000_24.z1;
        try {
            C1025120cfr c1025120cfr = feedGameCommentCardPresenter.LJJIZ().feedItemFragment;
            ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
            String eventType = feedGameCommentCardPresenter.LJJIZ().getEventType();
            if (!z) {
                cleanModeCommandLJ = feedGameCommentCardPresenter.q;
            } else {
                cleanModeCommandLJ = feedGameCommentCardPresenter.q.LJ();
            }
            iCleanModeServiceLJJIIJZLJL.toggleCleanMode(c1025120cfr, eventType, cleanModeCommandLJ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com99.FeedGameCommentCardPresenter$cleanOrResetLeftModule$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS137S0110000_24 aLambdaS137S0110000_24) {
        Fragment fragmentJd;
        InterfaceC1038780d1t interfaceC1038780d1t;
        InterfaceC1049520dJD interfaceC1049520dJD;
        Fragment fragmentJd2;
        InterfaceC1037010cz2 interfaceC1037010cz2;
        C1055130dSG c1055130dSG = ((VideoReplyPresenter) aLambdaS137S0110000_24.l0).c;
        InputContent inputContent = c1055130dSG.u;
        if (inputContent != null && inputContent.LJII != null && (interfaceC1049520dJD = c1055130dSG.l) != null && (fragmentJd2 = interfaceC1049520dJD.Jd()) != null && (interfaceC1037010cz2 = (InterfaceC1037010cz2) C840780Wrp.LIZ(InterfaceC1037010cz2.class, fragmentJd2)) != null) {
            interfaceC1037010cz2.mI0();
        }
        InterfaceC1049520dJD interfaceC1049520dJD2 = ((VideoReplyPresenter) aLambdaS137S0110000_24.l0).c.l;
        if (interfaceC1049520dJD2 != null && (fragmentJd = interfaceC1049520dJD2.Jd()) != null && (interfaceC1038780d1t = (InterfaceC1038780d1t) C840780Wrp.LIZ(InterfaceC1038780d1t.class, fragmentJd)) != null) {
            interfaceC1038780d1t.jp(true);
        }
        ((VideoReplyPresenter) aLambdaS137S0110000_24.l0).YQ0(aLambdaS137S0110000_24.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS137S0110000_24 aLambdaS137S0110000_24) {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aLambdaS137S0110000_24.l0);
        if (awemeRawAdLIZIZ != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        if (TextUtils.isEmpty(openUrl)) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
        if (aLambdaS137S0110000_24.z1) {
            builderBuildUpon.appendQueryParameter("feed_turnarounds", ProfileManager.VERSION);
            String aid = ((Aweme) aLambdaS137S0110000_24.l0).getAid();
            if (aid == null) {
                aid = "";
            }
            builderBuildUpon.appendQueryParameter("aweme_id", aid);
            builderBuildUpon.appendQueryParameter("feed_turnarounds_path", "/cny/turnarounds/image/");
        }
        return builderBuildUpon.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS137S0110000_24 aLambdaS137S0110000_24) {
        InteractiveInfo interactiveInfoLJJLIIIJLJLI;
        ((Story2FeedDiggListPresenter) aLambdaS137S0110000_24.l0).Z(aLambdaS137S0110000_24.z1);
        User curUser = AccountProxyService.userService().getCurUser();
        Story2FeedDiggListPresenter story2FeedDiggListPresenter = (Story2FeedDiggListPresenter) aLambdaS137S0110000_24.l0;
        String uid = curUser.getUid();
        String nickname = curUser.getNickname();
        Intrinsics.checkNotNull(curUser);
        DiggInfo diggInfo = new DiggInfo(uid, nickname, UserNameUtils.LIZIZ(curUser, ""), curUser.getSecUid());
        boolean z = aLambdaS137S0110000_24.z1;
        FamiliarFeed familiarFeed = story2FeedDiggListPresenter.g.b;
        if (familiarFeed != null && (interactiveInfoLJJLIIIJLJLI = familiarFeed.LJJLIIIJLJLI()) != null) {
            List<DiggInfo> diggList = interactiveInfoLJJLIIIJLJLI.getDiggList();
            if (diggList == null) {
                diggList = new ArrayList<>();
            }
            String aid = null;
            if (z) {
                C20224513y4.LIZ(diggInfo, diggList);
            } else {
                Iterator<T> it = diggList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((DiggInfo) next).getUid(), diggInfo.getUid())) {
                        if (next != null) {
                            diggList.remove(next);
                        }
                    }
                }
            }
            InteractiveInfo interactiveInfo = new InteractiveInfo(diggList, interactiveInfoLJJLIIIJLJLI.getCommentList(), interactiveInfoLJJLIIIJLJLI.getCommentHasMore(), interactiveInfoLJJLIIIJLJLI.getCommentCursor());
            FamiliarFeed familiarFeed2 = story2FeedDiggListPresenter.g.b;
            if (familiarFeed2 != null) {
                familiarFeed2.LJJLL(interactiveInfo);
            }
            FamiliarStoryFlowService familiarStoryFlowService = FamiliarStoryFlowService.INSTANCE;
            Aweme aweme = story2FeedDiggListPresenter.j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            familiarStoryFlowService.putInteractiveInfoInDisk(aid, interactiveInfo);
        }
        ((Story2FeedDiggListPresenter) aLambdaS137S0110000_24.l0).X();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0110000_24(CommentInputManager commentInputManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentInputManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0110000_24(VideoReplyPresenter videoReplyPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoReplyPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0110000_24(FeedGameCommentCardPresenter feedGameCommentCardPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedGameCommentCardPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0110000_24(Story2FeedDiggListPresenter story2FeedDiggListPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = story2FeedDiggListPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0110000_24(CommentPageAbilityImpl commentPageAbilityImpl, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentPageAbilityImpl;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0110000_24(Aweme aweme, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.z1 = z;
    }
}
