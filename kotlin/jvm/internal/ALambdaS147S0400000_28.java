package kotlin.jvm.internal;

import X.C1304100jvp;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1311360k7X;
import X.C1322630kPi;
import X.C1341050ktQ;
import X.C1341130ktY;
import X.C19270310Kk;
import X.C21629519e6;
import X.InterfaceC20710615uH;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.collection.FeedCollectView;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.HalfPopupStyle1DialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.HalfPopupSlider;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.teen.commonfeed.more.share.ShareServiceWrapper;
import com.ss.android.ugc.aweme.teen.commonfeed.more.share.TeenSavePhotoFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes22.dex */
public class ALambdaS147S0400000_28 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS147S0400000_28 aLambdaS147S0400000_28) {
        ((HalfPopupStyle1DialogFragment) aLambdaS147S0400000_28.l3).updateTitle((View) aLambdaS147S0400000_28.l1, ((C1322630kPi) aLambdaS147S0400000_28.l0).LIZJ, ((HalfPopupSlider) aLambdaS147S0400000_28.l2).getCurrentOptionValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS147S0400000_28 aLambdaS147S0400000_28) {
        FeedCollectPresenterV2 feedCollectPresenterV2 = (FeedCollectPresenterV2) aLambdaS147S0400000_28.l3;
        if (feedCollectPresenterV2.h != null) {
            FeedCollectView feedCollectView = (FeedCollectView) aLambdaS147S0400000_28.l0;
            View view = (View) aLambdaS147S0400000_28.l2;
            LongTouchListener longTouchListener = (LongTouchListener) aLambdaS147S0400000_28.l1;
            FeedCommonLogger.LIZ.d("QuickPopupWindow", "onLongClick");
            View viewRootView = feedCollectView.rootView();
            if (view.getId() != R.id.d6d) {
                C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
                Aweme aweme = feedCollectPresenterV2.h;
                Intrinsics.checkNotNullExpressionValue(aweme, "access$getMAweme$p$s-396595688(...)");
                String str = feedCollectPresenterV2.i;
                Intrinsics.checkNotNullExpressionValue(str, "access$getMEventType$p$s-396595688(...)");
                c19270310Kk.LJJIIZI(aweme, str, viewRootView, longTouchListener);
            } else {
                LongTouchListener longTouchListener2 = feedCollectPresenterV2.E;
                if (longTouchListener2 != null) {
                    C19270310Kk c19270310Kk2 = C19270310Kk.LIZIZ;
                    Aweme aweme2 = feedCollectPresenterV2.h;
                    Intrinsics.checkNotNullExpressionValue(aweme2, "access$getMAweme$p$s-396595688(...)");
                    String str2 = feedCollectPresenterV2.i;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getMEventType$p$s-396595688(...)");
                    c19270310Kk2.LJJIIZI(aweme2, str2, viewRootView, longTouchListener2);
                }
            }
            if (!feedCollectPresenterV2.LJJJJLI().LIZLLL()) {
                CollectClient<C1341050ktQ, C1341130ktY, FeedCollectView, CollectsResponse> collectClientLJJJJLI = feedCollectPresenterV2.LJJJJLI();
                collectClientLJJJJLI.getClass();
                collectClientLJJJJLI.LJIILL = "long_press_button";
                CollectClient.LJIIIIZZ(feedCollectPresenterV2.LJJJJLI(), CollectClient.From.LONG_PRESS_BUTTON);
                CollectClient<C1341050ktQ, C1341130ktY, FeedCollectView, CollectsResponse> collectClientLJJJJLI2 = feedCollectPresenterV2.LJJJJLI();
                collectClientLJJJJLI2.getClass();
                collectClientLJJJJLI2.LJIILL = "feed_button";
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS147S0400000_28 aLambdaS147S0400000_28) {
        final ShareServiceWrapper shareServiceWrapper = (ShareServiceWrapper) aLambdaS147S0400000_28.l3;
        final Aweme aweme = (Aweme) aLambdaS147S0400000_28.l0;
        InterfaceC20710615uH interfaceC20710615uH = (InterfaceC20710615uH) aLambdaS147S0400000_28.l1;
        Fragment fragment = (Fragment) aLambdaS147S0400000_28.l2;
        shareServiceWrapper.getClass();
        DownloadAction downloadActionLJIJJ = null;
        if (C21629519e6.LJJJIL(aweme)) {
            final C1311360k7X c1311360k7XLIZ = C1304100jvp.LIZ(fragment);
            ShareExtService shareExtService = shareServiceWrapper.LIZLLL;
            if (shareExtService != null) {
                downloadActionLJIJJ = shareExtService.LJIJJ(shareServiceWrapper.LIZ, aweme, "teen_mode", "click_download_icon", interfaceC20710615uH);
            }
            Intrinsics.checkNotNull(downloadActionLJIJJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.interfaces.ITeenDownload");
            shareServiceWrapper.LIZIZ = downloadActionLJIJJ;
            Activity activity = shareServiceWrapper.LIZ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            TeenSavePhotoFragment teenSavePhotoFragment = new TeenSavePhotoFragment();
            teenSavePhotoFragment.setOnResumePhotos(new ALambdaS859S0100000_28(c1311360k7XLIZ, 736));
            teenSavePhotoFragment.setOnSaveCurrent(new ALambdaS553S0200000_28(shareServiceWrapper, aweme, 79));
            teenSavePhotoFragment.setOnSaveChoice(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.more.share.ShareServiceWrapper$realDownloadPhotos$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    TeenChoosePhotoFragment teenChoosePhotoFragment = new TeenChoosePhotoFragment();
                    ShareServiceWrapper shareServiceWrapper2 = shareServiceWrapper;
                    Aweme aweme2 = aweme;
                    FragmentManager fragmentManager = supportFragmentManager;
                    C1311360k7X c1311360k7X = c1311360k7XLIZ;
                    teenChoosePhotoFragment.setOnSingleSelectListener(new ALambdaS886S0100000_2(c1311360k7X, 382));
                    teenChoosePhotoFragment.setOnSaveClickListener(new ShareServiceWrapper$realDownloadPhotos$1$3$1$2(shareServiceWrapper2));
                    teenChoosePhotoFragment.setOnDismiss(new ALambdaS833S0100000_2(c1311360k7X, 421));
                    teenChoosePhotoFragment.show(aweme2, fragmentManager, "TeenChoosePhotoFragment");
                    return Unit.INSTANCE;
                }
            });
            teenSavePhotoFragment.setOnSaveAsVideo(new ALambdaS859S0100000_28(shareServiceWrapper, 737));
            teenSavePhotoFragment.show(supportFragmentManager, "TeenSavePhotoFragment");
        } else {
            C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
            c1311310k7SLIZJ.LIZLLL = 8;
            c1311310k7SLIZJ.LJFF = 1;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            c1311310k7SLIZJ.LJI = aid;
            shareServiceWrapper.LIZJ = c1311310k7SLIZJ.LIZ;
            ShareExtService shareExtService2 = shareServiceWrapper.LIZLLL;
            if (shareExtService2 != null) {
                downloadActionLJIJJ = shareExtService2.LJIJJ(shareServiceWrapper.LIZ, aweme, "teen_mode", "click_download_icon", interfaceC20710615uH);
            }
            Intrinsics.checkNotNull(downloadActionLJIJJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.interfaces.ITeenDownload");
            shareServiceWrapper.LIZIZ = downloadActionLJIJJ;
            if (downloadActionLJIJJ != null) {
                Activity activity2 = shareServiceWrapper.LIZ;
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("aweme");
                builder.getClass();
                downloadActionLJIJJ.LJ(activity2, new SharePackage(builder));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0400000_28(ShareServiceWrapper shareServiceWrapper, Aweme aweme, InterfaceC20710615uH interfaceC20710615uH, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l3 = shareServiceWrapper;
        this.l0 = aweme;
        this.l1 = interfaceC20710615uH;
        this.l2 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0400000_28(FeedCollectPresenterV2 feedCollectPresenterV2, FeedCollectView feedCollectView, View view, LongTouchListener longTouchListener, int i) {
        super(0);
        this.$t = i;
        this.l3 = feedCollectPresenterV2;
        this.l0 = feedCollectView;
        this.l2 = view;
        this.l1 = longTouchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS147S0400000_28(HalfPopupStyle1DialogFragment halfPopupStyle1DialogFragment, View view, C1322630kPi c1322630kPi, HalfPopupSlider halfPopupSlider, int i) {
        super(0);
        this.$t = i;
        this.l3 = halfPopupStyle1DialogFragment;
        this.l1 = view;
        this.l0 = c1322630kPi;
        this.l2 = halfPopupSlider;
    }
}
