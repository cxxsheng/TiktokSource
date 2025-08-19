package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import X.AbstractC1380470lv0;
import X.C0X0R;
import X.C1373670lk2;
import X.C1380200luZ;
import X.C1380360lup;
import X.C418520GMl;
import X.InterfaceC1380260luf;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.SearchStickerListAdapter;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS66S0301000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SearchStickerListAdapter extends LoadMoreRecyclerViewAdapter {
    public final Function3<C1380200luZ, Integer, Function0<Unit>, Unit> a;
    public final InterfaceC1380260luf b;
    public final ArrayList<C1380200luZ> c;
    public boolean d;
    public boolean e;
    public final Drawable f;

    @Override // com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter
    public final int getFooterHeight(View view) {
        return 10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        ?? r1 = this.e;
        int i = r1;
        if (this.d) {
            i = r1 + 1;
        }
        return this.c.size() + i;
    }

    public final void LLLLIL() {
        try {
            notifyDataSetChanged();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.SearchStickerListAdapter", "safeNotifyDataSetChanged", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, e);
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.e) {
            return 2;
        }
        if (i != this.c.size() || !this.d || this.e) {
            if (i == this.c.size() + 1 && this.d && this.e) {
                return 3;
            }
            C1380200luZ c1380200luZ = this.c.get(i - (this.e ? 1 : 0));
            Intrinsics.checkNotNullExpressionValue(c1380200luZ, "get(...)");
            Integer source = c1380200luZ.LIZ.getSource();
            if (source == null || source.intValue() != 1) {
                return 1;
            }
            return 0;
        }
        return 3;
    }

    public final class ThirdStickerViewHolder extends AbstractC1380470lv0 {
        public final View c;
        public final /* synthetic */ SearchStickerListAdapter d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThirdStickerViewHolder(SearchStickerListAdapter searchStickerListAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = searchStickerListAdapter;
            this.c = view;
        }

        @Override // X.AbstractC1380470lv0
        public final void h2(C1380200luZ model, int i) {
            String url;
            Intrinsics.checkNotNullParameter(model, "model");
            View view = this.c;
            view.setContentDescription(view.getResources().getString(R.string.__res_0x7f1185e8));
            ProviderEffect.StickerBean thumbnailSticker = model.LIZ.getThumbnailSticker();
            if (thumbnailSticker != null && (url = thumbnailSticker.getUrl()) != null) {
                SearchStickerListAdapter searchStickerListAdapter = this.d;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                lightenImageRequestBuilderLoad.into(this.a);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad.LJIIZILJ = searchStickerListAdapter.f;
                lightenImageRequestBuilderLoad.display();
            }
            C1373670lk2.LJ(this.c, 300, new ALambdaS66S0301000_29(this.d, model, i, this, 0));
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof AbstractC1380470lv0) {
            if (this.e) {
                C1380200luZ c1380200luZ = this.c.get(i - 1);
                Intrinsics.checkNotNullExpressionValue(c1380200luZ, "get(...)");
                ((AbstractC1380470lv0) viewHolder).h2(c1380200luZ, i);
            } else {
                C1380200luZ c1380200luZ2 = this.c.get(i);
                Intrinsics.checkNotNullExpressionValue(c1380200luZ2, "get(...)");
                ((AbstractC1380470lv0) viewHolder).h2(c1380200luZ2, i + 1);
            }
            this.b.LIZ(viewHolder, i);
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fef, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Qeh
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w8__res_0x7f0a97ad);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText("暂时没有更多了");
                            }
                        };
                    }
                    throw new IllegalStateException("Not Support Type");
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fef, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0QeZ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w8__res_0x7f0a97ad);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText("没有搜索到贴纸，你可以试试以下贴纸");
                    }
                };
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new ThirdStickerViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new AbstractC1380470lv0(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4) { // from class: X.0lum
            public final View c;
            public final /* synthetic */ SearchStickerListAdapter d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "view");
                this.d = this;
                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
            }

            @Override // X.AbstractC1380470lv0
            public final void h2(C1380200luZ model, int i2) {
                Intrinsics.checkNotNullParameter(model, "model");
                UrlModel iconUrl = model.LIZ.getIconUrl();
                if (iconUrl != null) {
                    SearchStickerListAdapter searchStickerListAdapter = this.d;
                    if (!iconUrl.getUrl_list().isEmpty()) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl.getUrl_list().get(0));
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad.into(this.a);
                        lightenImageRequestBuilderLoad.LJIIZILJ = searchStickerListAdapter.f;
                        lightenImageRequestBuilderLoad.display();
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new View.OnClickListener() { // from class: X.04iT
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1215404iT.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1215404iT viewOnClickListenerC1215404iT, View view) {
                        String simpleName;
                        viewOnClickListenerC1215404iT.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1215404iT.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.SearchStickerListAdapter$LokiStickerViewHolder$bindViewHolder$2", "com_ss_android_ugc_aweme_tools_infini_sticker_panel_feature_ui_SearchStickerListAdapter$LokiStickerViewHolder$bindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        };
    }

    public SearchStickerListAdapter(Resources resources, Function3 onThirdContentClick, C1380360lup eventListener) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(onThirdContentClick, "onThirdContentClick");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.a = onThirdContentClick;
        this.b = eventListener;
        this.c = new ArrayList<>();
        this.f = C0X0R.LJ(resources.getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061c27));
    }
}
