package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C1035940cxJ;
import X.C1036270cxq;
import X.C1036530cyG;
import X.C1044620dBJ;
import X.C1061010dbk;
import X.C1061020dbl;
import X.C508660JqP;
import Y.ACListenerS25S0300000_24;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHLivePhotoLabelUIModule;
import com.ss.android.ugc.aweme.experiment.CommentPreviewEditSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedVHLivePhotoLabelPresenter extends AbstractC1035510cwc {
    public boolean i;
    public View j;
    public DuxPopover k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9038m;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedVHLivePhotoLabelUIModule.class;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHLivePhotoLabelPresenter(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = true;
        this.f9038m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 412));
    }

    @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        int iIntValue;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData2;
        List<Aweme> listZk1;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        Aweme awemeT;
        View view;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        Video video;
        VideoUrlModel playAddr;
        List<String> urlList;
        super.onBind(qModel);
        this.j = getQuery().find(R.id.o9r).view();
        DuxPopover duxPopoverBuild = null;
        int iIndexOf = 0;
        if (this.c && (((awemeT = T()) == null || (list = awemeT.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (video = imageUrlStruct.video) == null || (playAddr = video.getPlayAddr()) == null || (urlList = playAddr.getUrlList()) == null || CollectionsKt___CollectionsKt.getOrNull(urlList, 0) == null) && (view = this.j) != null)) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0cxI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QUIManager uiManager = this.a.getQContext().getUiManager();
                    this.a.getClass();
                    uiManager.setVisibility(CommentFeedVHLivePhotoLabelUIModule.class, 8);
                }
            });
        }
        Query queryFind = getQuery().find(R.id.m8_);
        Query queryFind2 = getQuery().find(R.id._2lv_res_0x7f0ab9ea);
        Comment comment = this.g;
        if (comment != null && (imageList = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0)) != null && commentImageStruct.isStatic()) {
            z = true;
        } else {
            z = false;
        }
        this.l = Boolean.valueOf(z);
        if (this.k == null) {
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(true);
                builder.setNeedArrow(true);
                String strLIZLLL = ((C1036270cxq) CommentPreviewEditSettings.LIZIZ.getValue()).LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "点击可切换为静图";
                }
                builder.setBubbleText(strLIZLLL);
                builder.setYOffset(UnitUtils.dp2px(5));
                builder.setArrowOffset(0.0f);
                builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse);
                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.white));
                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                duxPopoverBuild = builder.build();
            }
            this.k = duxPopoverBuild;
        }
        C1061010dbk c1061010dbk = new C1061010dbk();
        c1061010dbk.LIZ = "COMMENT_PREVIEW_LIVE_STATE_GUIDE";
        c1061010dbk.LIZ(1, 1);
        Integer numLJ = ((C1036270cxq) CommentPreviewEditSettings.LIZIZ.getValue()).LJ();
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 1;
        }
        c1061010dbk.LIZJ(iIntValue);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (C1061020dbl.LJII("COMMENT_PREVIEW_LIVE_STATE_GUIDE")) {
            C1061020dbl.LIZIZ("COMMENT_PREVIEW_LIVE_STATE_GUIDE");
            View view2 = this.j;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, (Runnable) this.f9038m.getValue(), 500L);
            }
        }
        View view3 = this.a.getView();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pr2);
        }
        ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(queryFind, queryFind2, 44);
        ALambdaS549S0200000_24 aLambdaS549S0200000_242 = new ALambdaS549S0200000_24(queryFind, queryFind2, 45);
        if (C1035940cxJ.LIZ(qModel) && !C1044620dBJ.LJJIL(this.g)) {
            aLambdaS549S0200000_24.invoke();
        } else {
            aLambdaS549S0200000_242.invoke();
        }
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData2 = c1036530cyGV.y) != null) {
            C1036530cyG c1036530cyGV2 = V();
            if (c1036530cyGV2 != null && (listZk1 = c1036530cyGV2.Zk1()) != null) {
                iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) listZk1, T());
            }
            mutableLiveData2.setValue(new Pair<>(Integer.valueOf(iIndexOf), Boolean.valueOf(!C1044620dBJ.LJJIL(this.g))));
        }
        this.i = !C1044620dBJ.LJJIL(this.g);
        getQuery().clickListener(new ACListenerS25S0300000_24(this, aLambdaS549S0200000_24, aLambdaS549S0200000_242, 10));
        C1036530cyG c1036530cyGV3 = V();
        if (c1036530cyGV3 != null && (mutableLiveData = c1036530cyGV3.v) != null) {
            mutableLiveData.observe(this.a, new C508660JqP(new ALambdaS908S0100000_24(this, 332)));
        }
    }
}
