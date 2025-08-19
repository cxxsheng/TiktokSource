package com.ss.android.ugc.aweme.feed.widget;

import X.C06OY;
import X.C920120ZwV;
import X.C922050Zzc;
import X.InterfaceC1162204Zt;
import X.InterfaceC921980ZzV;
import Y.ACListenerS59S0100000_22;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DetailLivePreviewStatus;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailPreviewStatusManager extends VHWidget {
    public C06OY o;
    public Aweme p;
    public final List<Aweme> q = new ArrayList();
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 681));
    public boolean s = true;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveDetailAdGestureWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.dvn;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        ui(true);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        this.o = (C06OY) Nh(C06OY.class);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS59S0100000_22(this, 28));
        }
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zpd
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "previewStatusUpdateProcessor";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.ui(false);
            }
        });
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        Iterator<Aweme> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().detailLivePreviewStatus = DetailLivePreviewStatus.INITIAL;
        }
        ((ArrayList) this.q).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gi() {
        /*
            r5 = this;
            super.gi()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r5.p
            r3 = 0
            r2 = 0
            r1 = 1
            if (r4 == 0) goto L30
            X.0Zzc r0 = r5.getUnRecyclableData()
            if (r0 == 0) goto L30
            boolean r0 = r0.LIZIZ
            if (r0 != r1) goto L30
            java.lang.String r1 = r4.getAid()
            kotlin.Lazy r0 = r5.r
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = (com.ss.android.ugc.aweme.feed.param.FeedParam) r0
            if (r0 == 0) goto L26
            java.lang.String r2 = r0.getAid()
        L26:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r0 = r0 ^ 1
            r5.ui(r0)
            return
        L30:
            boolean r0 = X.C173500eo.LIZ
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.p
            if (r0 == 0) goto L55
            java.lang.String r1 = r0.getAid()
        L3c:
            kotlin.Lazy r0 = r5.r
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = (com.ss.android.ugc.aweme.feed.param.FeedParam) r0
            if (r0 == 0) goto L4a
            java.lang.String r2 = r0.getAid()
        L4a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto L51
        L50:
            r3 = 1
        L51:
            r5.ui(r3)
            return
        L55:
            r1 = r2
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.DetailPreviewStatusManager.gi():void");
    }

    public final void ui(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        DetailLivePreviewStatus detailLivePreviewStatus;
        this.s = z;
        Aweme aweme = this.p;
        if (aweme != null) {
            if (z) {
                detailLivePreviewStatus = DetailLivePreviewStatus.LIVE_PREVIEW;
            } else {
                detailLivePreviewStatus = DetailLivePreviewStatus.LIVE_DETAIL;
            }
            aweme.detailLivePreviewStatus = detailLivePreviewStatus;
        }
        C06OY c06oy = this.o;
        if (c06oy != null && (interfaceC1162204ZtZk1 = c06oy.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(this.s));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        C922050Zzc unRecyclableData;
        C920120ZwV c920120ZwV;
        if (room == null) {
            return;
        }
        VHPreviewContext vHPreviewContextEh = Eh();
        String aid = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.p = aweme;
        if ((!CollectionsKt___CollectionsKt.contains(this.q, aweme)) && aweme != null) {
            ((ArrayList) this.q).add(aweme);
        }
        Aweme aweme2 = this.p;
        if (aweme2 != null && (unRecyclableData = getUnRecyclableData()) != null && unRecyclableData.LIZIZ) {
            String aid2 = aweme2.getAid();
            FeedParam feedParam = (FeedParam) this.r.getValue();
            if (feedParam != null) {
                aid = feedParam.getAid();
            }
            ui(!Intrinsics.areEqual(aid2, aid));
        }
    }
}
