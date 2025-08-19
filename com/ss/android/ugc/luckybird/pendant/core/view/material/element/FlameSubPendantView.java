package com.ss.android.ugc.luckybird.pendant.core.view.material.element;

import X.AbstractC1056603xx;
import X.C0XNL;
import X.C1135730fYG;
import X.C1136920faB;
import X.C1137170faa;
import X.C1137730fbU;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FlameSubPendantView;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FlameSubPendantView extends AbstractC1056603xx {
    public C1136920faB a;
    public final Lazy b;
    public final C1137730fbU c;
    public final SimpleDateFormat d;
    public Map<Integer, View> e;

    public final SimpleDateFormat getCUR_TIME_FORMAT() {
        return this.d;
    }

    private final Keva getKeva() {
        return (Keva) this.b.getValue();
    }

    public final String getActivityName() {
        C1136920faB c1136920faB = this.a;
        if (c1136920faB != null) {
            return c1136920faB.LJ();
        }
        return null;
    }

    public final void LIZJ() {
        ((ImageView) LIZ(R.id.i9__res_0x7f0a3f36)).setImageBitmap(null);
        LIZ(R.id.i9__res_0x7f0a3f35).setVisibility(8);
    }

    private final int getCloseClickNum() {
        C1136920faB c1136920faB = this.a;
        if (c1136920faB == null) {
            return 0;
        }
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1136920faB.LJ());
        sb.append("_close_click_num");
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    private final long getLastCloseClickTime() {
        C1136920faB c1136920faB = this.a;
        if (c1136920faB == null) {
            return 0L;
        }
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1136920faB.LJ());
        sb.append("_close_click_timestamp");
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    private final long getLastOpenClickTime() {
        C1136920faB c1136920faB = this.a;
        if (c1136920faB == null) {
            return 0L;
        }
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1136920faB.LJ());
        sb.append("_open_click_timestamp");
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    private final long getServerTime() {
        Long lValueOf;
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        if (iSpecActUtilLIZIZ != null) {
            lValueOf = Long.valueOf(iSpecActUtilLIZIZ.getServerTime());
        } else {
            lValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getServerTime() time = ");
        sb.append(lValueOf);
        C1137170faa.LIZ(4, "FlameSubPendantView", StringBuilderCache.release(sb));
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public final void LJ() {
        String strLIZ;
        C1136920faB c1136920faB = this.a;
        if (c1136920faB != null) {
            strLIZ = c1136920faB.LIZ();
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(strLIZ, "click_after_close")) {
            LIZJ();
        }
        C1136920faB c1136920faB2 = this.a;
        if (c1136920faB2 != null) {
            Keva keva = getKeva();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1136920faB2.LJ());
            sb.append("_open_click_timestamp");
            keva.storeLong(StringBuilderCache.release(sb), getServerTime());
        }
        C1135730fYG.LIZJ(this.a, "open");
    }

    public final void LJFF() {
        C1136920faB c1136920faB = this.a;
        if (c1136920faB == null) {
            return;
        }
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1136920faB.LJ());
        sb.append("_close_click_num");
        String strRelease = StringBuilderCache.release(sb);
        Keva keva2 = getKeva();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c1136920faB.LJ());
        sb2.append("_close_click_num");
        keva.storeInt(strRelease, keva2.getInt(StringBuilderCache.release(sb2), 0) + 1);
        Keva keva3 = getKeva();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c1136920faB.LJ());
        sb3.append("_close_click_timestamp");
        keva3.storeLong(StringBuilderCache.release(sb3), getServerTime());
        LIZJ();
        C1135730fYG.LIZJ(this.a, "close");
    }

    public final boolean LIZIZ() {
        C1136920faB c1136920faB = this.a;
        if (c1136920faB == null) {
            return false;
        }
        long serverTime = getServerTime();
        if (serverTime >= c1136920faB.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serverTime = ");
            sb.append(serverTime);
            sb.append(" serverTime > endTime ");
            sb.append(c1136920faB.LIZJ());
            C1137170faa.LIZ(4, "FlameSubPendantView", StringBuilderCache.release(sb));
            return false;
        }
        long lastCloseClickTime = getLastCloseClickTime();
        if (lastCloseClickTime != 0 && LIZLLL(lastCloseClickTime, getServerTime())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lastCloseClickTime = ");
            sb2.append(lastCloseClickTime);
            sb2.append(" isTodayByServerTime()");
            C1137170faa.LIZ(4, "FlameSubPendantView", StringBuilderCache.release(sb2));
            return false;
        }
        if (getCloseClickNum() >= c1136920faB.LIZIZ()) {
            C1137170faa.LIZ(4, "FlameSubPendantView", "getCloseClickNum() >= closeTimes");
            return false;
        }
        String strLJI = c1136920faB.LJI();
        if (strLJI != null && strLJI.length() != 0) {
            long lastOpenClickTime = getLastOpenClickTime();
            if (!Intrinsics.areEqual(c1136920faB.LIZ(), "click_after_close") || lastOpenClickTime == 0 || !LIZLLL(lastOpenClickTime, getServerTime())) {
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("lastClickTime = ");
            sb3.append(lastOpenClickTime);
            sb3.append(" isTodayByServerTime()");
            C1137170faa.LIZ(4, "FlameSubPendantView", StringBuilderCache.release(sb3));
            return false;
        }
        C1137170faa.LIZ(4, "FlameSubPendantView", "schema.isNullOrEmpty()");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlameSubPendantView(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(577));
        this.c = new C1137730fbU();
        this.d = new SimpleDateFormat("yyyy-MM-dd");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1174, this, true);
        this.e = new LinkedHashMap();
    }

    public final View LIZ(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1056603xx, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.mat.el.FlameSubPendantView", "com_ss_android_ugc_luckybird_pendant_core_view_material_element_FlameSubPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(C1136920faB c1136920faB) {
        this.a = c1136920faB;
        if (c1136920faB != null) {
            if (LIZIZ()) {
                long jLJII = c1136920faB.LJII() - getServerTime();
                if (jLJII > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("postDelayedHelper.postDelayed time ");
                    sb.append(jLJII);
                    C1137170faa.LIZ(4, "FlameSubPendantView", StringBuilderCache.release(sb));
                    C1137730fbU c1137730fbU = this.c;
                    ThreadUtils.LIZ(c1137730fbU.LJ);
                    ActivityStack.removeAppBackGroundListener(c1137730fbU.LIZLLL);
                    c1137730fbU.LJ = null;
                    c1137730fbU.LIZLLL = null;
                    this.c.LIZIZ(new Runnable() { // from class: X.0faC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1137170faa.LIZ(4, "FlameSubPendantView", "trigger start time");
                            FlameSubPendantView flameSubPendantView = this.a;
                            flameSubPendantView.LJI(flameSubPendantView.a);
                        }
                    }, jLJII * 1000);
                    return;
                }
                this.a = c1136920faB;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c1136920faB.LJFF());
                lightenImageRequestBuilderLoad.intoImageView((ImageView) LIZ(R.id.i9__res_0x7f0a3f36));
                lightenImageRequestBuilderLoad.display();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, c1136920faB, 1208));
                C1135730fYG.LIZJ(this.a, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.i9_), new ACListenerS40S0100000_2(this, 4464));
                if (LIZIZ()) {
                    LIZ(R.id.i9__res_0x7f0a3f35).setVisibility(0);
                } else {
                    LIZJ();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("postDelayedHelper.postDelayed time to endTime ");
                sb2.append(c1136920faB.LIZJ() - getServerTime());
                C1137170faa.LIZ(4, "FlameSubPendantView", StringBuilderCache.release(sb2));
                C1137730fbU c1137730fbU2 = this.c;
                ThreadUtils.LIZ(c1137730fbU2.LJ);
                ActivityStack.removeAppBackGroundListener(c1137730fbU2.LIZLLL);
                c1137730fbU2.LJ = null;
                c1137730fbU2.LIZLLL = null;
                this.c.LIZIZ(new Runnable() { // from class: X.0faD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1137170faa.LIZ(4, "FlameSubPendantView", "trigger end time");
                        FlameSubPendantView flameSubPendantView = this.a;
                        flameSubPendantView.LJI(flameSubPendantView.a);
                    }
                }, (c1136920faB.LIZJ() - getServerTime()) * 1000);
                return;
            }
            C1137170faa.LIZ(4, "FlameSubPendantView", "onUnBindSubPendantModel");
            LIZJ();
        }
    }

    public final boolean LIZLLL(long j, long j2) {
        long j3 = 1000;
        return Intrinsics.areEqual(this.d.format(new Date(j * j3)), this.d.format(new Date(j2 * j3)));
    }
}
