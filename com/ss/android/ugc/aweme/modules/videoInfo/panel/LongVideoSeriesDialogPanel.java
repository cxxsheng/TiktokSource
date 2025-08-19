package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import X.AnonymousClass0922;
import X.AnonymousClass0923;
import X.AnonymousClass0928;
import X.AnonymousClass0944;
import X.C1214150hak;
import X.C1DW4;
import X.C2314008vH;
import X.C2314108vI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoSeriesAdapter;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LongVideoSeriesDialogPanel extends AbsBottomDialogPanel {
    public final AnonymousClass0944 infoParams;
    public FpsRecyclerView mContentView;
    public final Observer<AnonymousClass0922> observer;
    public final C2314108vI panelParams;

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public String getInfoType() {
        return "series";
    }

    private final View getContentView() {
        View view;
        View rootView;
        final FrameLayout frameLayout;
        FpsRecyclerView fpsRecyclerView = new FpsRecyclerView(getContext(), null);
        this.mContentView = fpsRecyclerView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView, new FrameLayout.LayoutParams(-1, -2));
        if (getMIsInPadLandscapeOptimizeMode() && (view = getView()) != null && (rootView = view.getRootView()) != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._01l_res_0x7f0aafd1)) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.05YD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    View rootView2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View view2 = this.a.getView();
                    if (view2 != null && (rootView2 = view2.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.v_e_res_0x7f0a918a)) != null) {
                        height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                    } else {
                        height = 0;
                    }
                    int height2 = frameLayout.getHeight();
                    FpsRecyclerView fpsRecyclerView2 = this.a.mContentView;
                    if (fpsRecyclerView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fpsRecyclerView2, new FrameLayout.LayoutParams(-1, height - height2));
                    }
                }
            });
        }
        fpsRecyclerView.setLayoutManager(new LinearLayoutManager(fpsRecyclerView.getContext()));
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        List<AlbumInfoStruct> list = this.infoParams.c;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new AnonymousClass0928(1, (AlbumInfoStruct) it.next(), 4));
            }
        }
        fpsRecyclerView.setAdapter(new LongVideoSeriesAdapter(activity, arrayList));
        setAnchorPosition(fpsRecyclerView);
        return fpsRecyclerView;
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initContent(FrameLayout contentContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        contentContainer.addView(getContentView());
    }

    private final View getTitleView(FrameLayout frameLayout) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2c94, frameLayout, false);
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
        View titleView = getTitleView(topTitleContainer);
        if (C1DW4.LIZIZ.LIZIZ()) {
            C1214150hak.LJFF(titleView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        topTitleContainer.addView(titleView);
        Intrinsics.checkNotNull(titleView);
        bindTopTitle(titleView);
    }

    private final void bindTopTitle(View view) {
        LVideoBriefStruct lVideoBriefStruct = this.infoParams.a;
        if (lVideoBriefStruct != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(C2314008vH.LJII(lVideoBriefStruct));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3205));
            if (C1DW4.LIZIZ.LIZIZ()) {
                C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((QLiveData) AnonymousClass0923.LIZ(activity).a.getValue()).observe(activity, this.observer);
        }
    }

    private final void setAnchorPosition(RecyclerView recyclerView) {
        String str;
        int i;
        AlbumInfoStruct albumInfoStruct;
        Aweme aweme = this.panelParams.LIZ;
        if (aweme != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                str = albumInfoStruct.albumId;
            } else {
                str = null;
            }
            List<AlbumInfoStruct> list = this.infoParams.c;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (list != null && str != null) {
                Iterator<AlbumInfoStruct> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().albumId, str)) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                list.size();
                if (i2 >= 0) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        if (i2 > 0) {
                            i = i2 - 1;
                        } else {
                            i = 0;
                        }
                        linearLayoutManager.scrollToPositionWithOffset(i, 0);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoSeriesDialogPanel(AnonymousClass0944 infoParams, C2314108vI panelParams) {
        super(panelParams);
        Intrinsics.checkNotNullParameter(infoParams, "infoParams");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.infoParams = infoParams;
        this.panelParams = panelParams;
        this.observer = new AObjectS142S0100000_2(this, 89);
    }
}
