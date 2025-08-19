package kotlin.jvm.internal;

import X.AbstractC1040100d41;
import X.AbstractC1041430d6A;
import X.C08TW;
import X.C1041360d63;
import X.C1041380d65;
import X.C1041400d67;
import X.C1045080dC3;
import X.C1047950dGg;
import X.C1059240dYt;
import X.C1068710doA;
import X.C1070250dqe;
import X.C1079790e62;
import X.C1079810e64;
import X.C1744080vNT;
import X.InterfaceC1041550d6M;
import X.RunnableC1079800e63;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.replytree.replylist.ReplyTreeListFragment;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ALambdaS639S0200000_24 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS639S0200000_24(C1079790e62 c1079790e62, FriendFeedImInteractionPresenter friendFeedImInteractionPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1079790e62;
        this.l1 = friendFeedImInteractionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS639S0200000_24(C1041400d67 c1041400d67, C1041380d65 c1041380d65, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1041400d67;
        this.l0 = c1041380d65;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS639S0200000_24(C1041360d63 c1041360d63, Comment comment, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1041360d63;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS639S0200000_24(CommentPageModule commentPageModule, C08TW c08tw, int i) {
        super(3);
        this.$t = i;
        this.l1 = commentPageModule;
        this.l0 = c08tw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS639S0200000_24(SharePanelModel sharePanelModel, C1070250dqe c1070250dqe, int i) {
        super(3);
        this.$t = i;
        this.l0 = sharePanelModel;
        this.l1 = c1070250dqe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS639S0200000_24(Context context, Context context2, Function1<? super Boolean, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l0 = context;
        this.l1 = context2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<AbstractC1041430d6A> list = ((C1041400d67) aLambdaS639S0200000_24.l1).LIZIZ;
        C1041380d65 c1041380d65 = (C1041380d65) aLambdaS639S0200000_24.l0;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbstractC1041430d6A abstractC1041430d6A = (AbstractC1041430d6A) it.next();
            Integer numLIZJ = abstractC1041430d6A.LIZJ(c1041380d65);
            if (numLIZJ != null) {
                numLIZJ.intValue();
                abstractC1041430d6A.LJIIIIZZ(c1041380d65, holder);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<AbstractC1041430d6A> list = ((C1041400d67) aLambdaS639S0200000_24.l1).LIZIZ;
        C1041380d65 c1041380d65 = (C1041380d65) aLambdaS639S0200000_24.l0;
        for (AbstractC1041430d6A abstractC1041430d6A : list) {
            Integer numLIZJ = abstractC1041430d6A.LIZJ(c1041380d65);
            if (numLIZJ != null) {
                abstractC1041430d6A.LJIIIZ(c1041380d65, holder, numLIZJ.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<AbstractC1041430d6A> list = ((C1041400d67) aLambdaS639S0200000_24.l1).LIZIZ;
        C1041380d65 c1041380d65 = (C1041380d65) aLambdaS639S0200000_24.l0;
        for (AbstractC1041430d6A abstractC1041430d6A : list) {
            Integer numLIZJ = abstractC1041430d6A.LIZJ(c1041380d65);
            if (numLIZJ != null) {
                abstractC1041430d6A.LJIIL(c1041380d65, holder, numLIZJ.intValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        Context context = (Context) obj;
        ViewGroup bgView = (ViewGroup) obj2;
        ViewPager viewPager = (ViewPager) obj3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        CommentOrientationViewModel commentOrientationViewModel = ((CommentPageModule) aLambdaS639S0200000_24.l1).j;
        if (commentOrientationViewModel != null) {
            CommentOrientationViewModel.Yk1(commentOrientationViewModel, context, bgView, viewPager, ((C1047950dGg) ((C08TW) aLambdaS639S0200000_24.l0)).LIZ.getCustomHeight(), 8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        InterfaceC1041550d6M interfaceC1041550d6M;
        AbstractC1040100d41 abstractC1040100d41;
        Object holder = (RecyclerView.ViewHolder) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1041360d63 c1041360d63 = (C1041360d63) aLambdaS639S0200000_24.l1;
        VideoCommentPageParam videoCommentPageParamLJI = c1041360d63.LJI();
        if (videoCommentPageParamLJI != null && !videoCommentPageParamLJI.isLandscape() && !C1059240dYt.LIZ() && !C1068710doA.LIZIZ() && !C1045080dC3.LIZ(c1041360d63.LIZ) && !(c1041360d63.LIZIZ instanceof ReplyTreeListFragment)) {
            if ((holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
                abstractC1040100d41.i2();
            }
            if (!((Comment) aLambdaS639S0200000_24.l0).getUserBuried() && (holder instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) holder) != null) {
                interfaceC1041550d6M.D0(((C1041360d63) aLambdaS639S0200000_24.l1).LIZLLL((Comment) aLambdaS639S0200000_24.l0));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        IExternalContactSelectPanelService contactSelectPanelService;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        String url = (String) obj3;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        if (zBooleanValue && !TextUtils.isEmpty(path)) {
            ImageSharePackage imageSharePackageLIZ = ImageSharePackage.a.LIZ(path, "", "");
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(1, null);
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.z = 3;
            enterRelationParams.b = imageSharePackageLIZ;
            final Function1 function1 = (Function1) aLambdaS639S0200000_24.l1;
            builderLIZ.setCallback(new Callback() { // from class: X.0eCS
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj4) {
                    int shareStatus = ((RelationPanelData) obj4).getShareStatus();
                    if (shareStatus != 1) {
                        if (shareStatus != 2 && shareStatus != 3) {
                            function1.invoke(Boolean.FALSE);
                            return;
                        } else {
                            function1.invoke(Boolean.FALSE);
                            return;
                        }
                    }
                    function1.invoke(Boolean.TRUE);
                }
            });
            EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactSelectPanelService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactSelectPanelService()) != null) {
                contactSelectPanelService.enterChooseContact((Context) aLambdaS639S0200000_24.l0, enterRelationParams2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        Aweme aweme;
        View view = (View) obj;
        IMFastChatEmoji iMFastChatEmoji = (IMFastChatEmoji) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        C1079790e62 c1079790e62 = (C1079790e62) aLambdaS639S0200000_24.l0;
        c1079790e62.LIZLLL = iIntValue;
        c1079790e62.LIZJ = iMFastChatEmoji;
        if (iMFastChatEmoji != null) {
            FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = (FriendFeedImInteractionPresenter) aLambdaS639S0200000_24.l1;
            System.currentTimeMillis();
            String strLIZIZ = iMFastChatEmoji.LIZIZ();
            if (strLIZIZ != null) {
                FriendFeedImInteractionPresenter friendFeedImInteractionPresenter2 = c1079790e62.LJI;
                View view2 = friendFeedImInteractionPresenter2.c;
                if (view2 != null) {
                    C1744080vNT.LJI(view2, friendFeedImInteractionPresenter2.videoItemParams.getAweme(), LinkScene.FAST_CHAT);
                }
                IExternalShareService shareService = IMProxy.get().getShareService();
                Aweme aweme2 = c1079790e62.LJI.videoItemParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                Map<String, String> mapLIZ = c1079790e62.LIZ(false);
                mapLIZ.put("light_interaction_type", "notice_emoji_lite_interaction");
                if (iMFastChatEmoji.LJIIIIZZ() != null) {
                    String strLJIIIIZZ = iMFastChatEmoji.LJIIIIZZ();
                    Intrinsics.checkNotNull(strLJIIIIZZ);
                    mapLIZ.put("emoji_log_id", strLJIIIIZZ);
                }
                if (shareService.LLII(aweme2, strLIZIZ, mapLIZ)) {
                    VideoItemParams videoItemParams = c1079790e62.LJI.videoItemParams;
                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                        aweme.getAid();
                    }
                    EventBusWrapper.post(new C1079810e64());
                    MentionEditText mentionEditText = c1079790e62.LIZ;
                    if (mentionEditText != null) {
                        TimonTransmit.android_view_View_post(mentionEditText, new RunnableC1079800e63(c1079790e62.LJI, true, c1079790e62));
                    }
                }
            }
            FriendFeedImInteractionPresenter.W(friendFeedImInteractionPresenter, "outer_emoji");
        }
        ((FriendFeedImInteractionPresenter) aLambdaS639S0200000_24.l1).tryMobFeedButtonClick();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.ss.android.ugc.aweme.im.service.model.IMConversation[], java.io.Serializable] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS639S0200000_24 aLambdaS639S0200000_24, Object obj, Object obj2, Object obj3) {
        String string;
        Editable text;
        String str = (String) obj;
        IMConversation iMConversation = (IMConversation) obj3;
        if (((SharePanelModel) aLambdaS639S0200000_24.l0).LJIIJ().LJIILJJIL != null && ((SharePanelModel) aLambdaS639S0200000_24.l0).LJIIJ().LJIILL) {
            Bundle bundle = new Bundle();
            C1070250dqe c1070250dqe = (C1070250dqe) aLambdaS639S0200000_24.l1;
            bundle.putStringArray("conversation_ids", new String[]{str});
            bundle.putString("im_share_enter_from", "video_edit_page");
            bundle.putString("im_share_enter_method", "click_share_button");
            EditText editText = c1070250dqe.c;
            if (editText != null && (text = editText.getText()) != null) {
                string = text.toString();
            } else {
                string = null;
            }
            bundle.putString("text_content", string);
            bundle.putString("is_with_create_group", ProfileManager.VERSION);
            if (iMConversation != null) {
                bundle.putSerializable("edit_page_share_contactS", new IMConversation[]{iMConversation});
            }
            Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2 = ((SharePanelModel) aLambdaS639S0200000_24.l0).LJIIJ().LJIILJJIL;
            if (function2 != null) {
                function2.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, bundle);
            }
            Dialog dialog = ((SharePanelModel) aLambdaS639S0200000_24.l0).e;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
        return Unit.INSTANCE;
    }
}
