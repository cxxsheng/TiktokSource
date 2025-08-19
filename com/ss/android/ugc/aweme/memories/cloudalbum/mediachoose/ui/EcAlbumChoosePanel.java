package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui;

import X.C0LAZ;
import X.C1273304ro;
import X.C1395580mJN;
import X.C1395640mJT;
import X.C1395750mJe;
import X.C501180JeL;
import X.C505330Jl2;
import X.InterfaceC1367050lZM;
import X.InterfaceC1395700mJZ;
import X.InterfaceC1395760mJf;
import X.InterfaceC1395860mJp;
import Y.AObjectS289S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcAlbumChoosePanel;
import com.ss.android.ugc.aweme.memories.cloudalbum.ui.EcEditTitleDialog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EcAlbumChoosePanel extends BottomSheetDialog implements InterfaceC1367050lZM, InterfaceC1395700mJZ {
    public static final C1395750mJe Companion = new Object() { // from class: X.0mJe
    };
    public C1395580mJN adapter;
    public RecyclerView albumRecyclerView;
    public InterfaceC1395760mJf chooseAlbumCallback;
    public Pair<Long, String> curChosenAlbum;
    public final EcAlbumModelFetcher fetcher;
    public boolean hasMore;
    public final EcMediaChooseActivity mediaChooseActivity;
    public final ASListenerS19S0100000_29 scrollListener;
    public String tempCoverUri;
    public LinearLayout uploadBtnView;

    @Override // X.InterfaceC1367050lZM
    public void loadMore() {
        this.fetcher.LIZIZ();
    }

    public final void handleCreateAlbum() {
        C501180JeL.LIZ("EcAlbumChoosePanel handleCreateAlbum is invoked, try to show EcEditTitleDialog");
        C0LAZ.LIZJ(new EcEditTitleDialog(this.mediaChooseActivity, new InterfaceC1395860mJp() { // from class: X.0mJd
            @Override // X.InterfaceC1395860mJp
            public final void onCanceled() {
            }

            @Override // X.InterfaceC1395860mJp
            public final void LIZ(String newTitle) {
                Intrinsics.checkNotNullParameter(newTitle, "newTitle");
                InterfaceC1395760mJf interfaceC1395760mJf = this.LIZ.chooseAlbumCallback;
                if (interfaceC1395760mJf != null) {
                    interfaceC1395760mJf.LIZ(newTitle);
                }
            }
        }, this.tempCoverUri, -1L, null, false));
    }

    private final void initContentRecyclerView() {
        RecyclerView recyclerView = this.albumRecyclerView;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1395580mJN c1395580mJN = new C1395580mJN(context);
        this.adapter = c1395580mJN;
        RecyclerView recyclerView2 = this.albumRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1395580mJN);
        }
        C1395580mJN c1395580mJN2 = this.adapter;
        if (c1395580mJN2 != null) {
            c1395580mJN2.k = this;
        }
        RecyclerView recyclerView3 = this.albumRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(this.scrollListener);
        }
        C1395580mJN c1395580mJN3 = this.adapter;
        if (c1395580mJN3 != null) {
            c1395580mJN3.p = this;
        }
        C1395580mJN c1395580mJN4 = this.adapter;
        if (c1395580mJN4 != null) {
            TextView textView = c1395580mJN4.f;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11151b);
            }
            c1395580mJN4.d = R.string.__res_0x7f11151b;
        }
        C1395580mJN c1395580mJN5 = this.adapter;
        if (c1395580mJN5 != null) {
            ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(this, 535);
            c1395580mJN5.r = Integer.valueOf(R.layout.__res_0x7f0d1f15);
            c1395580mJN5.s = aLambdaS896S0100000_12;
            c1395580mJN5.notifyItemInserted(0);
        }
        this.fetcher.LJIIJ.observe(this.mediaChooseActivity, new AObjectS289S0100000_29(this, 10));
        this.fetcher.LJIIL.observe(this.mediaChooseActivity, new C505330Jl2(new ALambdaS913S0100000_29(this, 397)));
        this.fetcher.LJIIIIZZ.observe(this.mediaChooseActivity, new AObjectS289S0100000_29(this, 11));
        this.fetcher.LJI.observe(this.mediaChooseActivity, new AObjectS289S0100000_29(this, 12));
    }

    public final void setChooseAlbumCallback(InterfaceC1395760mJf chooseAlbumCallback) {
        Intrinsics.checkNotNullParameter(chooseAlbumCallback, "chooseAlbumCallback");
        this.chooseAlbumCallback = chooseAlbumCallback;
    }

    public final void setTempCover(String tempCover) {
        Intrinsics.checkNotNullParameter(tempCover, "tempCover");
        this.tempCoverUri = tempCover;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EcAlbumChoosePanel(EcMediaChooseActivity mediaChooseActivity) {
        this(mediaChooseActivity, null);
        Intrinsics.checkNotNullParameter(mediaChooseActivity, "mediaChooseActivity");
    }

    @Override // X.InterfaceC1395700mJZ
    public void onAlbumItemClick(C1395640mJT ecAlbumItem) {
        Intrinsics.checkNotNullParameter(ecAlbumItem, "ecAlbumItem");
        handleChosenAlbum(ecAlbumItem.LIZLLL, ecAlbumItem.LJ);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ImageView imageView;
        C501180JeL.LIZ("EcAlbumChoosePanel onCreate");
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1f0e);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.cdb);
        this.uploadBtnView = linearLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new DebounceOnClickListener() { // from class: X.0mJc
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    InterfaceC1395760mJf interfaceC1395760mJf;
                    EcAlbumChoosePanel ecAlbumChoosePanel = this.a;
                    Pair<Long, String> pair = ecAlbumChoosePanel.curChosenAlbum;
                    if (pair != null && (interfaceC1395760mJf = ecAlbumChoosePanel.chooseAlbumCallback) != null) {
                        Intrinsics.checkNotNull(pair);
                        long jLongValue = pair.getFirst().longValue();
                        Pair<Long, String> pair2 = this.a.curChosenAlbum;
                        Intrinsics.checkNotNull(pair2);
                        interfaceC1395760mJf.LIZIZ(jLongValue, pair2.getSecond());
                    }
                }
            });
        }
        LinearLayout linearLayout2 = this.uploadBtnView;
        TextView textView = null;
        if (linearLayout2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.ccp);
        } else {
            imageView = null;
        }
        LinearLayout linearLayout3 = this.uploadBtnView;
        if (linearLayout3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.cc__res_0x7f0a13c3);
        }
        if (imageView != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f083102));
        }
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11152d);
        }
        this.albumRecyclerView = (RecyclerView) findViewById(R.id.ahp);
        initContentRecyclerView();
        View viewFindViewById = findViewById(R.id.whr);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        int screenHeight = (UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext())) / 2;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).height = screenHeight;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAlbumChoosePanel(EcMediaChooseActivity mediaChooseActivity, InterfaceC1395760mJf interfaceC1395760mJf) {
        super(mediaChooseActivity);
        Intrinsics.checkNotNullParameter(mediaChooseActivity, "mediaChooseActivity");
        this.mediaChooseActivity = mediaChooseActivity;
        this.chooseAlbumCallback = interfaceC1395760mJf;
        this.fetcher = new EcAlbumModelFetcher(12);
        this.hasMore = true;
        this.scrollListener = new ASListenerS19S0100000_29(this, 9);
    }

    private final void handleChosenAlbum(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumChoosePanel handle chosen album ");
        sb.append(j);
        sb.append(", ");
        sb.append(str);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        this.curChosenAlbum = new Pair<>(Long.valueOf(j), str);
        LinearLayout linearLayout = this.uploadBtnView;
        if (linearLayout != null) {
            Intrinsics.checkNotNull(linearLayout);
            if (linearLayout.getVisibility() == 8) {
                RecyclerView recyclerView = this.albumRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setPadding(0, 0, 0, 0);
                }
                LinearLayout linearLayout2 = this.uploadBtnView;
                Intrinsics.checkNotNull(linearLayout2);
                linearLayout2.setVisibility(0);
            }
        }
    }
}
