package com.ss.android.ugc.aweme.teen.search.ui.adapter;

import X.AbstractC1331410kds;
import X.C08SP;
import X.C09ET;
import X.C10K4;
import X.C2227308hI;
import X.C555670Lk2;
import X.InterfaceC1310810k6e;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenSearchAlbumFeedViewHolder extends AbstractC1331410kds<TeenSearchAlbumPair> {
    public final InterfaceC1310810k6e f;
    public final DmtTextView g;
    public final Lazy h;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        UrlModel clipCover;
        TeenAlbumInfo album;
        TeenSearchAlbumPair teenSearchAlbumPair = (TeenSearchAlbumPair) this.a;
        if (teenSearchAlbumPair != null && (album = teenSearchAlbumPair.getAlbum()) != null) {
            clipCover = album.getClipCover();
        } else {
            clipCover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(clipCover));
        int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
        }
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.callerId("AlbumFeedViewHolder");
        lightenImageRequestBuilderLoad.display(new C555670Lk2("teen_search_album_feed"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        String albumId;
        TeenSearchAlbumPair teenSearchAlbumPair;
        TeenAlbumInfo album;
        Intrinsics.checkNotNullParameter(event, "event");
        TeenSearchAlbumPair teenSearchAlbumPair2 = (TeenSearchAlbumPair) this.a;
        if (teenSearchAlbumPair2 != null && (album = teenSearchAlbumPair2.getAlbum()) != null) {
            albumId = album.getAlbumId();
        } else {
            albumId = null;
        }
        if (Intrinsics.areEqual(albumId, event.LIZ.getAlbumId()) && (teenSearchAlbumPair = (TeenSearchAlbumPair) this.a) != null) {
            teenSearchAlbumPair.setAlbum(event.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenSearchAlbumFeedViewHolder(final View itemView, InterfaceC1310810k6e interfaceC1310810k6e, C08SP getSearchMobParams) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(getSearchMobParams, "getSearchMobParams");
        this.f = interfaceC1310810k6e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z5g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        float fDip2Px = UIUtils.dip2Px(itemView.getContext(), 4.0f);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 958));
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z5f);
        this.b = smartImageView;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(fDip2Px);
        smartImageView.setCircleOptions(builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.0k6a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                String str;
                if (((TeenSearchAlbumPair) this.a.a).isRecommend()) {
                    str = "search_result_recommend";
                } else {
                    str = "search_result";
                }
                InterfaceC1310810k6e interfaceC1310810k6e2 = this.a.f;
                if (interfaceC1310810k6e2 != null) {
                    Context context = itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    T t2 = this.a.a;
                    Intrinsics.checkNotNullExpressionValue(t2, "access$getMData$p(...)");
                    int adapterPosition = this.a.getAdapterPosition();
                    SmartImageView smartImageView2 = this.a.b;
                    Intrinsics.checkNotNullExpressionValue(smartImageView2, "access$getMCoverView$p$s-1559962468(...)");
                    interfaceC1310810k6e2.F7(context, (TeenSearchAlbumPair) t2, adapterPosition, str, smartImageView2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }
        });
    }
}
