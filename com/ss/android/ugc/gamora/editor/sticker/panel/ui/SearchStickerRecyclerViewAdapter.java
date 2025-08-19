package com.ss.android.ugc.gamora.editor.sticker.panel.ui;

import X.AbstractC1379030lsg;
import X.C0X0R;
import X.C1373670lk2;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import X.InterfaceC1379800ltv;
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
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.SearchStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS66S0301000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SearchStickerRecyclerViewAdapter extends LoadMoreRecyclerViewAdapter {
    public final InterfaceC1379660lth a;
    public final InterfaceC1379550ltW b;
    public final InterfaceC1379800ltv c;
    public final InterfaceC1380260luf d;
    public final ArrayList<InfoStickerEffect> e;
    public boolean f;
    public boolean g;
    public final Drawable h;

    @Override // com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter
    public final int getFooterHeight(View view) {
        return 10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        ?? r1 = this.g;
        int i = r1;
        if (this.f) {
            i = r1 + 1;
        }
        return this.e.size() + i;
    }

    public final void LLLLJI(boolean z) {
        this.f = z;
        notifyDataSetChanged();
    }

    public final void LLLLL(boolean z) {
        this.g = z;
        notifyDataSetChanged();
    }

    public final void LLLLIL(List<InfoStickerEffect> newStickers) {
        Intrinsics.checkNotNullParameter(newStickers, "newStickers");
        int size = this.e.size();
        this.e.addAll(newStickers);
        notifyItemRangeInserted(size, newStickers.size());
    }

    public final void LLLLLIL(List<InfoStickerEffect> newStickers) {
        Intrinsics.checkNotNullParameter(newStickers, "newStickers");
        this.e.clear();
        this.e.addAll(newStickers);
        notifyDataSetChanged();
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.g) {
            return 2;
        }
        if (i != this.e.size() || !this.f || this.g) {
            if (i == this.e.size() + 1 && this.f && this.g) {
                return 3;
            }
            InfoStickerEffect infoStickerEffect = this.e.get(i - (this.g ? 1 : 0));
            Intrinsics.checkNotNullExpressionValue(infoStickerEffect, "get(...)");
            Integer source = infoStickerEffect.getSource();
            if (source == null || source.intValue() != 1) {
                return 1;
            }
            return 0;
        }
        return 3;
    }

    public final class ThirdStickerViewHolder extends AbstractC1379030lsg {
        public final View c;
        public final /* synthetic */ SearchStickerRecyclerViewAdapter d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThirdStickerViewHolder(SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = searchStickerRecyclerViewAdapter;
            this.c = view;
        }

        @Override // X.AbstractC1379030lsg
        public final void h2(InfoStickerEffect effect, int i) {
            String url;
            Intrinsics.checkNotNullParameter(effect, "effect");
            View view = this.c;
            view.setContentDescription(view.getResources().getString(R.string.__res_0x7f1185e8));
            ProviderEffect.StickerBean thumbnailSticker = effect.getThumbnailSticker();
            if (thumbnailSticker != null && (url = thumbnailSticker.getUrl()) != null) {
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.d;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                lightenImageRequestBuilderLoad.into(this.a);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad.LJIIZILJ = searchStickerRecyclerViewAdapter.h;
                lightenImageRequestBuilderLoad.display();
            }
            EditStickerPanelMobHelperKt.LJIIJ(this.d.b, "search", LiveAudienceAvatarConfig.DEFAULT, "search", effect.getId(), true, i, null, null, null);
            C1373670lk2.LJ(this.c, 300, new ALambdaS66S0301000_29(this.d, i, effect, this, 10));
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof AbstractC1379030lsg) {
            if (this.g) {
                InfoStickerEffect infoStickerEffect = this.e.get(i - 1);
                Intrinsics.checkNotNullExpressionValue(infoStickerEffect, "get(...)");
                ((AbstractC1379030lsg) viewHolder).h2(infoStickerEffect, i);
            } else {
                InfoStickerEffect infoStickerEffect2 = this.e.get(i);
                Intrinsics.checkNotNullExpressionValue(infoStickerEffect2, "get(...)");
                ((AbstractC1379030lsg) viewHolder).h2(infoStickerEffect2, i + 1);
            }
            this.d.LIZ(viewHolder, i);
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
                        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Qei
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
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0QeY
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
        return new AbstractC1379030lsg(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4) { // from class: X.0lsf
            public final View c;
            public final /* synthetic */ SearchStickerRecyclerViewAdapter d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "view");
                this.d = this;
                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
            }

            @Override // X.AbstractC1379030lsg
            public final void h2(InfoStickerEffect effect, int i2) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                UrlModel iconUrl = effect.getIconUrl();
                if (iconUrl != null) {
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.d;
                    if (!iconUrl.getUrl_list().isEmpty()) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl.getUrl_list().get(0));
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad.into(this.a);
                        lightenImageRequestBuilderLoad.LJIIZILJ = searchStickerRecyclerViewAdapter.h;
                        lightenImageRequestBuilderLoad.display();
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new View.OnClickListener() { // from class: X.04ij
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1217004ij.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1217004ij viewOnClickListenerC1217004ij, View view) {
                        String simpleName;
                        viewOnClickListenerC1217004ij.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1217004ij.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.SearchStickerRecyclerViewAdapter$LokiStickerViewHolder$bindViewHolder$2", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_SearchStickerRecyclerViewAdapter$LokiStickerViewHolder$bindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        };
    }

    public SearchStickerRecyclerViewAdapter(Resources resources, InterfaceC1379660lth actions, InterfaceC1379550ltW datas, InterfaceC1379800ltv interfaceC1379800ltv, InterfaceC1380260luf eventListener) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.a = actions;
        this.b = datas;
        this.c = interfaceC1379800ltv;
        this.d = eventListener;
        this.e = new ArrayList<>();
        this.h = C0X0R.LJ(resources.getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061c27));
    }
}
