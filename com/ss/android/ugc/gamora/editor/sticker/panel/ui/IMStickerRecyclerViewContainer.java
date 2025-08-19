package com.ss.android.ugc.gamora.editor.sticker.panel.ui;

import X.C0X0R;
import X.C0XNL;
import X.C1373670lk2;
import X.C1377905Ks;
import X.C1378960lsZ;
import X.C1379050lsi;
import X.C1379320lt9;
import X.C1380820lvZ;
import X.C731830SgU;
import X.C759160TjT;
import X.InterfaceC1379250lt2;
import X.InterfaceC1379420ltJ;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import X.InterfaceC1379800ltv;
import X.InterfaceC1380590lvC;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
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
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.sticker.IMStickerList;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobEmojiDataInAll$$inlined$mobOpti$1;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS66S0301000_29;
import kotlin.jvm.internal.ALambdaS79S0201000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class IMStickerRecyclerViewContainer extends FrameLayout {
    public final C1379050lsi a;
    public final InterfaceC1379250lt2 b;
    public final InterfaceC1379660lth c;
    public final InterfaceC1379550ltW d;
    public final InterfaceC1379800ltv e;
    public final MutableLiveData<Integer> f;
    public RecyclerView g;
    public FrameLayout h;
    public DoubleColorBallAnimationView i;
    public ViewGroup j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f13869m;
    public IMStickerRecyclerViewAdapter n;
    public long o;
    public final Lazy p;
    public final Drawable q;

    public final C1379050lsi getCategory() {
        return this.a;
    }

    public final long getLastScrollMobTimeStamp() {
        return this.o;
    }

    public final MutableLiveData<Integer> getPageSelectStatus() {
        return this.f;
    }

    public final InterfaceC1379800ltv getStickerClickListener() {
        return this.e;
    }

    public final class IMStickerRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public final C1379050lsi a;
        public List<CustomStickerWrapper> b;
        public List<IMStickerList> c;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            List<CustomStickerWrapper> list = this.b;
            if (list != null) {
                return ((ArrayList) list).size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            String extra;
            CustomStickerWrapper customStickerWrapper;
            CustomSticker sticker;
            List<CustomStickerWrapper> list = this.b;
            if (list != null && (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
                extra = sticker.getExtra();
            } else {
                extra = null;
            }
            if (Intrinsics.areEqual(extra, "IM_TITLE")) {
                return 5;
            }
            return 6;
        }

        public IMStickerRecyclerViewAdapter(C1379050lsi c1379050lsi) {
            this.a = c1379050lsi;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (i != 5) {
                if (i == 6) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
                    IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer = IMStickerRecyclerViewContainer.this;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1379320lt9(iMStickerRecyclerViewContainer, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                throw new IllegalStateException("Not Support Type");
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd7, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1377905Ks(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LLLLIL(java.util.List<com.ss.android.ugc.aweme.sticker.IMStickerList> r12, com.ss.android.ugc.aweme.sticker.CustomSticker r13) {
            /*
                Method dump skipped, instructions count: 381
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter.LLLLIL(java.util.List, com.ss.android.ugc.aweme.sticker.CustomSticker):void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
            CustomStickerWrapper customStickerWrapper;
            CustomSticker sticker;
            String url;
            String url2;
            String url3;
            CustomSticker sticker2;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            TextView textView;
            String title;
            CustomStickerWrapper customStickerWrapper2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            String url4 = null;
            Boolean boolValueOf3 = null;
            if (holder instanceof C1377905Ks) {
                C1377905Ks c1377905Ks = (C1377905Ks) holder;
                List<CustomStickerWrapper> list = this.b;
                if (list != null && (customStickerWrapper2 = (CustomStickerWrapper) ((ArrayList) list).get(i)) != null) {
                    sticker2 = customStickerWrapper2.getSticker();
                } else {
                    sticker2 = null;
                }
                ALambdaS79S0201000_29 aLambdaS79S0201000_29 = new ALambdaS79S0201000_29(IMStickerRecyclerViewContainer.this, this, i, 7);
                c1377905Ks.getClass();
                if (sticker2 != null) {
                    boolValueOf = Boolean.valueOf(sticker2.isIMTitle());
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf) && (textView = c1377905Ks.b) != null) {
                    if (sticker2 != null) {
                        title = sticker2.getTitle();
                    } else {
                        title = null;
                    }
                    textView.setText(title);
                }
                if (sticker2 != null) {
                    boolValueOf2 = Boolean.valueOf(sticker2.getNeedShowExtend());
                } else {
                    boolValueOf2 = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf2)) {
                    c1377905Ks.c.setVisibility(0);
                    if (sticker2 != null) {
                        boolValueOf3 = Boolean.valueOf(sticker2.getExtend());
                    }
                    if (C759160TjT.LIZLLL(boolValueOf3)) {
                        C731830SgU c731830SgU = C731830SgU.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("收起 ");
                        sb.append(i);
                        c731830SgU.LIZ(StringBuilderCache.release(sb));
                        c1377905Ks.c.setContentDescription(c1377905Ks.a.getContext().getString(R.string.__res_0x7f11314c));
                    } else {
                        C731830SgU c731830SgU2 = C731830SgU.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("展开 ");
                        sb2.append(i);
                        c731830SgU2.LIZ(StringBuilderCache.release(sb2));
                        c1377905Ks.c.setContentDescription(c1377905Ks.a.getContext().getString(R.string.__res_0x7f112c77));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1377905Ks.c, new ACListenerS4S0300000_2(sticker2, aLambdaS79S0201000_29, c1377905Ks, 167));
                    return;
                }
                c1377905Ks.c.setVisibility(8);
                return;
            }
            if (!(holder instanceof C1379320lt9)) {
                return;
            }
            C1379320lt9 c1379320lt9 = (C1379320lt9) holder;
            List<CustomStickerWrapper> list2 = this.b;
            if (list2 != null && (customStickerWrapper = (CustomStickerWrapper) ((ArrayList) list2).get(i)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
                View view = c1379320lt9.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(sticker.getTitle());
                sb3.append(c1379320lt9.a.getResources().getString(R.string.__res_0x7f1185e8));
                view.setContentDescription(StringBuilderCache.release(sb3));
                CustomStickerImageModel sticker3 = sticker.getSticker();
                if (sticker3 != null && (url = sticker3.getUrl()) != null && url.length() > 0) {
                    Object tag = c1379320lt9.itemView.getTag();
                    CustomStickerImageModel sticker4 = sticker.getSticker();
                    if (sticker4 != null) {
                        url2 = sticker4.getUrl();
                    } else {
                        url2 = null;
                    }
                    if (!Intrinsics.areEqual(tag, url2)) {
                        CustomStickerImageModel sticker5 = sticker.getSticker();
                        if (sticker5 != null) {
                            url3 = sticker5.getUrl();
                        } else {
                            url3 = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) url3);
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.LJIIZILJ = c1379320lt9.d.q;
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad.into(c1379320lt9.b);
                        lightenImageRequestBuilderLoad.display();
                        View view2 = c1379320lt9.itemView;
                        CustomStickerImageModel sticker6 = sticker.getSticker();
                        if (sticker6 != null) {
                            url4 = sticker6.getUrl();
                        }
                        view2.setTag(url4);
                    }
                }
                C1373670lk2.LJ(c1379320lt9.a, 300, new ALambdaS66S0301000_29(c1379320lt9.d, c1379320lt9, sticker, i, 6));
                return;
            }
            c1379320lt9.getClass();
        }
    }

    public final TextView getButton() {
        TextView textView = this.f13869m;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("button");
        return null;
    }

    public final TextView getDesc() {
        TextView textView = this.l;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desc");
        return null;
    }

    public final ViewGroup getErrorView() {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    public final DoubleColorBallAnimationView getLoadingView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.i;
        if (doubleColorBallAnimationView != null) {
            return doubleColorBallAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final FrameLayout getLoadingViewContainer() {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingViewContainer");
        return null;
    }

    public final Observer<Integer> getPageObserver() {
        return (Observer) this.p.getValue();
    }

    public final RecyclerView getRv() {
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv");
        return null;
    }

    public final TextView getTitle() {
        TextView textView = this.k;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.observeForever(getPageObserver());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.removeObserver(getPageObserver());
    }

    public final void LIZ() {
        getLoadingView().LIZIZ();
        getLoadingViewContainer().setVisibility(0);
        getErrorView().setVisibility(4);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ = new C1378960lsZ();
        c1378960lsZ.LIZIZ = "我的";
        String creationId = this.d.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZ = "tab";
        this.b.LJIJJ(new InterfaceC1379420ltJ() { // from class: X.0lst
            @Override // X.InterfaceC1379420ltJ
            public final void onFail() {
                this.LIZ.getLoadingView().e = false;
                this.LIZ.getLoadingViewContainer().setVisibility(4);
                this.LIZ.getErrorView().setVisibility(0);
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = false;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }

            @Override // X.InterfaceC1379420ltJ
            public final void LIZ(IMStickerListResponse iMStickerListResponse) {
                boolean z;
                List<IMStickerList> data;
                this.LIZ.getLoadingView().e = false;
                this.LIZ.getLoadingViewContainer().setVisibility(4);
                IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter = this.LIZ.n;
                if (iMStickerRecyclerViewAdapter != null) {
                    if (iMStickerListResponse != null) {
                        data = iMStickerListResponse.getData();
                    } else {
                        data = null;
                    }
                    iMStickerRecyclerViewAdapter.LLLLIL(data, null);
                }
                if (iMStickerListResponse != null) {
                    IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer = this.LIZ;
                    long j = jCurrentTimeMillis;
                    InterfaceC1379550ltW datas = iMStickerRecyclerViewContainer.d;
                    if (iMStickerListResponse.getStatus_code() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                    Intrinsics.checkNotNullParameter(datas, "datas");
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobEmojiDataInAll$$inlined$mobOpti$1(null, datas, z, jCurrentTimeMillis2, iMStickerListResponse), 2, null);
                }
            }
        });
    }

    public final void setLastScrollMobTimeStamp(long j) {
        this.o = j;
    }

    public final void setButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f13869m = textView;
    }

    public final void setDesc(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.l = textView;
    }

    public final void setErrorView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.j = viewGroup;
    }

    public final void setLoadingView(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        Intrinsics.checkNotNullParameter(doubleColorBallAnimationView, "<set-?>");
        this.i = doubleColorBallAnimationView;
    }

    public final void setLoadingViewContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.h = frameLayout;
    }

    public final void setRv(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.g = recyclerView;
    }

    public final void setTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.k = textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.IMStickerRecyclerViewContainer", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_IMStickerRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMStickerRecyclerViewContainer(Context context, C1379050lsi c1379050lsi, InterfaceC1379250lt2 repository, InterfaceC1379660lth actions, InterfaceC1379550ltW datas, InterfaceC1379800ltv stickerClickListener, MutableLiveData pageSelectStatus) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(stickerClickListener, "stickerClickListener");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        this.a = c1379050lsi;
        this.b = repository;
        this.c = actions;
        this.d = datas;
        this.e = stickerClickListener;
        this.f = pageSelectStatus;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d1fca, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lu9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRv((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        getRv().setPadding(0, 0, 0, 0);
        getRv().setNestedScrollingEnabled(true);
        getRv().addOnScrollListener(new ASListenerS19S0100000_29(this, 27));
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getButton(), new ACListenerS40S0100000_2(this, 4429));
        this.n = new IMStickerRecyclerViewAdapter(c1379050lsi);
        getRv().setItemAnimator(null);
        final Context context2 = getContext();
        final int i = 4;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context2, i) { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer$initRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean supportsPredictiveItemAnimations() {
                return false;
            }
        };
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lsu
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                Integer numValueOf;
                IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter = this.LIZ.n;
                if (iMStickerRecyclerViewAdapter != null && (numValueOf = Integer.valueOf(iMStickerRecyclerViewAdapter.getItemViewType(i2))) != null && numValueOf.intValue() == 5) {
                    return 4;
                }
                return 1;
            }
        });
        getRv().setLayoutManager(gridLayoutManager);
        new C1380820lvZ(getRv(), new InterfaceC1380590lvC() { // from class: X.0lsv
            @Override // X.InterfaceC1380590lvC
            public final void LIZ(int i2) {
                this.LIZ.getRv().findViewHolderForAdapterPosition(i2);
            }
        });
        getRv().setAdapter(this.n);
        getRv().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0lsr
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

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                List<CustomStickerWrapper> list;
                Boolean boolValueOf;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter = this.b.n;
                if (iMStickerRecyclerViewAdapter != null && (numValueOf = Integer.valueOf(iMStickerRecyclerViewAdapter.getItemViewType(childAdapterPosition))) != null && numValueOf.intValue() == 5) {
                    return;
                }
                IMStickerRecyclerViewContainer.IMStickerRecyclerViewAdapter iMStickerRecyclerViewAdapter2 = this.b.n;
                int iNextIndex = 0;
                if (iMStickerRecyclerViewAdapter2 != null && (list = iMStickerRecyclerViewAdapter2.b) != null) {
                    ArrayList arrayList = new ArrayList();
                    int i2 = 0;
                    for (CustomStickerWrapper customStickerWrapper : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (i2 < childAdapterPosition) {
                            arrayList.add(customStickerWrapper);
                        }
                        i2 = i3;
                    }
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            CustomSticker sticker = ((CustomStickerWrapper) listIterator.previous()).getSticker();
                            if (sticker != null) {
                                boolValueOf = Boolean.valueOf(sticker.isIMTitle());
                            } else {
                                boolValueOf = null;
                            }
                            if (C759160TjT.LIZLLL(boolValueOf)) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        } else {
                            iNextIndex = -1;
                            break;
                        }
                    }
                }
                int i4 = ((childAdapterPosition - iNextIndex) - 1) % 4;
                int i5 = this.a;
                outRect.left = (i4 * i5) / 4;
                outRect.right = i5 - (((i4 + 1) * i5) / 4);
            }
        });
        LIZ();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1222));
        this.q = C0X0R.LJ(getResources().getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c27));
        UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
        UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
    }
}
