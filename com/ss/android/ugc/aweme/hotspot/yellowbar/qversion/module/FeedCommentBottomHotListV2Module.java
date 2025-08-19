package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module;

import X.C1320610kMS;
import X.C1320760kMh;
import X.C21571619Nn;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.utils.ColorUtilsKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedCommentBottomHotListV2Module extends FeedBottomHotListV2Module {
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "comment_desc_bar";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCommentBottomHotListV2Module";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.COMMENT;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C1320610kMS(false));
        qGroupPresenter.add(new C1320760kMh());
        return qGroupPresenter;
    }

    public FeedCommentBottomHotListV2Module(String str) {
        super(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0912, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        C21571619Nn c21571619Nn = new C21571619Nn(context, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, BottomBarName.TRENDING_PAGE);
        Context context2 = c21571619Nn.LIZ;
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            c21571619Nn.LIZLLL(40, 8, 8, 16, 16);
            if (commentServiceLLLL.LJJII(fragmentActivity)) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f06001d);
                float[] fArr = new float[8];
                do {
                    fArr[i] = 4.0f;
                    i++;
                } while (i < 8);
                c21571619Nn.LJFF(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, fArr);
            } else if (commentServiceLLLL.LJJIJIL(fragmentActivity)) {
                int i2 = ColorUtilsKt.parserColorDefault("#0FFFFFFF", ResUtilKt.getColor(R.color.__res_0x7f060078));
                float[] fArr2 = new float[8];
                do {
                    fArr2[i] = 4.0f;
                    i++;
                } while (i < 8);
                c21571619Nn.LJFF(i2, fArr2);
            } else {
                int i3 = ColorUtilsKt.parserColorDefault("#08161823", ResUtilKt.getColor(R.color.__res_0x7f060078));
                float[] fArr3 = new float[8];
                do {
                    fArr3[i] = 4.0f;
                    i++;
                } while (i < 8);
                c21571619Nn.LJFF(i3, fArr3);
            }
        }
        c21571619Nn.LIZJ();
        return c21571619Nn.LIZ();
    }
}
