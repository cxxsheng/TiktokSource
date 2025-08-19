package com.ss.android.ugc.aweme.base.module.player.widget.bottombar;

import X.AbstractC864200XoV;
import X.C1170690gSe;
import X.C864720XpL;
import X.C865370XqO;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.fragment.ClientParamsConfig;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.android.ugc.aweme.flowfeed.utils.ReadingBarHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoReadingEnterPresenter extends AbstractC864200XoV {
    public DmtTextView i;
    public ViewGroup j;
    public RemoteImageView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f8651m;

    public final void e0() {
        QLiveData<Integer> qLiveData;
        Integer value;
        C865370XqO c865370XqOU;
        QLiveData<Unit> qLiveData2;
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.w) != null && (value = qLiveData.getValue()) != null && value.intValue() == 2 && (c865370XqOU = U()) != null && (qLiveData2 = c865370XqOU.B) != null) {
            qLiveData2.setValue(null);
        }
    }

    public final void d0() {
        C865370XqO c865370XqOU;
        QLiveData<Integer> qLiveData;
        Integer value;
        C865370XqO c865370XqOU2;
        QLiveData<Unit> qLiveData2;
        QLiveData<Integer> qLiveData3;
        Integer value2;
        C865370XqO c865370XqOU3 = U();
        if (((c865370XqOU3 != null && (qLiveData3 = c865370XqOU3.w) != null && (value2 = qLiveData3.getValue()) != null && value2.intValue() == 0) || ((c865370XqOU = U()) != null && (qLiveData = c865370XqOU.w) != null && (value = qLiveData.getValue()) != null && value.intValue() == 1)) && (c865370XqOU2 = U()) != null && (qLiveData2 = c865370XqOU2.B) != null) {
            qLiveData2.setValue(null);
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoReadingEnterPresenter$onBindSafe$1] */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(final SearchCardParams model) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vg1);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vgz);
        this.k = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vg4);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vg6);
        this.f8651m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vvf);
        Context context = getView().getContext();
        Aweme aweme = model.f8617m;
        View view = getView();
        ViewGroup viewGroup2 = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        ReadingBarHelper.LIZLLL(context, aweme, viewGroup, this.k, this.i, model.getEventType(), C1170690gSe.LIZ, Boolean.TRUE, new IArticleHalfScreenPanelCallback() { // from class: com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoReadingEnterPresenter$onBindSafe$1
            @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
            public String getSource() {
                return "mix_search";
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
            public boolean isAddMask() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
            public void onPanelClose() {
                ClientParamsConfig clientParams;
                Aweme aweme2 = model.f8617m;
                if (aweme2 != null && (clientParams = ReadingBarDataHelperKt.getClientParams(aweme2)) != null && Intrinsics.areEqual(clientParams.isVideoPause(), Boolean.TRUE)) {
                    this.e0();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
            public void onPanelShow() {
                ClientParamsConfig clientParams;
                Aweme aweme2 = model.f8617m;
                if (aweme2 != null && (clientParams = ReadingBarDataHelperKt.getClientParams(aweme2)) != null && Intrinsics.areEqual(clientParams.isVideoPause(), Boolean.TRUE)) {
                    this.d0();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
            public void onShowHeightPercentChange(float f) {
                ClientParamsConfig clientParams;
                Aweme aweme2 = this.getAweme();
                if (aweme2 != null && (clientParams = ReadingBarDataHelperKt.getClientParams(aweme2)) != null && Intrinsics.areEqual(clientParams.isVideoPause(), Boolean.TRUE)) {
                    return;
                }
                if (f == 1.0f) {
                    this.d0();
                } else {
                    this.e0();
                }
            }
        });
        View view2 = getView();
        if (view2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) view2;
        }
        c0(viewGroup2, this.j, this.i, this.k, this.l, this.f8651m);
        C864720XpL c864720XpL = model.f8615J;
        if (c864720XpL != null) {
            c864720XpL.LJIJI(getView());
        }
    }
}
