package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.AbstractC1652906Sm;
import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C124W;
import X.C127W;
import X.C1791230wbW;
import X.C197349123c;
import X.C197398124z;
import X.C197415125q;
import X.C1EWE;
import X.C445480HSd;
import X.C826890WPc;
import X.InterfaceC1652806Sl;
import X.InterfaceC197421125w;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CellularEnhancementHelper extends AbstractC197420125v {
    public final Lazy c;
    public boolean d;
    public boolean e;
    public long f;
    public int g;
    public int h;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        this.d = false;
        this.e = false;
    }

    public final C127W LJIIJ() {
        return (C127W) this.c.getValue();
    }

    public final boolean LJIIJJI() {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w == null || (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) == null || !iXPlayApiForLiveLJFF.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC197420125v
    public final void LIZJ() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());
        SharedPreferences.Editor editorEdit = C826890WPc.LIZIZ().edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" _");
        sb.append(this.f);
        editorEdit.putString("SP_KEY_MOBILE_TRAFFIC_COMSUMPTION", StringBuilderCache.release(sb)).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c8  */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0HSc] */
    @Override // X.AbstractC197420125v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.performance.CellularEnhancementHelper.LJIIIIZZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellularEnhancementHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(244));
        this.g = -1;
        this.h = -1;
    }

    @Override // X.AbstractC197420125v
    public void onPerformanceEvent(C197415125q c197415125q) {
        InterfaceC197421125w interfaceC197421125w;
        boolean z;
        final Context context;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        Context context2;
        int iIntValue;
        Context context3;
        C124W c124wLIZJ;
        super.onPerformanceEvent(c197415125q);
        if (LJIIJ().LJ() == 0) {
            C1EWE.LIZIZ(4, "CellularEnhancementHelper", "config.enable  == 0");
            return;
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        Boolean boolValueOf = null;
        Context context4 = null;
        if (interfaceC197421125w2 != null && interfaceC197421125w2.context() != null && c197415125q != null && c197415125q.LJI() != null && c197415125q.LJFF() != null && c197415125q.LJIJJ() != null && c197415125q.LJI().intValue() > 0 && c197415125q.LJIJJ().intValue() >= 100 && (interfaceC197421125w = this.a.LIZ) != null && interfaceC197421125w.isShowing()) {
            if (this.e) {
                C1EWE.LIZIZ(4, "CellularEnhancementHelper", "return because curPlayFuncOpened == true");
                InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
                if (interfaceC197421125w3 != null && (context2 = interfaceC197421125w3.context()) != null && C445480HSd.LIZJ(context2) == 1 && this.g >= 0) {
                    long j = this.f;
                    Integer numLJIIJJI = c197415125q.LJIIJJI();
                    if (numLJIIJJI != null) {
                        iIntValue = numLJIIJJI.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    long j2 = j + iIntValue;
                    this.f = j2;
                    long j3 = (j2 / 1000) / 8;
                    int iLJFF = LJIIJ().LJFF();
                    int i = this.g;
                    if (j3 >= iLJFF * (i + 1) && i <= LJIIJ().LIZIZ()) {
                        int i2 = this.g + 1;
                        this.g = i2;
                        InterfaceC197421125w interfaceC197421125w4 = this.a.LIZ;
                        if (interfaceC197421125w4 != null && (context3 = interfaceC197421125w4.context()) != null) {
                            InterfaceC197421125w interfaceC197421125w5 = this.a.LIZ;
                            if ((interfaceC197421125w5 != null && interfaceC197421125w5.LJJLIIIJL()) || i2 <= 0) {
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(LJIIJ().LJFF() * i2);
                            sb.append("MB");
                            String string = context3.getString(R.string.__res_0x7f1134d0, StringBuilderCache.release(sb));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            this.a.LJIJJLI.LJIIL(PageSessionHandleDelay.DEFAULT, string);
                            InterfaceC197421125w interfaceC197421125w6 = this.a.LIZ;
                            if (interfaceC197421125w6 == null || (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w6)) == null) {
                                return;
                            }
                            String consumption = String.valueOf(LJIIJ().LJFF() * i2);
                            Intrinsics.checkNotNullParameter(consumption, "consumption");
                            C197398124z c197398124z = c124wLIZJ.k;
                            c197398124z.getClass();
                            c197398124z.LIZ.LJL("livesdk_cg_network_data_consume_wiondow_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("window_type", consumption)));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (LJIIJJI()) {
                C1EWE.LIZIZ(4, "CellularEnhancementHelper", "return because isFunctionOpen == true");
                this.e = true;
                InterfaceC197421125w interfaceC197421125w7 = this.a.LIZ;
                if (interfaceC197421125w7 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w7.LJFF()) != null) {
                    iXPlayApiForLiveLJFF.LJI();
                    return;
                }
                return;
            }
            if (this.d && c197415125q.LJFF().intValue() / c197415125q.LJI().intValue() > LJIIJ().LIZ()) {
                InterfaceC197421125w interfaceC197421125w8 = this.a.LIZ;
                if (interfaceC197421125w8 != null) {
                    context4 = interfaceC197421125w8.context();
                }
                if (C445480HSd.LIZJ(context4) == 1 && this.h == 1) {
                    SharedPreferences sharedPreferencesLIZIZ = C826890WPc.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(sharedPreferencesLIZIZ, "getSp(...)");
                    int iLIZIZ = C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, "SP_CLOUD_GAME_CELLULAR_ENHANCEMENT_TIPS_COUNT");
                    SharedPreferences sharedPreferencesLIZIZ2 = C826890WPc.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(sharedPreferencesLIZIZ2, "getSp(...)");
                    long jLIZJ = C1791230wbW.LIZJ(sharedPreferencesLIZIZ2, "SP_KEY_CELLULAR_ENHANCEMENT_TIPS_TIME");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hasReachedTipsLimit showCount = ");
                    sb2.append(iLIZIZ);
                    C1EWE.LIZIZ(4, "CellularEnhancementHelper", StringBuilderCache.release(sb2));
                    if (jLIZJ != 0) {
                        long time = (new Date().getTime() - jLIZJ) / 86400000;
                        if (time > LJIIJ().LIZLLL()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("hasReachedTipsLimit diffData = ");
                        sb3.append(time);
                        C1EWE.LIZIZ(4, "CellularEnhancementHelper", StringBuilderCache.release(sb3));
                    } else {
                        z = true;
                    }
                    if (iLIZIZ <= LJIIJ().LIZJ() && z) {
                        final CloudGameDialogHelper cloudGameDialogHelper = this.a.LJ;
                        final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 413);
                        cloudGameDialogHelper.getClass();
                        cloudGameDialogHelper.e = true;
                        Date date = new Date();
                        SharedPreferences sharedPreferencesLIZIZ3 = C826890WPc.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(sharedPreferencesLIZIZ3, "getSp(...)");
                        C826890WPc.LIZIZ().edit().putLong("SP_KEY_CELLULAR_ENHANCEMENT_TIPS_TIME", date.getTime()).putInt("SP_CLOUD_GAME_CELLULAR_ENHANCEMENT_TIPS_COUNT", C1791230wbW.LIZIZ(sharedPreferencesLIZIZ3, "SP_CLOUD_GAME_CELLULAR_ENHANCEMENT_TIPS_COUNT") + 1).apply();
                        InterfaceC197421125w interfaceC197421125w9 = cloudGameDialogHelper.a.LIZ;
                        if (interfaceC197421125w9 != null && (context = interfaceC197421125w9.context()) != null) {
                            AbstractC1652906Sm abstractC1652906Sm = new AbstractC1652906Sm(context) { // from class: X.06Sn
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context, null, 0);
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ilf)).setText(R.string.__res_0x7f11347d);
                                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.imf)).setText(R.string.__res_0x7f11347e);
                                }

                                @Override // X.AbstractC1652906Sm, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf2 = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf2 != null) {
                                        boolean zBooleanValue = boolValueOf2.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.g.cl.pag.CloudGameCellularEnhancementTip", "com_bytedance_gamecp_cloudgame_impl_page_CloudGameCellularEnhancementTip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                            };
                            abstractC1652906Sm.setAction(new InterfaceC1652806Sl() { // from class: X.123B
                                @Override // X.InterfaceC1652806Sl
                                public final void onShow() {
                                }

                                @Override // X.InterfaceC1652806Sl
                                public final void LIZ() {
                                    aLambdaS923S0100000_39.invoke(Boolean.TRUE);
                                    cloudGameDialogHelper.a.LJIJJLI.LJIIJ();
                                }

                                @Override // X.InterfaceC1652806Sl
                                public final void onCloseClick() {
                                    aLambdaS923S0100000_39.invoke(Boolean.FALSE);
                                    cloudGameDialogHelper.a.LJIJJLI.LJIIJ();
                                }
                            });
                            cloudGameDialogHelper.a.LJIJJLI.LJIILL(abstractC1652906Sm, 5000L, true, false, null);
                            ThreadUtils.LIZ().postDelayed(new Runnable() { // from class: X.129U
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    cloudGameDialogHelper.e = false;
                                }
                            }, 5000L);
                            C124W c124wLIZ = C197349123c.LIZ(cloudGameDialogHelper.a.LJJII);
                            if (c124wLIZ != null) {
                                c124wLIZ.k.LIZ.LJL("livesdk_cg_network_speed_wiondow_show", MapsKt__MapsKt.emptyMap());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("return because middleWire.runtime?.isShowing() ");
        InterfaceC197421125w interfaceC197421125w10 = this.a.LIZ;
        if (interfaceC197421125w10 != null) {
            boolValueOf = Boolean.valueOf(interfaceC197421125w10.isShowing());
        }
        sb4.append(boolValueOf);
        sb4.append(" event ");
        sb4.append(c197415125q);
        C1EWE.LIZIZ(6, "CellularEnhancementHelper", StringBuilderCache.release(sb4));
    }
}
