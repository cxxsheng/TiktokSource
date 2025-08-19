package kotlin.jvm.internal;

import X.AbstractC1043660d9l;
import X.C1042320d7b;
import X.C1045560dCp;
import X.C1045880dDL;
import X.C1075110dyU;
import X.C1075140dyX;
import X.InterfaceC1079190e54;
import X.InterpolatorC300840Bjz;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.DiggPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PlayerMobPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.BtmFloatBarPresenter;
import com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDividerItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import com.ss.android.ugc.aweme.feed.anchor.FilmFeedAnchor;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMContactAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalDiggPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS126S0101000_24 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(PlayerMobPresenter playerMobPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = playerMobPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(MediumFeedsAnchorInfo mediumFeedsAnchorInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = mediumFeedsAnchorInfo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(AbstractCommentBottomBarModule abstractCommentBottomBarModule, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = abstractCommentBottomBarModule;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(FilmFeedAnchor filmFeedAnchor, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = filmFeedAnchor;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        C1075110dyU it = (C1075110dyU) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DiggPresenter) aLambdaS126S0101000_24.l0).o = false;
        if (aLambdaS126S0101000_24.i1 == 1) {
            DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        InterfaceC1079190e54 interfaceC1079190e54 = ((PlayerMobPresenter) aLambdaS126S0101000_24.l0).s;
        if (interfaceC1079190e54 != null) {
            if (Math.abs(iIntValue) <= aLambdaS126S0101000_24.i1) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1079190e54.LJFF(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        C1075140dyX it = (C1075140dyX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AiOriginalDiggPresenter) aLambdaS126S0101000_24.l0).j = false;
        if (aLambdaS126S0101000_24.i1 == 1) {
            DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.add(aLambdaS126S0101000_24.i1, new CommentItemViewState((Comment) aLambdaS126S0101000_24.l0));
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        commentListModuleStateLIZ.LJFF = i + 1;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        float f;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BtmFloatBarPresenter btmFloatBarPresenter = (BtmFloatBarPresenter) aLambdaS126S0101000_24.l0;
        int i = aLambdaS126S0101000_24.i1;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = btmFloatBarPresenter.LJJIFFI().animate();
        if (zBooleanValue) {
            f = 0.0f;
        } else {
            f = i;
        }
        viewPropertyAnimatorAnimate.translationY(f).setDuration(250L).setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f)).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.addAll(aLambdaS126S0101000_24.i1, (List) aLambdaS126S0101000_24.l0);
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.AUTO_DIFF);
        commentListModuleStateLIZ.LJI = i;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(CollectionsKt___CollectionsKt.toList(updateViewState.LIZ));
        int i = aLambdaS126S0101000_24.i1;
        AbstractC1043660d9l abstractC1043660d9l = (AbstractC1043660d9l) aLambdaS126S0101000_24.l0;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.CHANGED);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        commentListModuleStateLIZ.LJ = abstractC1043660d9l.LIZJ;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List list = CollectionsKt___CollectionsKt.toList((List) aLambdaS126S0101000_24.l0);
        updateViewState.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(list);
        int i = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.CHANGED);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        commentListModuleStateLIZ.LJ = CmtVhUiUpdateEvent.PUBLISH_EVALUATE_RESULT;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List list = CollectionsKt___CollectionsKt.toList((List) aLambdaS126S0101000_24.l0);
        updateViewState.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(list);
        int i = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.CHANGED);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        commentListModuleStateLIZ.LJ = CmtVhUiUpdateEvent.IMAGE_PROGRESS;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List list = CollectionsKt___CollectionsKt.toList((List) aLambdaS126S0101000_24.l0);
        updateViewState.getClass();
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(list);
        int i = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.CHANGED);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        mutableList.add(aLambdaS126S0101000_24.i1, new CommentItemViewState((Comment) aLambdaS126S0101000_24.l0));
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i;
        commentListModuleStateLIZ.LIZLLL = 1;
        commentListModuleStateLIZ.LJFF = i + 1;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        CommentListModuleState updateViewState = (CommentListModuleState) obj;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateViewState.LIZ);
        int i = aLambdaS126S0101000_24.i1;
        mutableList.add(i, new CommentItemViewState((Comment) aLambdaS126S0101000_24.l0));
        int i2 = 1;
        if (C1042320d7b.LIZ() && i != mutableList.size() - 1) {
            mutableList.add(i + 1, new CommentDividerItem());
        }
        CommentListModuleState commentListModuleStateLIZ = CommentListModuleState.LIZ(mutableList);
        int i3 = aLambdaS126S0101000_24.i1;
        commentListModuleStateLIZ.LIZIZ(CommentListModuleState.ActionType.INSERT);
        commentListModuleStateLIZ.LIZJ = i3;
        int i4 = i3 + 1;
        if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(commentListModuleStateLIZ.LIZ, i4))) {
            i2 = 2;
        }
        commentListModuleStateLIZ.LIZLLL = i2;
        if (C1045880dDL.LIZ() || C1045880dDL.LIZIZ) {
            i4 = 0;
        }
        commentListModuleStateLIZ.LJFF = i4;
        return commentListModuleStateLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        InputContent inputContent;
        int i;
        boolean z;
        ClickPublishParams clickParams = (ClickPublishParams) obj;
        Intrinsics.checkNotNullParameter(clickParams, "clickParams");
        String strValueOf = String.valueOf(clickParams.getTextContent());
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        if (!TextUtils.isEmpty(strValueOf.subSequence(i2, length + 1).toString()) || ((inputContent = clickParams.getInputContent()) != null && inputContent.LIZIZ())) {
            ((AbstractCommentBottomBarModule) aLambdaS126S0101000_24.l0).Q0(aLambdaS126S0101000_24.i1 + 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        int i;
        long jLongValue = ((Number) obj).longValue();
        Integer num = ((FilmFeedAnchor) aLambdaS126S0101000_24.l0).A;
        if (num != null && num.intValue() > 0) {
            FilmFeedAnchor filmFeedAnchor = (FilmFeedAnchor) aLambdaS126S0101000_24.l0;
            int i2 = aLambdaS126S0101000_24.i1;
            int iIntValue = num.intValue();
            if (!Intrinsics.areEqual(filmFeedAnchor.C, Boolean.TRUE) && ((i2 > (i = iIntValue * 1000) && i2 < (iIntValue + 1) * 1000 && jLongValue >= i - 500 && jLongValue <= i + LivePhotoEditExperiments.DEFAULT) || jLongValue > i)) {
                filmFeedAnchor.LJJIFFI(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        String string;
        Bundle extras;
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IExternalContactService contactService = IMProxy.get().getContactService();
        int i = aLambdaS126S0101000_24.i1;
        Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(((LongPressPanelIMContactAdapter) aLambdaS126S0101000_24.l0).a.y);
        SharePackage sharePackage = ((LongPressPanelIMContactAdapter) aLambdaS126S0101000_24.l0).a.y;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("enter_from");
        } else {
            string = null;
        }
        contactService.LJFF(i, it, awemeExtractAwemeFromSharePackage, false, string, "long_press", "long_press");
        return Integer.valueOf(aLambdaS126S0101000_24.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS126S0101000_24 aLambdaS126S0101000_24, Object obj) {
        int i;
        long jLongValue = ((Number) obj).longValue();
        Integer num = ((MediumFeedsAnchorInfo) aLambdaS126S0101000_24.l0).B;
        if (num != null && num.intValue() > 0) {
            MediumFeedsAnchorInfo mediumFeedsAnchorInfo = (MediumFeedsAnchorInfo) aLambdaS126S0101000_24.l0;
            int i2 = aLambdaS126S0101000_24.i1;
            int iIntValue = num.intValue();
            if (!Intrinsics.areEqual(mediumFeedsAnchorInfo.E, Boolean.TRUE) && ((i2 > (i = iIntValue * 1000) && i2 < (iIntValue + 1) * 1000 && jLongValue > i - 500 && jLongValue < i + LivePhotoEditExperiments.DEFAULT) || jLongValue > i)) {
                mediumFeedsAnchorInfo.LJJII(true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(int i, AbstractC1043660d9l abstractC1043660d9l, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = abstractC1043660d9l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(int i, LongPressPanelIMContactAdapter longPressPanelIMContactAdapter, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = longPressPanelIMContactAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS126S0101000_24(int i, int i2, List<CommentItemViewState> list) {
        super(1);
        this.$t = list;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(int i, Comment comment, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(BtmFloatBarPresenter btmFloatBarPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = btmFloatBarPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(AiOriginalDiggPresenter aiOriginalDiggPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aiOriginalDiggPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0101000_24(DiggPresenter diggPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = diggPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS126S0101000_24(List list, List<ICommentItem> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
    }
}
