package com.ss.android.ugc.aweme.poi.collect.view;

import X.AbstractC20743315zY;
import X.C0XNL;
import X.InterfaceC20742415zP;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFeedBottomCollectView extends AbstractC20743315zY {
    public Map<Integer, View> i;
    public PoiStruct j;
    public PoiStruct k;
    public PoiStruct l;

    /* renamed from: m, reason: collision with root package name */
    public String f11674m;
    public long n;
    public boolean o;
    public String p;
    public String q;
    public FeedParam r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC20742415zP f11675t;

    @Override // X.AbstractC20743415zZ
    public DmtTextView getCollectTextView() {
        return null;
    }

    @Override // X.AbstractC20743415zZ
    public int getLayoutId() {
        return R.layout.__res_0x7f0d28a6;
    }

    public final PoiStruct getAnchorPoiInfo() {
        return this.j;
    }

    public final String getAuthorId() {
        return this.p;
    }

    @Override // X.AbstractC20743415zZ
    public String getAwemeId() {
        return this.f11674m;
    }

    public final String getCurrenAwemeId() {
        return this.f11674m;
    }

    public final long getCurrentAwemeLikeCount() {
        return this.n;
    }

    public final PoiStruct getDetailPoiInfo() {
        return this.k;
    }

    public final String getGroupId() {
        return this.q;
    }

    public final FeedParam getParams() {
        return this.r;
    }

    public final PoiStruct getPoiInfo() {
        return this.l;
    }

    @Override // X.AbstractC20743315zY
    public final void V1() {
        super.V1();
        setCollectUi(this.e);
    }

    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ
    public final void D1() {
        int i;
        float alpha;
        CheckableImageView collectImageView = getCollectImageView();
        if (collectImageView != null) {
            CheckableImageView collectImageView2 = getCollectImageView();
            if (collectImageView2 != null) {
                alpha = collectImageView2.getAlpha();
            } else {
                alpha = 0.0f;
            }
            collectImageView.LJIIL(alpha);
        }
        setCollectUi(!this.e);
        if (this.e) {
            i = R.string.__res_0x7f116909;
        } else {
            i = R.string.__res_0x7f11690a;
        }
        setContentDescription(ResUtilKt.getString(i));
    }

    @Override // X.AbstractC20743415zZ
    public CheckableImageView getCollectImageView() {
        if (this.i == null) {
            this.i = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.i.get(Integer.valueOf(R.id.ts7));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ts7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.i.put(Integer.valueOf(R.id.ts7), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        return (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0212  */
    @Override // X.AbstractC20743415zZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20745915zy E1() {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.collect.view.PoiFeedBottomCollectView.E1():X.15zy");
    }

    public final void setAnchorPoiInfo(PoiStruct poiStruct) {
        this.j = poiStruct;
    }

    public final void setCurrenAwemeId(String str) {
        this.f11674m = str;
    }

    public final void setCurrentAwemeLikeCount(long j) {
        this.n = j;
    }

    public final void setDetailPoiInfo(PoiStruct poiStruct) {
        this.k = poiStruct;
    }

    public final void setFromFE(boolean z) {
        this.s = z;
    }

    public final void setOgcAweme(boolean z) {
        this.o = z;
    }

    public final void setParams(FeedParam feedParam) {
        this.r = feedParam;
    }

    public final void setPoiInfo(PoiStruct poiStruct) {
        this.l = poiStruct;
    }

    public final void setAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.p = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectImage(boolean z) {
        if (z) {
            CheckableImageView collectImageView = getCollectImageView();
            if (collectImageView != null) {
                collectImageView.setImageResource(R.drawable.__res_0x7f08156a);
                return;
            }
            return;
        }
        CheckableImageView collectImageView2 = getCollectImageView();
        if (collectImageView2 == null) {
            return;
        }
        collectImageView2.setImageResource(R.drawable.__res_0x7f081569);
    }

    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.PoiFeedBottomCollectView", "com_ss_android_ugc_aweme_poi_collect_view_PoiFeedBottomCollectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiFeedBottomCollectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    @Override // X.AbstractC20743415zZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L1(boolean r9, com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse r10) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.collect.view.PoiFeedBottomCollectView.L1(boolean, com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFeedBottomCollectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new LinkedHashMap();
        this.p = "";
        this.q = "";
    }

    @Override // X.AbstractC20743315zY
    public final void Q1(PoiFeedCollectViewModel collectViewModel, String poiId, boolean z, String source, String fToken, String fSceneName) {
        Intrinsics.checkNotNullParameter(collectViewModel, "collectViewModel");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(fToken, "fToken");
        Intrinsics.checkNotNullParameter(fSceneName, "fSceneName");
        super.Q1(collectViewModel, poiId, z, source, fToken, fSceneName);
        setCollectViewModel(collectViewModel);
        setPoiId(poiId);
        setCollect(z);
        setSource(source);
        setFToken(fToken);
        setFSceneName(fSceneName);
        setCollectUi(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 598));
        setAccessibility(z);
    }
}
