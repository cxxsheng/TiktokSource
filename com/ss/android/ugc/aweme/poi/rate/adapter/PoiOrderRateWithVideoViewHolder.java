package com.ss.android.ugc.aweme.poi.rate.adapter;

import X.C0XNL;
import X.C207494161h;
import X.C20778616Cn;
import X.C411310Fxm;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes2.dex */
public final class PoiOrderRateWithVideoViewHolder extends JediSimpleViewHolder<C20778616Cn> {
    public final RecyclerView a;
    public final String b;
    public final int c;
    public final int d;
    public final Lazy e;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C20778616Cn item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PoiOrderRateWithVideoViewHolder(ViewGroup parent, RecyclerView recyclerView, String trackerData) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d294d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.a = recyclerView;
        this.b = trackerData;
        int screenWidth = (int) ((UIUtils.getScreenWidth(this.itemView.getContext()) - UIUtils.dip2Px(this.itemView.getContext(), 20.0f)) / 2);
        this.c = screenWidth;
        this.d = (screenWidth * 236) / 178;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PoiSpuRateListViewModel.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 87));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C20778616Cn c20778616Cn, int i, List list) {
        UrlModel labelThumb;
        ImageInfo imageInfo;
        C20778616Cn item = c20778616Cn;
        Intrinsics.checkNotNullParameter(item, "item");
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.a.getLayoutManager();
        if (gridLayoutManager != null) {
            int spanIndex = gridLayoutManager.getSpanSizeLookup().getSpanIndex(i, 2);
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e_z_res_0x7f0a26b0).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.height = this.d;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e_z_res_0x7f0a26b0), layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = this.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.width = this.c;
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 8.0f);
            if (spanIndex % 2 == 0) {
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 8.0f);
                marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f);
            } else {
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f);
                marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 8.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
        }
        C411310Fxm c411310Fxm = item.LIZ;
        if (c411310Fxm != null) {
            final Aweme awemeLIZ = c411310Fxm.LIZ();
            if (awemeLIZ != null) {
                Video video = awemeLIZ.getVideo();
                if (video == null || (labelThumb = video.getCover()) == null) {
                    List<ImageInfo> imageInfos = awemeLIZ.getImageInfos();
                    if (imageInfos != null && (imageInfo = (ImageInfo) CollectionsKt___CollectionsKt.firstOrNull((List) imageInfos)) != null) {
                        labelThumb = imageInfo.getLabelThumb();
                    } else {
                        labelThumb = null;
                    }
                }
                ((AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e_5_res_0x7f0a26b6)).LJI(labelThumb);
                FrescoHelper.LJIIL((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e_5_res_0x7f0a26b6), labelThumb, ((AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e_5_res_0x7f0a26b6)).getControllerListener());
                if (TextUtils.isEmpty(awemeLIZ.getDesc())) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ggf)).setText(R.string.__res_0x7f116a7c);
                } else {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ggf)).setText(awemeLIZ.getDesc());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.rate.adapter.PoiOrderRateWithVideoViewHolder$onBind$1$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, PoiOrderRateWithVideoViewHolder$onBind$1$1$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(PoiOrderRateWithVideoViewHolder$onBind$1$1$1 poiOrderRateWithVideoViewHolder$onBind$1$1$1, View view) {
                        String simpleName;
                        PoiOrderRateWithVideoViewHolder poiOrderRateWithVideoViewHolder = poiOrderRateWithVideoViewHolder$onBind$1$1$1.a;
                        poiOrderRateWithVideoViewHolder.withState((JediViewModel) poiOrderRateWithVideoViewHolder.e.getValue(), new ALambdaS515S0200000_42(poiOrderRateWithVideoViewHolder$onBind$1$1$1.a, awemeLIZ, 76));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(poiOrderRateWithVideoViewHolder$onBind$1$1$1.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.rate.ada.PoiOrderRateWithVideoViewHolder$onBind$1$1$1", "com_ss_android_ugc_aweme_poi_rate_adapter_PoiOrderRateWithVideoViewHolder$onBind$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            FrescoHelper.LJIIJJI(c411310Fxm.LJFF().getAvatarThumb(), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bcx));
            ((RatingBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yxo)).setStar(Float.parseFloat(c411310Fxm.LIZLLL()));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fo3)).setText(C207494161h.LIZ(c411310Fxm.LIZIZ() * 1000));
        }
    }
}
