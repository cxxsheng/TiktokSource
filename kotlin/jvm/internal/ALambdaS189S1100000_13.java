package kotlin.jvm.internal;

import X.C1740710vI2;
import X.C559630LqQ;
import X.C574620MYv;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.EzSingletonManager;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.PerfComponent;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceImChooseMediaMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplancard.XPlanCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo.XPlanOeVideoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDetailSilentNewActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldListActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter.TypeWriterService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.editor.image.ui.CloseFriendsSettingsDialog;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS189S1100000_13 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(PerfComponent perfComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = perfComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(GroupDetailSilentNewActivity groupDetailSilentNewActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupDetailSilentNewActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(TypeWriterService typeWriterService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = typeWriterService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(String str, ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCommerceIMMediaChooseActivity;
    }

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static final Object invoke$10(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS189S1100000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        ((TypeWriterService) aLambdaS189S1100000_13.l1).LIZ.remove(aLambdaS189S1100000_13.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS189S1100000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        String str = aLambdaS189S1100000_13.s0;
        String string = ((ECommerceIMMediaChooseActivity) aLambdaS189S1100000_13.l1).getString(R.string.__res_0x7f11577f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ECommerceImChooseMediaMobHelper.LIZ(str, string);
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11577f, (ECommerceIMMediaChooseActivity) aLambdaS189S1100000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        CreativeStyleToastFactory.LIZJ(((CloseFriendsSettingsDialog) aLambdaS189S1100000_13.l1).getActivity(), aLambdaS189S1100000_13.s0);
        ((CloseFriendsSettingsDialog) aLambdaS189S1100000_13.l1).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        C1740710vI2.LJ();
        ((XPlanCardCellUI) aLambdaS189S1100000_13.l1).getCurrentMessage();
        C574620MYv.LIZLLL(aLambdaS189S1100000_13.s0, "click");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        C1740710vI2.LJ();
        ((XPlanOeVideoCellUI) aLambdaS189S1100000_13.l1).getCurrentMessage();
        C574620MYv.LIZLLL(aLambdaS189S1100000_13.s0, "click");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        C1740710vI2.LJ();
        ((XPlanCardViewHolder) aLambdaS189S1100000_13.l1).Z2();
        C574620MYv.LIZLLL(aLambdaS189S1100000_13.s0, "click");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        Exception exc = (Exception) aLambdaS189S1100000_13.l1;
        if (exc == null) {
            exc = new Exception();
        }
        IMLog.LIZLLL("ChatWallpaperHelper", "setImageBitmap error", exc);
        C559630LqQ.LJI((Exception) aLambdaS189S1100000_13.l1, false, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        Exception exc = (Exception) aLambdaS189S1100000_13.l1;
        if (exc == null) {
            exc = new Exception();
        }
        IMLog.LIZLLL("ChatWallpaperHelper", "bitmap load fail", exc);
        C559630LqQ.LJI((Exception) aLambdaS189S1100000_13.l1, false, false, 14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        String aid;
        Aweme awemeLJIJJ = ((PerfComponent) aLambdaS189S1100000_13.l1).LJIILL().Iw().LJIJJ();
        if (awemeLJIJJ == null || (aid = awemeLJIJJ.getAid()) == null) {
            aid = "";
        }
        if (TextUtils.isEmpty(aid)) {
            aid = aLambdaS189S1100000_13.s0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk1128://aweme/detail?id=");
        sb.append(aid);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    public static final Object invoke$11(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        Map<String, Object> map;
        String stringExtra = ((Activity) aLambdaS189S1100000_13.l1).getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null || (map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(stringExtra)) == null) {
            return null;
        }
        return map.get(aLambdaS189S1100000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        if (((NewShootTogetherCellUI) aLambdaS189S1100000_13.l1).getItemView().getContext() != null) {
            NewShootTogetherCellUI newShootTogetherCellUI = (NewShootTogetherCellUI) aLambdaS189S1100000_13.l1;
            SmartRouter.buildRoute(newShootTogetherCellUI.getItemView().getContext(), aLambdaS189S1100000_13.s0).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS189S1100000_13 aLambdaS189S1100000_13) {
        if (((NewShootTogetherViewHolder) aLambdaS189S1100000_13.l1).itemView.getContext() != null) {
            NewShootTogetherViewHolder newShootTogetherViewHolder = (NewShootTogetherViewHolder) aLambdaS189S1100000_13.l1;
            SmartRouter.buildRoute(newShootTogetherViewHolder.itemView.getContext(), aLambdaS189S1100000_13.s0).open();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(CloseFriendsSettingsDialog closeFriendsSettingsDialog, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = closeFriendsSettingsDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(Exception exc, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = exc;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(XPlanOeVideoCellUI xPlanOeVideoCellUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xPlanOeVideoCellUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(XPlanCardCellUI xPlanCardCellUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xPlanCardCellUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(FoldListActivity foldListActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = foldListActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(NewShootTogetherCellUI newShootTogetherCellUI, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = newShootTogetherCellUI;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(NewShootTogetherViewHolder newShootTogetherViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = newShootTogetherViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS189S1100000_13(XPlanCardViewHolder xPlanCardViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xPlanCardViewHolder;
        this.s0 = str;
    }
}
