package com.ss.android.ugc.aweme.modules.videoInfo.meta;

import X.C092E;
import X.C1DW4;
import X.C2314108vI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.aweme.ActorInfoStruct;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public class LongVideoDetailInfoDialog extends AbsBottomDialogPanel {
    public static final C092E Companion = new Object() { // from class: X.092E
    };
    public final LVideoBriefStruct briefStruct;
    public final C2314108vI panelParams;

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public String getInfoType() {
        return "introduction";
    }

    private final void bindTopTitle(View view) throws Resources.NotFoundException {
        if (view == null) {
            return;
        }
        hideShowMore(view);
        bindBrief(view);
        bindClose(view);
        bindTitle(view);
    }

    private final void hideShowMore(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.coi).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initContent(FrameLayout contentContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        View contentView = getContentView(contentContainer);
        contentContainer.addView(contentView);
        bindContent(contentView);
    }

    private final View getContentView(FrameLayout frameLayout) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d2c79, frameLayout, false);
    }

    private final View getTopTitleView(FrameLayout frameLayout) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d2c78, frameLayout, false);
    }

    private final void bindClose(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bex);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3200));
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    private final void bindTitle(View view) {
        String str;
        AlbumInfoStruct albumInfoStruct = this.briefStruct.albumInfo;
        if (albumInfoStruct == null || (str = albumInfoStruct.title) == null) {
            str = "";
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aim);
        if (textView != null) {
            textView.setText(str);
            textView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
        View topTitleView = getTopTitleView(topTitleContainer);
        if (C1DW4.LIZIZ.LIZIZ()) {
            topTitleView.setPadding(topTitleView.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), topTitleView.getPaddingRight(), topTitleView.getPaddingBottom());
        }
        topTitleContainer.addView(topTitleView);
        bindTopTitle(topTitleView);
    }

    private final void bindContent(View view) {
        Context context;
        String str;
        boolean z;
        if (view == null || (context = getContext()) == null) {
            return;
        }
        AlbumInfoStruct albumInfoStruct = this.briefStruct.albumInfo;
        List<ActorInfoStruct> list = null;
        if (albumInfoStruct != null) {
            str = albumInfoStruct.intro;
        } else {
            str = null;
        }
        if (str != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xy_res_0x7f0abbcf)).setText(str);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xz_res_0x7f0abbd0).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xy_res_0x7f0abbcf).setVisibility(8);
        }
        AlbumInfoStruct albumInfoStruct2 = this.briefStruct.albumInfo;
        if (albumInfoStruct2 != null) {
            list = albumInfoStruct2.actorList;
        }
        if (list != null && !list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wl4);
            final List<ActorInfoStruct> listSubList = list.subList(0, Math.min(list.size(), 30));
            recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(listSubList) { // from class: X.092H
                public final List<ActorInfoStruct> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(listSubList, "list");
                    this.a = listSubList;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2c74, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C092I(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    String uri;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C092I) {
                        C092I c092i = (C092I) holder;
                        ActorInfoStruct struct = this.a.get(i);
                        c092i.getClass();
                        Intrinsics.checkNotNullParameter(struct, "struct");
                        UrlModel urlModel = struct.avatar;
                        if (urlModel != null && (uri = urlModel.getUri()) != null && uri.length() != 0) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(struct.avatar));
                            lightenImageRequestBuilderLoad.resize(c092i.b.getWidth(), c092i.b.getHeight());
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.roundAsCircle(true);
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.into(c092i.b);
                            lightenImageRequestBuilderLoad.display();
                        }
                        c092i.c.setText(struct.name);
                        c092i.d.setText(struct.role);
                    }
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05qC
                    public final int a = 12;

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getChildAdapterPosition(view2) == 0) {
                            outRect.left = C23573095k.LIZLLL(this.a);
                        }
                    }
                });
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wl4).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1lz_res_0x7f0ab3a1).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0150 A[PHI: r7
      0x0150: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v0 java.lang.String), (r7v0 java.lang.String), (r7v16 java.lang.String) binds: [B:52:0x0112, B:54:0x0119, B:120:0x0340, B:62:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindBrief(android.view.View r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.modules.videoInfo.meta.LongVideoDetailInfoDialog.bindBrief(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoDetailInfoDialog(LVideoBriefStruct briefStruct, C2314108vI panelParams) {
        super(panelParams);
        Intrinsics.checkNotNullParameter(briefStruct, "briefStruct");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.briefStruct = briefStruct;
        this.panelParams = panelParams;
    }
}
