package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview;

import X.AbstractC1380550lv8;
import X.C0X0R;
import X.C0XNL;
import X.C1373670lk2;
import X.C1380230luc;
import X.C1380350luo;
import X.C1380370luq;
import X.C1380380lur;
import X.C1380400lut;
import X.C1380440lux;
import X.C1380450luy;
import X.C1380820lvZ;
import X.C23659098s;
import X.C731830SgU;
import X.C744740T3d;
import X.C759160TjT;
import X.C908380ZdZ;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EditorStickerPanelEnableDeleteCustomSticker;
import com.ss.android.ugc.aweme.property.EditorStickerPannelAccessIMSticker;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS119S0201000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS66S0301000_29;
import kotlin.jvm.internal.ALambdaS79S0201000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS88S0210000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MyStickerListView extends FrameLayout {
    public final C1380380lur a;
    public final int b;
    public final MutableLiveData<Integer> c;
    public RecyclerView d;
    public FrameLayout e;
    public DoubleColorBallAnimationView f;
    public ViewGroup g;
    public TextView h;
    public TextView i;
    public TextView j;
    public MyStickerRecyclerViewAdapter k;
    public final Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13489m;

    public MyStickerListView() {
        throw null;
    }

    public final MutableLiveData<Integer> getPageSelectStatus() {
        return this.c;
    }

    public final C1380380lur getUiAction() {
        return this.a;
    }

    public final TextView getButton() {
        TextView textView = this.j;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("button");
        return null;
    }

    public final TextView getDesc() {
        TextView textView = this.i;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desc");
        return null;
    }

    public final ViewGroup getErrorView() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    public final DoubleColorBallAnimationView getLoadingView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f;
        if (doubleColorBallAnimationView != null) {
            return doubleColorBallAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final FrameLayout getLoadingViewContainer() {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingViewContainer");
        return null;
    }

    public final Observer<Integer> getPageObserver() {
        return (Observer) this.f13489m.getValue();
    }

    public final RecyclerView getRv() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv");
        return null;
    }

    public final TextView getTitle() {
        TextView textView = this.h;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.observeForever(getPageObserver());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.removeObserver(getPageObserver());
    }

    public final class CustomStickerEntranceViewHolder extends RecyclerView.ViewHolder {
        public final View a;
        public final View b;
        public final SmartImageView c;
        public final View d;
        public boolean e;
        public final /* synthetic */ MyStickerListView f;

        public final void h2() {
            if (!AccountProxyService.get().userService().isLogin() || this.e || !C908380ZdZ.LIZ(this.a)) {
                return;
            }
            this.f.getUiAction().LJI.invoke(new ALambdaS913S0100000_29(this, 1040));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomStickerEntranceViewHolder(MyStickerListView myStickerListView, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.f = myStickerListView;
            this.a = view;
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g);
            this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y25);
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712), "findViewById(...)");
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4u);
        }
    }

    public final class MyStickerRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public ArrayList<CustomStickerWrapper> a;
        public ArrayList<C1380230luc> b;
        public ArrayList<CustomStickerWrapper> c;
        public boolean d;
        public C744740T3d e;
        public final /* synthetic */ MyStickerListView f;

        public final int LLLLIL() {
            int size;
            ArrayList<CustomStickerWrapper> arrayList = this.a;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<CustomStickerWrapper> arrayList2 = this.a;
                Intrinsics.checkNotNull(arrayList2);
                size = arrayList2.size() + 1;
            } else {
                size = 0;
            }
            if (this.a.size() > 8 && EditorStickerPannelAccessIMSticker.LIZ() && !this.d) {
                return 9;
            }
            return size;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            int size;
            ArrayList<CustomStickerWrapper> arrayList = this.c;
            int size2 = 0;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<CustomStickerWrapper> arrayList2 = this.c;
                Intrinsics.checkNotNull(arrayList2);
                size = arrayList2.size() + 1;
            } else {
                size = 0;
            }
            ArrayList<C1380230luc> arrayList3 = this.b;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList<C1380230luc> arrayList4 = this.b;
                Intrinsics.checkNotNull(arrayList4);
                size2 = arrayList4.size() + 1;
            }
            return size2 + LLLLIL() + size;
        }

        public final String LLLLL(int i) {
            if (!(!this.b.isEmpty()) || i > this.b.size()) {
                return "custom";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }

        public final boolean LLLLLIL(int i) {
            int size;
            int size2;
            InfoStickerItem infoStickerItem;
            ArrayList<C1380230luc> arrayList = this.b;
            if (arrayList != null && !arrayList.isEmpty()) {
                size = this.b.size() + 1;
            } else {
                size = 0;
            }
            ArrayList<CustomStickerWrapper> arrayList2 = this.a;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                size2 = this.a.size() + 1;
            } else {
                size2 = 0;
            }
            if (i < size) {
                C1380230luc c1380230luc = (C1380230luc) CollectionsKt___CollectionsKt.getOrNull(this.b, i - 1);
                if (c1380230luc == null || (infoStickerItem = c1380230luc.LIZ) == null) {
                    return false;
                }
                return infoStickerItem.isIMSticker();
            }
            if (i < size + size2) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            int size;
            ArrayList<C1380230luc> arrayList = this.b;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<C1380230luc> arrayList2 = this.b;
                Intrinsics.checkNotNull(arrayList2);
                size = arrayList2.size() + 1;
            } else {
                size = 0;
            }
            int iLLLLIL = LLLLIL();
            if (this.b.isEmpty()) {
                if (i == 0) {
                    return 2;
                }
                if (i > 0 && i < iLLLLIL) {
                    CustomStickerWrapper customStickerWrapper = this.a.get(i - 1);
                    Intrinsics.checkNotNullExpressionValue(customStickerWrapper, "get(...)");
                    CustomSticker sticker = customStickerWrapper.getSticker();
                    if (sticker != null && sticker.isEntrance()) {
                        return 4;
                    }
                    return 3;
                }
                if (i == iLLLLIL) {
                    return 5;
                }
                return 6;
            }
            if (i == 0) {
                return 0;
            }
            if (i > 0 && i < size) {
                return 1;
            }
            if (i == size) {
                return 2;
            }
            if (i > size && i < size + iLLLLIL) {
                CustomStickerWrapper customStickerWrapper2 = this.a.get((i - this.b.size()) - 2);
                Intrinsics.checkNotNullExpressionValue(customStickerWrapper2, "get(...)");
                CustomSticker sticker2 = customStickerWrapper2.getSticker();
                if (sticker2 != null && sticker2.isEntrance()) {
                    return 4;
                }
                return 3;
            }
            if (i == size + iLLLLIL) {
                return 5;
            }
            return 6;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String LLLLJI(int r7) {
            /*
                Method dump skipped, instructions count: 267
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView.MyStickerRecyclerViewAdapter.LLLLJI(int):java.lang.String");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            switch (i) {
                case 0:
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dda, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    final String str = "最近用过";
                    return new AbstractC1380550lv8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, str) { // from class: X.0lv1
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                            Intrinsics.checkNotNullParameter(str, "header");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ltl)).setText(str);
                        }
                    };
                case 1:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    MyStickerListView myStickerListView = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C1380400lut(myStickerListView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                case 2:
                    if (EditorStickerPannelAccessIMSticker.LIZ()) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd7, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        return new C1380370luq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dda, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                    final String str2 = "导入的贴纸";
                    return new AbstractC1380550lv8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, str2) { // from class: X.0lv1
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "view");
                            Intrinsics.checkNotNullParameter(str2, "header");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.ltl)).setText(str2);
                        }
                    };
                case 3:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    MyStickerListView myStickerListView2 = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                    return new C1380440lux(myStickerListView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                case 4:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd6, parent, false);
                    MyStickerListView myStickerListView3 = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                    return new CustomStickerEntranceViewHolder(myStickerListView3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                case 5:
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dda, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                    final String str3 = "添加的表情";
                    return new AbstractC1380550lv8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, str3) { // from class: X.0lv1
                        public final View a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "view");
                            Intrinsics.checkNotNullParameter(str3, "header");
                            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7;
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, R.id.ltl)).setText(str3);
                        }
                    };
                case 6:
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    MyStickerListView myStickerListView4 = this.f;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                    return new C1380450luy(myStickerListView4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                default:
                    throw new IllegalStateException("Not Support Type");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
            int size;
            CustomStickerWrapper customStickerWrapper;
            CustomSticker sticker;
            String url;
            InfoStickerItem infoStickerItem;
            InfoStickerItem infoStickerItem2;
            InfoStickerEffect infoStickerEffect;
            String strRelease;
            ProviderEffect sticker2;
            int size2;
            int size3;
            String url2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            String url3 = null;
            boolean z = true;
            if (holder instanceof C1380440lux) {
                if (this.b.isEmpty()) {
                    size3 = i - 1;
                } else {
                    size3 = (i - this.b.size()) - 2;
                }
                C1380440lux c1380440lux = (C1380440lux) holder;
                final CustomSticker sticker3 = this.a.get(size3).getSticker();
                final ALambdaS79S0201000_29 aLambdaS79S0201000_29 = new ALambdaS79S0201000_29(this, size3, holder, 6);
                c1380440lux.getClass();
                if (sticker3 != null) {
                    CustomStickerImageModel thumbnail = sticker3.getThumbnail();
                    if (thumbnail != null && (url2 = thumbnail.getUrl()) != null && url2.length() > 0) {
                        CustomStickerImageModel thumbnail2 = sticker3.getThumbnail();
                        if (thumbnail2 != null) {
                            url3 = thumbnail2.getUrl();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) url3);
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.LJIIZILJ = c1380440lux.d.l;
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad.into(c1380440lux.b);
                        lightenImageRequestBuilderLoad.display();
                    }
                    if (((Boolean) EditorStickerPanelEnableDeleteCustomSticker.LIZ.getValue()).booleanValue()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1380440lux.a, new View.OnLongClickListener() { // from class: X.051p
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return LIZ(this, view);
                                }
                                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13282051p.class.getName());
                                return LIZ(this, view);
                            }

                            public static boolean LIZ(ViewOnLongClickListenerC13282051p viewOnLongClickListenerC13282051p, View view) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(viewOnLongClickListenerC13282051p.toString());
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.listview.MyStickerListView$CustomStickerViewHolder$bindCustomSticker$1", "com_ss_android_ugc_aweme_tools_infini_sticker_panel_feature_ui_listview_MyStickerListView$CustomStickerViewHolder$bindCustomSticker$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                aLambdaS79S0201000_29.invoke(sticker3);
                                if (Boolean.TRUE != null) {
                                    return true;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                    }
                    C1373670lk2.LJ(c1380440lux.a, 300, new ALambdaS66S0301000_29(c1380440lux.d, sticker3, size3, c1380440lux, 2));
                    return;
                }
                return;
            }
            if (holder instanceof CustomStickerEntranceViewHolder) {
                if (this.b.isEmpty()) {
                    size2 = i - 1;
                } else {
                    size2 = (i - this.b.size()) - 2;
                }
                CustomStickerEntranceViewHolder customStickerEntranceViewHolder = (CustomStickerEntranceViewHolder) holder;
                CustomSticker sticker4 = this.a.get(size2).getSticker();
                customStickerEntranceViewHolder.b.setBackgroundResource(R.drawable.__res_0x7f0832f1);
                customStickerEntranceViewHolder.h2();
                C1373670lk2.LJ(customStickerEntranceViewHolder.a, 300, new ALambdaS303S0300000_29(customStickerEntranceViewHolder.f, customStickerEntranceViewHolder, sticker4, 29));
                return;
            }
            if (holder instanceof C1380400lut) {
                C1380400lut c1380400lut = (C1380400lut) holder;
                C1380230luc c1380230luc = this.b.get(i - 1);
                c1380400lut.getClass();
                if (c1380230luc == null || (infoStickerItem = c1380230luc.LIZ) == null) {
                    return;
                }
                if (infoStickerItem.getIconUrl().length() > 0 && infoStickerItem.getEffectId().length() > 0) {
                    InfoStickerItem infoStickerItem3 = c1380230luc.LIZ;
                    if (infoStickerItem3 == null) {
                        return;
                    }
                    if (infoStickerItem3.isIMSticker()) {
                        View view = c1380400lut.a;
                        InfoStickerEffect infoStickerEffect2 = infoStickerItem3.getInfoStickerEffect();
                        if (infoStickerEffect2 == null || (sticker2 = infoStickerEffect2.getSticker()) == null || (strRelease = sticker2.getTitle()) == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(c1380400lut.a.getResources().getString(R.string.__res_0x7f1185e8));
                            strRelease = StringBuilderCache.release(sb);
                        }
                        view.setContentDescription(strRelease);
                    } else {
                        View view2 = c1380400lut.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(infoStickerItem3.getName());
                        sb2.append(c1380400lut.a.getResources().getString(R.string.__res_0x7f1185e8));
                        view2.setContentDescription(StringBuilderCache.release(sb2));
                    }
                    if (infoStickerItem3.isEmoji()) {
                        SmartImageView smartImageView = c1380400lut.b;
                        int i2 = c1380400lut.d;
                        smartImageView.setPadding(i2, i2, i2, i2);
                    } else {
                        c1380400lut.b.setPadding(0, 0, 0, 0);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(infoStickerItem3.getIconUrl());
                    lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad2.LJIIZILJ = c1380400lut.e.l;
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLoad2.into(c1380400lut.b);
                    lightenImageRequestBuilderLoad2.display();
                    C1373670lk2.LJ(c1380400lut.a, 300, new ALambdaS66S0301000_29(c1380400lut.e, c1380230luc, i, c1380400lut, 4));
                    return;
                }
                if (infoStickerItem.getInfoStickerEffect() == null || infoStickerItem.getInfoStickerEffect() == null || (infoStickerEffect = (infoStickerItem2 = c1380230luc.LIZ).getInfoStickerEffect()) == null) {
                    return;
                }
                View view3 = c1380400lut.a;
                view3.setContentDescription(view3.getResources().getString(R.string.__res_0x7f1185e8));
                if (infoStickerItem2.isEmoji()) {
                    SmartImageView smartImageView2 = c1380400lut.b;
                    int i3 = c1380400lut.d;
                    smartImageView2.setPadding(i3, i3, i3, i3);
                } else {
                    c1380400lut.b.setPadding(0, 0, 0, 0);
                }
                Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!TextUtils.isEmpty(infoStickerItem2.getIconUrl())), infoStickerItem2.getIconUrl());
                ProviderEffect.StickerBean thumbnailSticker = infoStickerEffect.getThumbnailSticker();
                if (thumbnailSticker != null) {
                    url3 = thumbnailSticker.getUrl();
                }
                if (objLIZ == null) {
                    objLIZ = url3;
                }
                String str = (String) objLIZ;
                if (str == null) {
                    return;
                }
                MyStickerListView myStickerListView = c1380400lut.e;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
                lightenImageRequestBuilderLoad3.into(c1380400lut.b);
                lightenImageRequestBuilderLoad3.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad3.LJIIZILJ = myStickerListView.l;
                lightenImageRequestBuilderLoad3.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad3.display();
                C1373670lk2.LJ(c1380400lut.a, 300, new ALambdaS66S0301000_29(myStickerListView, c1380230luc, i, c1380400lut, 5));
                return;
            }
            if (holder instanceof C1380450luy) {
                ArrayList<C1380230luc> arrayList = this.b;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList<C1380230luc> arrayList2 = this.b;
                    Intrinsics.checkNotNull(arrayList2);
                    size = arrayList2.size() + 1;
                } else {
                    size = 0;
                }
                int iLLLLIL = ((i - size) - LLLLIL()) - 1;
                C1380450luy c1380450luy = (C1380450luy) holder;
                ArrayList<CustomStickerWrapper> arrayList3 = this.c;
                if (arrayList3 != null && (customStickerWrapper = arrayList3.get(iLLLLIL)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
                    View view4 = c1380450luy.a;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(sticker.getTitle());
                    sb3.append(c1380450luy.a.getResources().getString(R.string.__res_0x7f1185e8));
                    view4.setContentDescription(StringBuilderCache.release(sb3));
                    CustomStickerImageModel sticker5 = sticker.getSticker();
                    if (sticker5 != null && (url = sticker5.getUrl()) != null && url.length() > 0) {
                        CustomStickerImageModel sticker6 = sticker.getSticker();
                        if (sticker6 != null) {
                            url3 = sticker6.getUrl();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load((Object) url3);
                        lightenImageRequestBuilderLoad4.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad4.LJIIZILJ = c1380450luy.d.l;
                        lightenImageRequestBuilderLoad4.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad4.into(c1380450luy.b);
                        lightenImageRequestBuilderLoad4.display();
                    }
                    C1373670lk2.LJ(c1380450luy.a, 300, new ALambdaS66S0301000_29(c1380450luy.d, sticker, iLLLLIL, c1380450luy, 3));
                    return;
                }
                c1380450luy.getClass();
                return;
            }
            if (!(holder instanceof C1380370luq)) {
                return;
            }
            C1380370luq c1380370luq = (C1380370luq) holder;
            if (this.a.size() <= 8 || !EditorStickerPannelAccessIMSticker.LIZ()) {
                z = false;
            }
            boolean z2 = this.d;
            ALambdaS119S0201000_29 aLambdaS119S0201000_29 = new ALambdaS119S0201000_29(this, this.f, i, 6);
            c1380370luq.getClass();
            if (z) {
                c1380370luq.h2().setVisibility(0);
                if (C759160TjT.LIZLLL(Boolean.valueOf(z2))) {
                    C731830SgU.LIZJ.LIZ("收起");
                    c1380370luq.h2().setContentDescription(c1380370luq.a.getContext().getString(R.string.__res_0x7f11314c));
                } else {
                    C731830SgU.LIZJ.LIZ("展开");
                    c1380370luq.h2().setContentDescription(c1380370luq.a.getContext().getString(R.string.__res_0x7f112c77));
                }
                C1373670lk2.LIZLLL(c1380370luq.h2(), new ALambdaS88S0210000_29(z2, (boolean) c1380370luq, (C1380370luq) aLambdaS119S0201000_29, (Function0<Unit>) 3));
                return;
            }
            c1380370luq.h2().setVisibility(8);
        }

        public MyStickerRecyclerViewAdapter(MyStickerListView myStickerListView, ArrayList<CustomStickerWrapper> customStickerList, ArrayList<C1380230luc> lruStickers) {
            Intrinsics.checkNotNullParameter(customStickerList, "customStickerList");
            Intrinsics.checkNotNullParameter(lruStickers, "lruStickers");
            this.f = myStickerListView;
            this.a = customStickerList;
            this.b = lruStickers;
        }
    }

    public final void setButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.j = textView;
    }

    public final void setDesc(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.i = textView;
    }

    public final void setErrorView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.g = viewGroup;
    }

    public final void setLoadingView(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        Intrinsics.checkNotNullParameter(doubleColorBallAnimationView, "<set-?>");
        this.f = doubleColorBallAnimationView;
    }

    public final void setLoadingViewContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.e = frameLayout;
    }

    public final void setRv(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.d = recyclerView;
    }

    public final void setTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.h = textView;
    }

    public final void setIMFavoriteStickers(ArrayList<CustomStickerWrapper> arrayList) {
        MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.k;
        if (myStickerRecyclerViewAdapter != null) {
            myStickerRecyclerViewAdapter.c = arrayList;
            myStickerRecyclerViewAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.listview.MyStickerListView", "com_ss_android_ugc_aweme_tools_infini_sticker_panel_feature_ui_listview_MyStickerListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyStickerListView(Context context, C1380380lur uiAction, MutableLiveData pageSelectStatus) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        this.a = uiAction;
        final int i = 4;
        this.b = 4;
        this.c = pageSelectStatus;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d1fca, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lu9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRv((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        getRv().setPadding(0, 0, 0, 0);
        getRv().setNestedScrollingEnabled(true);
        getRv().addOnScrollListener(new ASListenerS19S0100000_29(this, 18));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setLoadingViewContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setLoadingView((DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.error_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        setErrorView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        setDesc((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        setButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        getTitle().setText(R.string.__res_0x7f11b48d);
        getDesc().setText(R.string.__res_0x7f11b489);
        getButton().setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getButton(), new ACListenerS42S0100000_4(this, 573));
        if (EditorStickerPannelAccessIMSticker.LIZ()) {
            this.k = new MyStickerRecyclerViewAdapter(this, new ArrayList(), new ArrayList());
            getRv().setItemAnimator(null);
            final Context context2 = getContext();
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context2, i) { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView$initRecyclerView$layoutManager$2
                @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean supportsPredictiveItemAnimations() {
                    return false;
                }
            };
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lv2
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i2) {
                    Integer numValueOf;
                    MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.LIZ.k;
                    if (myStickerRecyclerViewAdapter != null && (numValueOf = Integer.valueOf(myStickerRecyclerViewAdapter.getItemViewType(i2))) != null) {
                        if (numValueOf.intValue() == 0 || numValueOf.intValue() == 2 || numValueOf.intValue() == 5) {
                            return 4;
                        }
                        return 1;
                    }
                    return 1;
                }
            });
            getRv().setLayoutManager(gridLayoutManager);
            if (EditorStickerPannelAccessIMSticker.LIZ()) {
                getRv().addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0luv
                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public void onRequestDisallowInterceptTouchEvent(boolean z) {
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                        Intrinsics.checkNotNullParameter(rv, "rv");
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                        Boolean boolValueOf;
                        C744740T3d c744740T3d;
                        Intrinsics.checkNotNullParameter(rv, "rv");
                        Intrinsics.checkNotNullParameter(e, "e");
                        MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.a.k;
                        if (myStickerRecyclerViewAdapter != null && (c744740T3d = myStickerRecyclerViewAdapter.e) != null) {
                            boolValueOf = Boolean.valueOf(c744740T3d.LIZLLL());
                        } else {
                            boolValueOf = null;
                        }
                        if (C759160TjT.LIZLLL(boolValueOf)) {
                            this.a.requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                        return false;
                    }
                });
            }
            new C1380820lvZ(getRv(), new C1380350luo(this));
            getRv().setAdapter(this.k);
            getRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0luk
                public final int a;

                {
                    int screenWidth = ScreenUtils.getScreenWidth(this.b.getContext());
                    Context context3 = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    float fDip2Px = UIUtils.dip2Px(context3, 24.0f);
                    Context context4 = this.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    this.a = Math.max(0, (int) (((screenWidth - fDip2Px) - (UIUtils.dip2Px(context4, 75.5f) * 4)) / 3));
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void getItemOffsets(android.graphics.Rect r8, android.view.View r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.State r11) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "outRect"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        java.lang.String r0 = "parent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        java.lang.String r0 = "state"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        super.getItemOffsets(r8, r9, r10, r11)
                        int r2 = r10.getChildAdapterPosition(r9)
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView r0 = r7.b
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView$MyStickerRecyclerViewAdapter r0 = r0.k
                        if (r0 == 0) goto L42
                        int r0 = r0.getItemViewType(r2)
                        java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
                        if (r6 == 0) goto L43
                        int r0 = r6.intValue()
                        if (r0 == 0) goto L41
                        r1 = 2
                        if (r6 == 0) goto L43
                        int r0 = r6.intValue()
                        if (r0 == r1) goto L41
                        int r1 = r6.intValue()
                        r0 = 5
                        if (r1 != r0) goto L43
                    L41:
                        return
                    L42:
                        r6 = 0
                    L43:
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView.MyStickerRecyclerViewAdapter
                        if (r0 == 0) goto Lcf
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        java.lang.String r1 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView.MyStickerRecyclerViewAdapter"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView$MyStickerRecyclerViewAdapter r0 = (com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView.MyStickerRecyclerViewAdapter) r0
                        java.util.ArrayList<X.0luc> r0 = r0.b
                        int r4 = r0.size()
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView r0 = r7.b
                        androidx.recyclerview.widget.RecyclerView r0 = r0.getRv()
                        androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                        com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView$MyStickerRecyclerViewAdapter r0 = (com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView.MyStickerRecyclerViewAdapter) r0
                        int r0 = r0.LLLLIL()
                        int r3 = r0 + (-1)
                    L7d:
                        r5 = 4
                        r1 = 1
                        if (r6 == 0) goto Lc0
                        int r0 = r6.intValue()
                        if (r0 == r1) goto Lcd
                        r1 = 3
                        if (r6 == 0) goto Lc0
                        int r0 = r6.intValue()
                        if (r0 == r1) goto L96
                        int r0 = r6.intValue()
                        if (r0 != r5) goto Lc0
                    L96:
                        if (r4 <= 0) goto Lcd
                    L98:
                        int r4 = r4 + 2
                    L9a:
                        X.0SgU r3 = X.C731830SgU.LIZJ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "count : "
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r3.LIZ(r0)
                        int r2 = r2 - r4
                        int r2 = r2 % r5
                        int r1 = r7.a
                        int r0 = r2 * r1
                        int r0 = r0 / r5
                        r8.left = r0
                        int r0 = r2 + 1
                        int r0 = r0 * r1
                        int r0 = r0 / r5
                        int r1 = r1 - r0
                        r8.right = r1
                        return
                    Lc0:
                        if (r4 <= 0) goto Lc8
                        if (r3 <= 0) goto L98
                        int r4 = r4 + 3
                        int r4 = r4 + r3
                        goto L9a
                    Lc8:
                        if (r3 <= 0) goto Lcd
                        int r4 = r3 + 2
                        goto L9a
                    Lcd:
                        r4 = 1
                        goto L9a
                    Lcf:
                        r4 = 0
                        r3 = 0
                        goto L7d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1380310luk.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
                }
            });
        }
        uiAction.LIZJ.invoke();
        this.l = C0X0R.LJ(getResources().getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c27));
        this.f13489m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1108));
    }
}
