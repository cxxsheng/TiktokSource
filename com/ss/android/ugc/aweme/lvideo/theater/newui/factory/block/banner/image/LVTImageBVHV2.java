package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.image;

import X.C09DR;
import X.C09HI;
import X.C09J1;
import X.C09J2;
import X.C09K0;
import X.C1109004Fh;
import X.C1689230tx0;
import X.C2227308hI;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.BannerRootModuleV2;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class LVTImageBVHV2 extends C09J2<C09K0> {
    public final Fragment n;
    public final C1689230tx0 o;
    public final QUIManager p;
    public final Query q;
    public Job r;
    public final AObjectS144S0100000_4 s;

    /* loaded from: classes20.dex */
    public static final class Factory implements IBannerViewHolderFactory {
        public final Fragment LIZ;
        public final String LIZIZ;

        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final String getKey() {
            return this.LIZIZ;
        }

        public Factory(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.LIZ = fragment;
            this.LIZIZ = "_image";
        }

        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final BannerViewHolder newInstance(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (this.LIZ.getActivity() == null) {
                final View view = new View(parent.getContext());
                return new BannerViewHolder(view) { // from class: X.0hs6
                    @Override // com.bytedance.dux.banner.BannerViewHolder
                    public final void onBind(BannerData data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                    }
                };
            }
            QUIManager qUIManager = new QUIManager();
            BannerRootModuleV2 bannerRootModuleV2 = new BannerRootModuleV2(this.LIZ);
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(bannerRootModuleV2, context);
            Fragment fragment = this.LIZ;
            C09HI c09hi = (C09HI) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment, 379), 380), null).getValue();
            Fragment fragment2 = this.LIZ;
            return new LVTImageBVHV2(this.LIZ, c09hi, (C1689230tx0) FragmentViewModelLazyKt.createViewModelLazy(fragment2, Reflection.getOrCreateKotlinClass(C1689230tx0.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26(fragment2, 381), 382), null).getValue(), qUIManager);
        }
    }

    @Override // X.C09J2, com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        super.onSelect();
        l2();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        this.p.unbind(BannerRootModuleV2.class);
    }

    public final void l2() {
        Job job = this.r;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (!isSelected()) {
            return;
        }
        this.r = BuildersKt__Builders_commonKt.launch$default(getSelectScope(), null, null, new LVTImageBVHV2$markDelayPlayDone$1(this, null), 3, null);
    }

    @Override // X.C09J2
    public final void k2(C09J1 c09j1) {
        InterfaceC1684230tow interfaceC1684230towLIZIZ;
        C09DR player;
        C09K0 data = (C09K0) c09j1;
        Intrinsics.checkNotNullParameter(data, "data");
        Aweme aweme = data.a.getAweme();
        if (aweme != null && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.p)) != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.LJJJJZI(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, null));
        }
    }

    @Override // X.C09J2, com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        if (!(data instanceof C09K0)) {
            return;
        }
        this.p.bind(BannerRootModuleV2.class, (QModel) data);
        EntItemBaseInfo baseInfo = ((C09K0) data).a.getBaseInfo();
        if (baseInfo == null || (urlModel = baseInfo.getCover()) == null) {
            urlModel = new UrlModel();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.with(this.itemView.getContext());
        lightenImageRequestBuilderLoad.into((ISmartImageView) this.q.find(R.id.p_r_res_0x7f0a6c27).view());
        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060040);
        lightenImageRequestBuilderLoad.LJIJJ = new C1109004Fh();
        lightenImageRequestBuilderLoad.display();
        this.o.b.observe(this.n, this.s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTImageBVHV2(Fragment fragment, C09HI trackVM, C1689230tx0 bannerVM, QUIManager uiManager) {
        super(fragment, trackVM, bannerVM, uiManager.rootView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.n = fragment;
        this.o = bannerVM;
        this.p = uiManager;
        this.q = new Query(uiManager.rootView());
        this.s = new AObjectS144S0100000_4(this, CameraPositionSearchWaitTime.DEFAULT);
    }
}
