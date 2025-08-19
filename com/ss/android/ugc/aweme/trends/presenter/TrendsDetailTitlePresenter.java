package com.ss.android.ugc.aweme.trends.presenter;

import X.C02SC;
import X.C1332480kfb;
import X.C1334870kjS;
import X.C1337120kn5;
import Y.ACListenerS65S0100000_28;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.DetailPageType;
import com.ss.android.ugc.aweme.music.model.IDetailActivityResource;
import com.ss.android.ugc.aweme.music.model.MusicActivityResourceInfo;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.tool.TrendsDetailBottomController;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TrendsDetailTitlePresenter {
    public final Activity LIZ;
    public final TrendsDetailActivityPageData LIZIZ;
    public final ViewModelProvider LIZJ;
    public final LifecycleOwner LIZLLL;
    public final TrendsDetailAwemeViewModel LJ;
    public View LJFF;
    public ViewGroup LJI;
    public DmtTextView LJII;
    public DmtTextView LJIIIIZZ;
    public ImageView LJIIIZ;
    public SmartImageView LJIIJ;
    public C1337120kn5 LJIIJJI;
    public TrendsInfo LJIIL;

    public final TrendsInfo LIZLLL() {
        TrendsInfo trendsInfo = this.LJIIL;
        if (trendsInfo == null) {
            return this.LIZIZ.getTrendsInfo();
        }
        return trendsInfo;
    }

    public final void LIZIZ(IDetailActivityResource iDetailActivityResource) {
        SmartImageView smartImageView;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        String icon;
        List<MusicActivityResourceInfo> activityResourceInfos;
        if (iDetailActivityResource == null || this.LJIIJJI != null) {
            return;
        }
        C1337120kn5 c1337120kn5 = null;
        if (Intrinsics.areEqual(iDetailActivityResource.getDisableActivitySetting(), Boolean.TRUE) || ((activityResourceInfos = iDetailActivityResource.getActivityResourceInfos()) != null && !activityResourceInfos.isEmpty())) {
            c1337120kn5 = new C1337120kn5(iDetailActivityResource, DetailPageType.TENDS_DETAIL_PAGE);
        }
        this.LJIIJJI = c1337120kn5;
        if (c1337120kn5 != null && c1337120kn5.LIZIZ() && (smartImageView = this.LJIIJ) != null) {
            MusicActivityResourceInfo musicActivityResourceInfo = c1337120kn5.LIZJ;
            if (musicActivityResourceInfo != null && (icon = musicActivityResourceInfo.getIcon()) != null && icon.length() != 0) {
                lightenImageRequestBuilderLoad = Lighten.load(icon);
            } else {
                lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f084960);
            }
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS65S0100000_28(this, 89));
            C02SC.LIZ(new ALambdaS859S0100000_28(this, 999));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r5) {
        /*
            r4 = this;
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = "trends_page"
            r5.appendParam(r0, r1)
            java.lang.String r0 = "enter_method"
            r5.appendParam(r0, r1)
            com.ss.ugc.aweme.TrendsInfo r0 = r4.LIZLLL()
            r3 = 0
            if (r0 == 0) goto L80
            long r0 = r0.musicId
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L19:
            java.lang.String r0 = "music_id"
            r5.appendParam(r0, r1)
            com.ss.ugc.aweme.TrendsInfo r0 = r4.LIZLLL()
            if (r0 == 0) goto L7e
            long r0 = r0.id
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L2a:
            java.lang.String r0 = "trends_id"
            r5.appendParam(r0, r1)
            com.ss.ugc.aweme.TrendsInfo r0 = r4.LIZLLL()
            if (r0 == 0) goto L7c
            java.lang.String r1 = r0.title
        L37:
            java.lang.String r0 = "trends_name"
            r5.appendParam(r0, r1)
            X.0kn5 r0 = r4.LJIIJJI
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.music.model.MusicActivityResourceInfo r2 = r0.LIZJ
            if (r2 == 0) goto L7a
            java.lang.String r1 = r2.getConfigurationType()
        L48:
            java.lang.String r0 = "configuration_type"
            r5.appendParam(r0, r1)
            if (r2 == 0) goto L77
            java.lang.String r1 = r2.getConfigurationId()
        L53:
            java.lang.String r0 = "configuration_id"
            r5.appendParam(r0, r1)
            java.lang.String r1 = "is_trends_page"
            java.lang.String r0 = "1"
            r5.appendParam(r1, r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto L71
            X.0JWy r0 = r0.accountService()
            if (r0 == 0) goto L71
            java.lang.String r3 = r0.getCurrentUserID()
        L71:
            java.lang.String r0 = "uid"
            r5.appendParam(r0, r3)
            return
        L77:
            r1 = r3
            goto L53
        L79:
            r2 = r3
        L7a:
            r1 = r3
            goto L48
        L7c:
            r1 = r3
            goto L37
        L7e:
            r1 = r3
            goto L2a
        L80:
            r1 = r3
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.presenter.TrendsDetailTitlePresenter.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    public final void LIZJ(TrendsInfo trendsInfo, boolean z) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        int i2;
        Object layoutParams3;
        String str;
        this.LJIIL = trendsInfo;
        DmtTextView dmtTextView = this.LJII;
        ConstraintLayout.LayoutParams layoutParams4 = null;
        if (dmtTextView != null) {
            if (trendsInfo != null) {
                str = trendsInfo.title;
            } else {
                str = null;
            }
            dmtTextView.setText(str);
        }
        if (C1334870kjS.LIZ()) {
            DmtTextView dmtTextView2 = this.LJII;
            if (dmtTextView2 != null) {
                layoutParams = dmtTextView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.bottomToBottom = 0;
                }
            } else {
                layoutParams2 = null;
            }
            DmtTextView dmtTextView3 = this.LJII;
            if (dmtTextView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, layoutParams2);
            }
            if (C1332480kfb.LIZ.LJFF()) {
                DmtTextView dmtTextView4 = this.LJIIIIZZ;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(8);
                }
            } else {
                DmtTextView dmtTextView5 = this.LJIIIIZZ;
                if (dmtTextView5 != null) {
                    if (z) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    dmtTextView5.setVisibility(i2);
                    DmtTextView dmtTextView6 = this.LJIIIIZZ;
                    if (dmtTextView6 != null) {
                        layoutParams3 = dmtTextView6.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams4.topToBottom = R.id.dm;
                        layoutParams4.bottomToBottom = -1;
                        layoutParams4.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                    }
                    DmtTextView dmtTextView7 = this.LJIIIIZZ;
                    if (dmtTextView7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView7, layoutParams4);
                    }
                    dmtTextView5.setText(TrendsDetailUtils.LIZLLL(this.LIZ, trendsInfo, this.LJ, this.LIZIZ));
                }
            }
        } else {
            DmtTextView dmtTextView8 = this.LJIIIIZZ;
            if (dmtTextView8 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                dmtTextView8.setVisibility(i);
                dmtTextView8.setText(TrendsDetailUtils.LIZLLL(this.LIZ, trendsInfo, this.LJ, this.LIZIZ));
            }
        }
        if (C1332480kfb.LIZ.LJ()) {
            ViewGroup viewGroup = this.LJI;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.LJI;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    public TrendsDetailTitlePresenter(FragmentActivity activity, TrendsDetailActivityPageData activityPageData, ViewModelProvider viewModelProvider, TrendsDetailBottomController controller, FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activityPageData, "activityPageData");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = activity;
        this.LIZIZ = activityPageData;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = lifecycleOwner;
        this.LJ = (TrendsDetailAwemeViewModel) viewModelProvider.get(TrendsDetailAwemeViewModel.class);
    }
}
