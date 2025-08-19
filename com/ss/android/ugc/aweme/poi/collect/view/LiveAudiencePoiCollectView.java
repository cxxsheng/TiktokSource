package com.ss.android.ugc.aweme.poi.collect.view;

import X.AbstractC20743315zY;
import X.C0XNL;
import X.C20745815zx;
import X.C20745915zy;
import X.InterfaceC20743715zc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveAudiencePoiCollectView extends AbstractC20743315zY {
    public Map<Integer, View> i;
    public InterfaceC20743715zc j;
    public String k;
    public String l;

    @Override // X.AbstractC20743415zZ
    public String getAwemeId() {
        return null;
    }

    @Override // X.AbstractC20743415zZ
    public int getLayoutId() {
        return R.layout.__res_0x7f0d29c8;
    }

    public final String getAnchorId() {
        return this.k;
    }

    public final InterfaceC20743715zc getPoiCollectListener() {
        return this.j;
    }

    public final String getRoomId() {
        return this.l;
    }

    @Override // X.AbstractC20743415zZ
    public CheckableImageView getCollectImageView() {
        return (CheckableImageView) X1(R.id.tve);
    }

    @Override // X.AbstractC20743415zZ
    public DmtTextView getCollectTextView() {
        return (DmtTextView) X1(R.id.tx6);
    }

    @Override // X.AbstractC20743315zY, X.AbstractC20743415zZ
    public final void D1() {
        float alpha;
        getCollectViewModel();
        getCollectViewModel();
        getCollectViewModel();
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
    }

    @Override // X.AbstractC20743415zZ
    public final C20745915zy E1() {
        C20745815zx c20745815zx = new C20745815zx();
        c20745815zx.LIZLLL = "live";
        c20745815zx.LJI = getPoiId();
        c20745815zx.LJJIJLIJ = "half_screen";
        c20745815zx.LJJIJIL = this.k;
        c20745815zx.LJJIJL = this.l;
        return new C20745915zy(c20745815zx);
    }

    public final void setAnchorId(String str) {
        this.k = str;
    }

    public final void setPoiCollectListener(InterfaceC20743715zc interfaceC20743715zc) {
        this.j = interfaceC20743715zc;
    }

    public final void setRoomId(String str) {
        this.l = str;
    }

    @Override // X.AbstractC20743415zZ
    public void setBackground(boolean z) {
        setBackgroundResource(R.drawable.__res_0x7f084cbd);
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectImage(boolean z) {
        int i;
        CheckableImageView collectImageView = getCollectImageView();
        if (collectImageView != null) {
            if (z) {
                i = R.drawable.__res_0x7f084238;
            } else {
                i = R.drawable.__res_0x7f084d37;
            }
            collectImageView.setImageResource(i);
        }
    }

    public final View X1(int i) {
        if (this.i == null) {
            this.i = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.i.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.i.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.LiveAudiencePoiCollectView", "com_ss_android_ugc_aweme_poi_collect_view_LiveAudiencePoiCollectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC20743415zZ
    public void setCollectTxt(boolean z) {
        int i;
        int i2;
        if (TiktokSkinHelper.isNightMode()) {
            i = R.color.TextPrimary;
        } else {
            i = R.color.TextReverse;
        }
        DmtTextView collectTextView = getCollectTextView();
        if (collectTextView != null) {
            collectTextView.setTextColor(ResUtilKt.getColor(i));
        }
        DmtTextView collectTextView2 = getCollectTextView();
        if (collectTextView2 != null) {
            if (z) {
                i2 = R.string.__res_0x7f1168c9;
            } else {
                i2 = R.string.__res_0x7f1168ae;
            }
            collectTextView2.setText(i2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveAudiencePoiCollectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC20743415zZ
    public final void L1(boolean z, PoiCollectResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!z) {
            DmtToast.makePositiveToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f116893).show();
        }
        setCollect(z);
        setCollectUi(z);
        InterfaceC20743715zc interfaceC20743715zc = this.j;
        if (interfaceC20743715zc != null) {
            interfaceC20743715zc.onSuccess(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAudiencePoiCollectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new LinkedHashMap();
    }
}
