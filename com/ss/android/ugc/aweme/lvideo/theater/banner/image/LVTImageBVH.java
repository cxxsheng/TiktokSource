package com.ss.android.ugc.aweme.lvideo.theater.banner.image;

import X.AbstractC2393609Jj;
import X.C09HI;
import X.C1109004Fh;
import X.C2227308hI;
import X.C2394009Jn;
import X.C2394409Jr;
import X.C2398109Lc;
import X.C2398209Ld;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene;
import com.ss.ugc.aweme.AlbumInfoStruct;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class LVTImageBVH extends AbstractC2393609Jj<C2394409Jr> {

    /* renamed from: m, reason: collision with root package name */
    public final Fragment f11136m;
    public final C2394009Jn n;
    public final QUIManager o;
    public final Query p;
    public Job q;
    public final AObjectS144S0100000_4 r;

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
                return new BannerViewHolder(view) { // from class: X.09K5
                    @Override // com.bytedance.dux.banner.BannerViewHolder
                    public final void onBind(BannerData data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                    }
                };
            }
            QUIManager qUIManager = new QUIManager();
            BannerImageRootModule bannerImageRootModule = new BannerImageRootModule(this.LIZ);
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(bannerImageRootModule, context);
            Fragment fragment = this.LIZ;
            C09HI c09hi = (C09HI) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 506), (Function0<Unit>) 930), null).getValue();
            Fragment fragment2 = this.LIZ;
            return new LVTImageBVH(this.LIZ, c09hi, (C2394009Jn) FragmentViewModelLazyKt.createViewModelLazy(fragment2, Reflection.getOrCreateKotlinClass(C2394009Jn.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment2, 507), (Function0<Unit>) 931), null).getValue(), qUIManager);
        }
    }

    @Override // X.AbstractC2393609Jj, com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        super.onSelect();
        j2();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        this.o.unbind(BannerImageRootModule.class);
    }

    public final void j2() {
        Job job = this.q;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (!isSelected()) {
            return;
        }
        this.q = BuildersKt__Builders_commonKt.launch$default(getSelectScope(), null, null, new LVTImageBVH$markDelayPlayDone$1(this, null), 3, null);
    }

    @Override // X.AbstractC2393609Jj, com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        if (!(data instanceof C2394409Jr)) {
            return;
        }
        this.o.bind(BannerImageRootModule.class, (QModel) data);
        C2394409Jr c2394409Jr = (C2394409Jr) data;
        UrlModel icon = c2394409Jr.a.getIcon();
        String str = null;
        if (icon == null) {
            AlbumInfoStruct albumInfo = c2394409Jr.a.getAlbumInfo();
            if (albumInfo != null) {
                icon = albumInfo.cover;
            } else {
                icon = null;
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
        lightenImageRequestBuilderLoad.with(this.itemView.getContext());
        lightenImageRequestBuilderLoad.into((ISmartImageView) this.p.find(R.id.p_r_res_0x7f0a6c27).view());
        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060091);
        lightenImageRequestBuilderLoad.LJIJJ = new C1109004Fh();
        C2398109Lc c2398109Lc = new C2398109Lc(LVImageScene.THEATER_BANNER);
        c2398109Lc.LIZLLL = true;
        AlbumInfoStruct albumInfo2 = c2394409Jr.a.getAlbumInfo();
        if (albumInfo2 != null) {
            str = albumInfo2.albumId;
        }
        c2398109Lc.LIZIZ = str;
        C2398209Ld.LIZ(lightenImageRequestBuilderLoad, c2398109Lc);
        C2394009Jn c2394009Jn = this.n;
        if (c2394009Jn != null && (mutableLiveData = c2394009Jn.b) != null) {
            mutableLiveData.observe(this.f11136m, this.r);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTImageBVH(Fragment fragment, C09HI trackVM, C2394009Jn bannerVM, QUIManager uiManager) {
        super(fragment, trackVM, bannerVM, uiManager.rootView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.f11136m = fragment;
        this.n = bannerVM;
        this.o = uiManager;
        this.p = new Query(uiManager.rootView());
        this.r = new AObjectS144S0100000_4(this, 197);
    }
}
