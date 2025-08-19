package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget;

import X.AbstractC1071590dso;
import X.C1105450elQ;
import X.C1110230et8;
import X.C1110240et9;
import X.C1110250etA;
import X.C1110350etK;
import X.C11IZ;
import X.C1BKS;
import X.C1D5L;
import X.InterfaceC1110430etS;
import X.InterfaceC2206021BFl;
import Y.ACListenerS25S0300000_24;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosDetailWidgetStyleAB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ViewExposeChecker;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes44.dex */
public final class WidgetBarPresenter extends AbstractC1071590dso implements InterfaceC1110430etS, InterfaceC2206021BFl {
    public SmartImageView i;
    public DuxTextView j;
    public DuxTextView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7750m;
    public boolean n;
    public final ViewExposeChecker o = new ViewExposeChecker();

    @Override // X.InterfaceC2206021BFl
    public final float LJIIL() {
        return 0.5f;
    }

    @Override // X.InterfaceC2206021BFl
    public final void onHidden() {
    }

    @Override // X.InterfaceC2206021BFl
    public final View LJI() {
        return LJJIFFI();
    }

    @Override // X.InterfaceC2206021BFl
    public final Object LJIIZILJ() {
        return LJJJI().getAid();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        C11IZ.LIZIZ.LJ(this);
        this.o.cancel();
    }

    @Override // X.InterfaceC2206021BFl
    public final String getGroupId() {
        return String.valueOf(LJJJ().hashCode());
    }

    @Override // X.InterfaceC2206021BFl
    public final View LJIIJ() {
        LifecycleOwner lifecycleOwnerLJJJ = LJJJ();
        Intrinsics.checkNotNull(lifecycleOwnerLJJJ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        View view = ((Fragment) lifecycleOwnerLJJJ).getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.syk);
        }
        return null;
    }

    public final void LJJJJI() {
        boolean z;
        if (this.f7750m && !this.n) {
            z = true;
        } else {
            z = false;
        }
        ViewExtentionKt.LIZIZ(LJJIFFI(), z);
        if (z) {
            this.o.LIZ(this);
        } else {
            this.o.cancel();
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.i = (SmartImageView) LJJIII(R.id.iv_icon);
        this.j = (DuxTextView) LJJIII(R.id.tv_title);
        this.k = (DuxTextView) LJJIII(R.id.tv_subtitle);
        this.l = (DuxTextView) LJJIII(R.id._1lv_res_0x7f0ab39c);
    }

    @Override // X.InterfaceC2206021BFl
    public final void LJJIIZI() {
        if (!LJJIFFI().isShown()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_name", "hangout_widget_install");
        LJJJJ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_detail_bar_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget.WidgetBarPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.widget.WidgetBarPresenter", "mobShow", "()V", "0");
        if (OncePerDayBeat.LJ.LIZIZ()) {
            ((C1D5L) OncePerDayBeat.LJFF.getValue()).trigger();
            PhotosDetailWidgetShowNoClick photosDetailWidgetShowNoClick = PhotosDetailWidgetShowNoClick.LJ;
            if (!photosDetailWidgetShowNoClick.LIZIZ()) {
                photosDetailWidgetShowNoClick.LIZLLL();
            }
            ((C1D5L) PhotosDetailWidgetShowNoClick.LJFF.getValue()).trigger();
            if (!photosDetailWidgetShowNoClick.LIZIZ()) {
                PhotosDetailWidgetExitPeriod.LJ.getClass();
                ((C1D5L) PhotosDetailWidgetExitPeriod.LJFF.getValue()).trigger();
            }
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        String str;
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mob_page_enter_from", LJJIJL().getEventType()), TuplesKt.to("mob_aweme_type", Integer.valueOf(LJJJI().getAwemeType())), TuplesKt.to("mob_group_id", LJJJI().getAid()), TuplesKt.to("mob_author_id", LJJJI().authorUserId));
        C11IZ c11iz = C11IZ.LIZIZ;
        c11iz.LIZ(mapMutableMapOf, new ALambdaS932S0100000_48(this, 39));
        c11iz.LIZJ(this);
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            duxTextView.setText(PhotosDetailWidgetStyleAB.LJ);
        }
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 != null) {
            List<String> subTitle = PhotosDetailWidgetStyleAB.LIZ.getSubTitle();
            if (subTitle != null) {
                str = (String) CollectionsKt___CollectionsKt.random(subTitle, Random.Default);
            } else {
                str = null;
            }
            duxTextView2.setText(str);
        }
        if (this.i != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) PhotosDetailWidgetStyleAB.LIZLLL);
            lightenImageRequestBuilderLoad.into(this.i);
            lightenImageRequestBuilderLoad.display();
        }
        SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            int iLJJIJL = LargeFontStyleHelper.Attr.LJJIJL(getContext());
            ViewUtilsKt.LJIIJJI(iLJJIJL, iLJJIJL, smartImageView);
        }
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 != null) {
            ViewUtilsKt.LJIIIZ(duxTextView3, Integer.valueOf(LargeFontStyleHelper.Attr.LJJIL(getContext())));
        }
        int iLJJIJLIJ = LargeFontStyleHelper.Attr.LJJIJLIJ(getContext());
        DuxTextView duxTextView4 = this.k;
        if (duxTextView4 != null) {
            ViewUtilsKt.LJIIIZ(duxTextView4, Integer.valueOf(iLJJIJLIJ));
        }
        DuxTextView duxTextView5 = this.l;
        if (duxTextView5 != null) {
            ViewUtilsKt.LJIIIZ(duxTextView5, Integer.valueOf(iLJJIJLIJ));
        }
        View viewLJJIII = LJJIII(R.id.jb1);
        if (viewLJJIII != null) {
            int iLJJIJIL = LargeFontStyleHelper.Attr.LJJIJIL(getContext());
            ViewUtilsKt.LJIIJJI(iLJJIJIL, iLJJIJIL, viewLJJIII);
        }
        View viewLJJIFFI = LJJIFFI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIFFI, new ACListenerS25S0300000_24(viewLJJIFFI, mapMutableMapOf, this, 1));
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
    }

    public final void LJJJJ(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("enter_from", LJJIJL().getEventType());
        eventMapBuilder.appendParam("author_id", LJJJI().getAuthorUid());
        eventMapBuilder.appendParam("group_id", LJJJI().getAid());
        eventMapBuilder.appendParam("aweme_type", LJJJI().getAwemeType());
        eventMapBuilder.appendParam("is_note", AwemeUtilKt.isFromNotes(LJJJI()) ? 1 : 0);
    }

    @Override // X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK c1110350etK, String str) {
        C1105450elQ.LJFF(c1110350etK, str);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LJ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LIZJ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        C1105450elQ.LIZ(c1110350etK, c1110250etA);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
        if (!C1BKS.b.LIZJ(desktopAppGuideClickInfo.LIZIZ) || !Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType())) {
            return;
        }
        this.n = true;
        LJJJJI();
    }
}
