package com.ss.android.ugc.aweme.feed.cocreate.modules;

import X.C1025120cfr;
import X.C1318760kJT;
import X.C21618419cJ;
import X.C23571095i;
import X.C23573095k;
import X.InterfaceC1659530tB6;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS238S0100000_4;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class FeedCocreatorsNewStyleBasePresenter extends FeedKtAsyncPresenter {
    public void LJJJLIIL(CoCreatorStruct cocreator, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(cocreator, "cocreator");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
    }

    public abstract void LJJJZ();

    public final AsyncQuery LJJJJLL() {
        if (this.b != null) {
            return getQuery();
        }
        return null;
    }

    public void LJJJLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().activity()), R.layout.__res_0x7f0d088a, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new LinearLayout.LayoutParams(C23573095k.LIZLLL(46), -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d11);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DraweeView draweeView = (DraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        getQuery().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060078);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        gradientDrawable.setShape(1);
        draweeView.setBackground(gradientDrawable);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        Intrinsics.checkNotNullParameter(fragmentActivityActivity, "<this>");
        Drawable drawable = ResourcesCompat.getDrawable(fragmentActivityActivity.getResources(), R.drawable.__res_0x7f082b44, null);
        if (numValueOf != null) {
            drawable = DrawableDslKt.tintDrawable(numValueOf.intValue(), drawable);
        }
        draweeView.setImageDrawable(drawable);
        draweeView.setContentDescription("更多");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(draweeView, new ACListenerS42S0100000_4(this, 252));
    }

    public void LJJL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        getQuery().LJJ(new ALambdaS529S0200000_4(this, (FeedCocreatorsNewStyleBasePresenter) LJJJJLI(aweme), (List<CoCreatorStruct>) 30));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        Activity activityP = null;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        }
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            QLiveData<C23571095i> qLiveData = ((CoCreateVM) ViewModelProviders.of(fragmentActivity).get(CoCreateVM.class)).a;
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData.observe(feedItemFragment, new AObserverS238S0100000_4(this, 20));
        }
    }

    public final List<CoCreatorStruct> LJJJJLI(Aweme aweme) {
        User author;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ArrayList arrayList = new ArrayList();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
            arrayList.add(C21618419cJ.LIZLLL(aweme, author));
        }
        arrayList.addAll(CoCreatorUtils.LIZJ(aweme));
        return arrayList;
    }

    public final void LJJJJZ(List<CoCreatorStruct> cocreators) {
        ViewGroup viewGroup;
        boolean z;
        int size;
        Intrinsics.checkNotNullParameter(cocreators, "cocreators");
        View view = getView();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            int i = 0;
            if (cocreators.size() <= 4) {
                size = cocreators.size();
                z = false;
            } else {
                z = true;
                size = 3;
                LJJJLIIL(cocreators.get(0), viewGroup);
                i = 0 + 1;
            }
            while (i < size) {
                LJJJLIIL(cocreators.get(i), viewGroup);
                i++;
            }
            if (z) {
                LJJJLL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(qModel instanceof VideoItemParams) || !(view instanceof ViewGroup) || (aweme = (videoItemParams = (VideoItemParams) qModel).getAweme()) == null) {
            return;
        }
        LJJL(aweme);
        C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "key_co_creator_group_show_or_hide");
        }
    }
}
