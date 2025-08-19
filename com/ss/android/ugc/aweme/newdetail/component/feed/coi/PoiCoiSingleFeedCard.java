package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import O.O;
import X.AnonymousClass1667;
import X.C0XNL;
import X.C2226408h9;
import Y.ACListenerS7S0101000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiSingleFeedCard;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.feedback.CoiFeedBackCellView;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.feedback.CoiFeedBackView;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiCoiSingleFeedCard extends AbsCoiFeedView {
    public String A;
    public final PoiCoiImageView B;
    public final PoiCoiDynamicInfoView C;
    public final PoiRepeatTextureBgView D;
    public final FrameLayout E;
    public final View F;
    public final DuxImageView G;
    public C2226408h9 H;
    public final DuxImageView I;

    /* renamed from: J, reason: collision with root package name */
    public final CoiFeedBackView f11432J;
    public String K;
    public final AObjectS142S0100000_2 L;
    public final AnonymousClass1667 M;
    public final View y;
    public String z;

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView
    public String getCardClickEventName() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView
    public String getCoiStyle() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView
    public View getRoot() {
        return this.y;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        getDataCenter().LJIJJLI().removeObserver(this.L);
        getDataCenter().LJJJJZ(1, "poi_coi_feedback").removeObserver(this.M);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r6 = this;
            super.onCreate()
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r6.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.z
            java.lang.String r0 = "skin_style"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof X.C2226408h9
            r5 = 0
            if (r0 == 0) goto L1b
            X.08h9 r1 = (X.C2226408h9) r1
        L16:
            r6.H = r1
            if (r1 == 0) goto L1d
            goto L1f
        L1b:
            r1 = r5
            goto L16
        L1d:
            r0 = r5
            goto L27
        L1f:
            X.1IWJ r0 = r1.LIZJ     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L1d
            java.lang.String r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L56
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L43
            android.content.Context r1 = r6.getContext()     // Catch: java.lang.Throwable -> L56
            r0 = 2131100198(0x7f060226, float:1.781277E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)     // Catch: java.lang.Throwable -> L56
        L38:
            android.widget.FrameLayout r0 = r6.E     // Catch: java.lang.Throwable -> L56
            r0.setBackgroundColor(r1)     // Catch: java.lang.Throwable -> L56
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L56
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L56
            goto L69
        L43:
            X.08h9 r0 = r6.H     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L54
            X.1IWJ r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L56
        L4f:
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L56
            goto L38
        L54:
            r0 = r5
            goto L4f
        L56:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.new1.com3.f.coi2.poi90"
            java.lang.String r2 = "oc"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L69:
            com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView r1 = r6.D
            X.08h9 r0 = r6.H
            if (r0 == 0) goto L71
            X.08l4 r5 = r0.LJFF
        L71:
            r1.setManager(r5)
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r2 = r6.getDataCenter()
            r1 = 1
            java.lang.String r0 = "poi_coi_feedback"
            androidx.lifecycle.MutableLiveData r1 = r2.LJJJJZ(r1, r0)
            X.1667 r0 = r6.M
            r1.observe(r6, r0)
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r0 = r6.getDataCenter()
            X.0zqd r1 = r0.LJIJJLI()
            Y.AObjectS142S0100000_2 r0 = r6.L
            r1.observe(r6, r0)
            com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter r0 = r6.getDataCenter()
            X.0zqc r2 = r0.LJJLIIIJLLLLLLLZ()
            kotlin.jvm.internal.ALambdaS926S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 340(0x154, float:4.76E-43)
            r1.<init>(r6, r0)
            X.04yC r0 = new X.04yC
            r0.<init>(r1)
            r2.observe(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiSingleFeedCard.onCreate():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02e8 A[Catch: all -> 0x0468, TryCatch #0 {all -> 0x0468, blocks: (B:34:0x0164, B:36:0x0173, B:39:0x017a, B:41:0x0194, B:43:0x019a, B:44:0x01a3, B:46:0x01a9, B:48:0x01bc, B:50:0x01c2, B:52:0x01ca, B:54:0x01d0, B:56:0x01ef, B:58:0x01f5, B:59:0x01fe, B:61:0x0204, B:63:0x0217, B:64:0x021b, B:66:0x0223, B:69:0x022a, B:71:0x0242, B:73:0x0248, B:74:0x0251, B:76:0x0257, B:78:0x026a, B:79:0x026e, B:81:0x0276, B:84:0x027d, B:86:0x0295, B:88:0x029b, B:89:0x02a4, B:91:0x02aa, B:93:0x02bd, B:94:0x02c1, B:96:0x02c9, B:99:0x02d0, B:101:0x02e8, B:103:0x02ee, B:104:0x02f7, B:106:0x02fd, B:108:0x0310, B:109:0x0314, B:111:0x031c, B:114:0x0323, B:116:0x033b, B:118:0x0341, B:119:0x034a, B:121:0x0350, B:123:0x0363, B:124:0x0367, B:126:0x036f, B:129:0x0376, B:131:0x038d, B:134:0x0394, B:136:0x03ab, B:139:0x03b2, B:141:0x03c5, B:143:0x03cb, B:145:0x03d1, B:147:0x03dc, B:149:0x03e2, B:150:0x03eb, B:152:0x03f1, B:154:0x0404, B:155:0x0408, B:157:0x0410, B:160:0x0417, B:162:0x0420, B:164:0x0426, B:165:0x042f, B:167:0x0435, B:169:0x0448, B:170:0x044c, B:172:0x0454, B:175:0x045b, B:176:0x045e), top: B:182:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x033b A[Catch: all -> 0x0468, TryCatch #0 {all -> 0x0468, blocks: (B:34:0x0164, B:36:0x0173, B:39:0x017a, B:41:0x0194, B:43:0x019a, B:44:0x01a3, B:46:0x01a9, B:48:0x01bc, B:50:0x01c2, B:52:0x01ca, B:54:0x01d0, B:56:0x01ef, B:58:0x01f5, B:59:0x01fe, B:61:0x0204, B:63:0x0217, B:64:0x021b, B:66:0x0223, B:69:0x022a, B:71:0x0242, B:73:0x0248, B:74:0x0251, B:76:0x0257, B:78:0x026a, B:79:0x026e, B:81:0x0276, B:84:0x027d, B:86:0x0295, B:88:0x029b, B:89:0x02a4, B:91:0x02aa, B:93:0x02bd, B:94:0x02c1, B:96:0x02c9, B:99:0x02d0, B:101:0x02e8, B:103:0x02ee, B:104:0x02f7, B:106:0x02fd, B:108:0x0310, B:109:0x0314, B:111:0x031c, B:114:0x0323, B:116:0x033b, B:118:0x0341, B:119:0x034a, B:121:0x0350, B:123:0x0363, B:124:0x0367, B:126:0x036f, B:129:0x0376, B:131:0x038d, B:134:0x0394, B:136:0x03ab, B:139:0x03b2, B:141:0x03c5, B:143:0x03cb, B:145:0x03d1, B:147:0x03dc, B:149:0x03e2, B:150:0x03eb, B:152:0x03f1, B:154:0x0404, B:155:0x0408, B:157:0x0410, B:160:0x0417, B:162:0x0420, B:164:0x0426, B:165:0x042f, B:167:0x0435, B:169:0x0448, B:170:0x044c, B:172:0x0454, B:175:0x045b, B:176:0x045e), top: B:182:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x038d A[Catch: all -> 0x0468, TryCatch #0 {all -> 0x0468, blocks: (B:34:0x0164, B:36:0x0173, B:39:0x017a, B:41:0x0194, B:43:0x019a, B:44:0x01a3, B:46:0x01a9, B:48:0x01bc, B:50:0x01c2, B:52:0x01ca, B:54:0x01d0, B:56:0x01ef, B:58:0x01f5, B:59:0x01fe, B:61:0x0204, B:63:0x0217, B:64:0x021b, B:66:0x0223, B:69:0x022a, B:71:0x0242, B:73:0x0248, B:74:0x0251, B:76:0x0257, B:78:0x026a, B:79:0x026e, B:81:0x0276, B:84:0x027d, B:86:0x0295, B:88:0x029b, B:89:0x02a4, B:91:0x02aa, B:93:0x02bd, B:94:0x02c1, B:96:0x02c9, B:99:0x02d0, B:101:0x02e8, B:103:0x02ee, B:104:0x02f7, B:106:0x02fd, B:108:0x0310, B:109:0x0314, B:111:0x031c, B:114:0x0323, B:116:0x033b, B:118:0x0341, B:119:0x034a, B:121:0x0350, B:123:0x0363, B:124:0x0367, B:126:0x036f, B:129:0x0376, B:131:0x038d, B:134:0x0394, B:136:0x03ab, B:139:0x03b2, B:141:0x03c5, B:143:0x03cb, B:145:0x03d1, B:147:0x03dc, B:149:0x03e2, B:150:0x03eb, B:152:0x03f1, B:154:0x0404, B:155:0x0408, B:157:0x0410, B:160:0x0417, B:162:0x0420, B:164:0x0426, B:165:0x042f, B:167:0x0435, B:169:0x0448, B:170:0x044c, B:172:0x0454, B:175:0x045b, B:176:0x045e), top: B:182:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0420 A[Catch: all -> 0x0468, TryCatch #0 {all -> 0x0468, blocks: (B:34:0x0164, B:36:0x0173, B:39:0x017a, B:41:0x0194, B:43:0x019a, B:44:0x01a3, B:46:0x01a9, B:48:0x01bc, B:50:0x01c2, B:52:0x01ca, B:54:0x01d0, B:56:0x01ef, B:58:0x01f5, B:59:0x01fe, B:61:0x0204, B:63:0x0217, B:64:0x021b, B:66:0x0223, B:69:0x022a, B:71:0x0242, B:73:0x0248, B:74:0x0251, B:76:0x0257, B:78:0x026a, B:79:0x026e, B:81:0x0276, B:84:0x027d, B:86:0x0295, B:88:0x029b, B:89:0x02a4, B:91:0x02aa, B:93:0x02bd, B:94:0x02c1, B:96:0x02c9, B:99:0x02d0, B:101:0x02e8, B:103:0x02ee, B:104:0x02f7, B:106:0x02fd, B:108:0x0310, B:109:0x0314, B:111:0x031c, B:114:0x0323, B:116:0x033b, B:118:0x0341, B:119:0x034a, B:121:0x0350, B:123:0x0363, B:124:0x0367, B:126:0x036f, B:129:0x0376, B:131:0x038d, B:134:0x0394, B:136:0x03ab, B:139:0x03b2, B:141:0x03c5, B:143:0x03cb, B:145:0x03d1, B:147:0x03dc, B:149:0x03e2, B:150:0x03eb, B:152:0x03f1, B:154:0x0404, B:155:0x0408, B:157:0x0410, B:160:0x0417, B:162:0x0420, B:164:0x0426, B:165:0x042f, B:167:0x0435, B:169:0x0448, B:170:0x044c, B:172:0x0454, B:175:0x045b, B:176:0x045e), top: B:182:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0242 A[Catch: all -> 0x0468, TryCatch #0 {all -> 0x0468, blocks: (B:34:0x0164, B:36:0x0173, B:39:0x017a, B:41:0x0194, B:43:0x019a, B:44:0x01a3, B:46:0x01a9, B:48:0x01bc, B:50:0x01c2, B:52:0x01ca, B:54:0x01d0, B:56:0x01ef, B:58:0x01f5, B:59:0x01fe, B:61:0x0204, B:63:0x0217, B:64:0x021b, B:66:0x0223, B:69:0x022a, B:71:0x0242, B:73:0x0248, B:74:0x0251, B:76:0x0257, B:78:0x026a, B:79:0x026e, B:81:0x0276, B:84:0x027d, B:86:0x0295, B:88:0x029b, B:89:0x02a4, B:91:0x02aa, B:93:0x02bd, B:94:0x02c1, B:96:0x02c9, B:99:0x02d0, B:101:0x02e8, B:103:0x02ee, B:104:0x02f7, B:106:0x02fd, B:108:0x0310, B:109:0x0314, B:111:0x031c, B:114:0x0323, B:116:0x033b, B:118:0x0341, B:119:0x034a, B:121:0x0350, B:123:0x0363, B:124:0x0367, B:126:0x036f, B:129:0x0376, B:131:0x038d, B:134:0x0394, B:136:0x03ab, B:139:0x03b2, B:141:0x03c5, B:143:0x03cb, B:145:0x03d1, B:147:0x03dc, B:149:0x03e2, B:150:0x03eb, B:152:0x03f1, B:154:0x0404, B:155:0x0408, B:157:0x0410, B:160:0x0417, B:162:0x0420, B:164:0x0426, B:165:0x042f, B:167:0x0435, B:169:0x0448, B:170:0x044c, B:172:0x0454, B:175:0x045b, B:176:0x045e), top: B:182:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0295 A[Catch: all -> 0x0468, TryCatch #0 {all -> 0x0468, blocks: (B:34:0x0164, B:36:0x0173, B:39:0x017a, B:41:0x0194, B:43:0x019a, B:44:0x01a3, B:46:0x01a9, B:48:0x01bc, B:50:0x01c2, B:52:0x01ca, B:54:0x01d0, B:56:0x01ef, B:58:0x01f5, B:59:0x01fe, B:61:0x0204, B:63:0x0217, B:64:0x021b, B:66:0x0223, B:69:0x022a, B:71:0x0242, B:73:0x0248, B:74:0x0251, B:76:0x0257, B:78:0x026a, B:79:0x026e, B:81:0x0276, B:84:0x027d, B:86:0x0295, B:88:0x029b, B:89:0x02a4, B:91:0x02aa, B:93:0x02bd, B:94:0x02c1, B:96:0x02c9, B:99:0x02d0, B:101:0x02e8, B:103:0x02ee, B:104:0x02f7, B:106:0x02fd, B:108:0x0310, B:109:0x0314, B:111:0x031c, B:114:0x0323, B:116:0x033b, B:118:0x0341, B:119:0x034a, B:121:0x0350, B:123:0x0363, B:124:0x0367, B:126:0x036f, B:129:0x0376, B:131:0x038d, B:134:0x0394, B:136:0x03ab, B:139:0x03b2, B:141:0x03c5, B:143:0x03cb, B:145:0x03d1, B:147:0x03dc, B:149:0x03e2, B:150:0x03eb, B:152:0x03f1, B:154:0x0404, B:155:0x0408, B:157:0x0410, B:160:0x0417, B:162:0x0420, B:164:0x0426, B:165:0x042f, B:167:0x0435, B:169:0x0448, B:170:0x044c, B:172:0x0454, B:175:0x045b, B:176:0x045e), top: B:182:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02cf  */
    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI() {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiSingleFeedCard.LJJJJZI():void");
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView
    public void setCoiStyle(String str) {
        this.z = str;
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView
    public void setCardClickEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.A = str;
    }

    public final void LJJLI(String str) {
        MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "poi_coi_feedback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", getPosition());
        jSONObject.put("type", str);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.poi90", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_PoiCoiSingleFeedCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LJJL(String str) {
        try {
            if (Double.parseDouble(str) > 0.0d) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
                String strC = O.C("评分", (String) listSplit$default.get(0), "点", (String) listSplit$default.get(1));
                Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                return strC;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.coi2.poi90", "gratscocon2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1667] */
    public PoiCoiSingleFeedCard(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2878, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.z = "single_feed";
        this.A = "poi_coi_double_card_click";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.B = (PoiCoiImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tui);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.C = (PoiCoiDynamicInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id._0fc_res_0x7f0aac3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.D = (PoiRepeatTextureBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.ss8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.E = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tuf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.G = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.tue);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.ilm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.I = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.imi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f11432J = (CoiFeedBackView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.K = "";
        this.L = new AObjectS142S0100000_2(this, 90);
        this.M = new Observer() { // from class: X.1667
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RelationPoiCommonItem data;
                List<AnonymousClass1668> feedbackInfo;
                List<AnonymousClass1668> feedbackInfo2;
                boolean z;
                JSONObject jSONObject = (JSONObject) obj;
                int iOptInt = jSONObject.optInt("position");
                String enterMethod = jSONObject.optString("type");
                if (iOptInt == this.a.getPosition() && this.a.f11432J.getVisibility() == 8 && (data = this.a.getData()) != null && (feedbackInfo = data.getFeedbackInfo()) != null && (!feedbackInfo.isEmpty())) {
                    PoiCoiSingleFeedCard poiCoiSingleFeedCard = this.a;
                    CoiFeedBackView coiFeedBackView = poiCoiSingleFeedCard.f11432J;
                    RelationPoiCommonItem data2 = poiCoiSingleFeedCard.getData();
                    if (data2 != null) {
                        feedbackInfo2 = data2.getFeedbackInfo();
                    } else {
                        feedbackInfo2 = null;
                    }
                    ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(poiCoiSingleFeedCard, 341);
                    coiFeedBackView.getClass();
                    if (feedbackInfo2 != null && !feedbackInfo2.isEmpty()) {
                        int i2 = 2;
                        float fLIZJ = (C840850Wrw.LIZJ() - UIUtils.dip2Px(coiFeedBackView.getContext(), 76.0f)) / 2;
                        List<CoiFeedBackCellView> list = coiFeedBackView.b;
                        if (list != null) {
                            int size = list.size();
                            int i3 = 0;
                            while (i3 < size) {
                                if (i3 < feedbackInfo2.size()) {
                                    AnonymousClass1668 cell = feedbackInfo2.get(i3);
                                    CoiFeedBackCellView coiFeedBackCellView = list.get(i3);
                                    coiFeedBackCellView.getClass();
                                    Intrinsics.checkNotNullParameter(cell, "cell");
                                    if (C041T.LIZ(cell.LIZIZ())) {
                                        DuxTextView duxTextView = coiFeedBackCellView.b;
                                        duxTextView.setText(cell.LIZIZ());
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            TextPaint paint = duxTextView.getPaint();
                                            Typeface typeface = duxTextView.getPaint().getTypeface();
                                            Typeface typeface2 = duxTextView.getPaint().getTypeface();
                                            if (typeface2 != null && typeface2.getStyle() == i2) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            paint.setTypeface(Typeface.create(typeface, LivePhotoEditExperiments.DEFAULT, z));
                                        }
                                    } else {
                                        coiFeedBackCellView.b.setText("");
                                    }
                                    if (C041T.LIZ(cell.LIZLLL())) {
                                        coiFeedBackCellView.a.setImageURI(cell.LIZLLL());
                                    } else {
                                        coiFeedBackCellView.a.setVisibility(8);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coiFeedBackCellView, new ACListenerS7S0101000_2(i3, aLambdaS926S0100000_42, 62));
                                    ViewGroup.LayoutParams layoutParams = coiFeedBackCellView.getLayoutParams();
                                    layoutParams.width = (int) fLIZJ;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coiFeedBackCellView, layoutParams);
                                } else {
                                    CoiFeedBackCellView coiFeedBackCellView2 = list.get(i3);
                                    coiFeedBackCellView2.setVisibility(4);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(coiFeedBackCellView2, new View.OnClickListener() { // from class: X.04hK
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            ViewEventTracker.onViewClick(view);
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view);
                                            } else {
                                                OperateMonitor.onClick(view, ViewOnClickListenerC1208304hK.class.getName());
                                                LIZ(this, view);
                                            }
                                        }

                                        public static void LIZ(ViewOnClickListenerC1208304hK viewOnClickListenerC1208304hK, View view) {
                                            String simpleName;
                                            viewOnClickListenerC1208304hK.getClass();
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(viewOnClickListenerC1208304hK.toString());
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
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.fee2.CoiFeedBackView$bindData$1$2$1", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_feedback_CoiFeedBackView$bindData$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                }
                                i3++;
                                i2 = 2;
                            }
                        }
                    } else {
                        coiFeedBackView.setVisibility(8);
                    }
                    poiCoiSingleFeedCard.f11432J.setVisibility(0);
                    PoiCoiSingleFeedCard poiCoiSingleFeedCard2 = this.a;
                    Intrinsics.checkNotNull(enterMethod);
                    poiCoiSingleFeedCard2.K = enterMethod;
                    PoiCoiSingleFeedCard poiCoiSingleFeedCard3 = this.a;
                    poiCoiSingleFeedCard3.getClass();
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    Map<String, String> mapBuilder = C166C.LIZIZ(poiCoiSingleFeedCard3.v, poiCoiSingleFeedCard3.w, enterMethod).builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("coi_dislike_panel_show", mapBuilder);
                    return;
                }
                if (iOptInt != this.a.getPosition() && this.a.f11432J.getVisibility() == 0) {
                    this.a.f11432J.setVisibility(8);
                }
            }
        };
    }
}
