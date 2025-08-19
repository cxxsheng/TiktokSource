package com.bytedance.android.xr.impl.notification;

import X.C1818860xK5;
import X.C1824700xTV;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xr.impl.VoipServiceImp;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class MissFeedNotificationWidget extends MissCallNotificationWidget {
    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final String LJJIII() {
        return "co_play_back_push";
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIIZI() {
        this.C.setVisibility(4);
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final String LJJIIJ() {
        if (this.r.isGame()) {
            return "co_play_game_back_push";
        }
        return "co_play_back_push";
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIIZ() {
        if (XrtcHostServiceImpl.LJIJJLI().LIZIZ()) {
            super.LJJIIZ();
        } else {
            this.y.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget, X.AbstractC1820110xM6
    public final void LJIILLIIL() {
        long[] jArr = this.h;
        jArr[0] = 1;
        jArr[1] = this.r.getIntimacy();
        this.h[2] = this.r.getCallTime();
        this.h[3] = 1;
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIFFI() {
        XrRtcLogger.LIZ.LJI("MissFeed", "clickMissCallReply");
        LIZIZ(true);
        XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
        XrLiveHelper.ExitLiveScene exitLiveScene = XrLiveHelper.ExitLiveScene.MISS_CALL_GREEN_BTN;
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 48);
        xrLiveHelper.getClass();
        XrLiveHelper.LIZ(exitLiveScene, false, aLambdaS920S0100000_36, null);
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIJIIJI() {
        int i;
        this.F.setVisibility(8);
        this.G.setVisibility(0);
        AppCompatTextView appCompatTextView = this.G;
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        if (this.r.isGame()) {
            i = R.string.__res_0x7f11ba7c;
        } else {
            i = R.string.__res_0x7f11ba4d;
        }
        appCompatTextView.setText(contextSecurity.getString(i));
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIJ() {
        int i;
        String strRelease;
        int i2;
        long jCurrentTimeMillis = ((System.currentTimeMillis() - this.r.getCallTime()) / 1000) / 60;
        if (jCurrentTimeMillis < 1) {
            Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
            if (this.r.isGame()) {
                i2 = R.string.__res_0x7f11baf5;
            } else {
                i2 = R.string.__res_0x7f11baf3;
            }
            strRelease = contextSecurity.getString(i2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MissCallNotificationWidget.LJJIIJZLJL(jCurrentTimeMillis));
            Context contextSecurity2 = XQContext.INSTANCE.getContextSecurity();
            if (this.r.isGame()) {
                i = R.string.__res_0x7f11baf4;
            } else {
                i = R.string.__res_0x7f11baf2;
            }
            sb.append(contextSecurity2.getString(i));
            strRelease = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNull(strRelease);
        this.A.setText(strRelease);
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIJLIJ() {
        String strLIZIZ = XrHostInquireUtils.LIZIZ();
        if (this.r.getConversationShortId() != 0) {
            String strValueOf = String.valueOf(this.r.getConversationShortId());
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
            if (interfaceC1817040xH9LJ != null) {
                interfaceC1817040xH9LJ.LJIIIIZZ(currentActivity, 0, strValueOf, null, "co_play_back_push", strLIZIZ);
                return;
            }
            return;
        }
        InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
        String strValueOf2 = String.valueOf(this.r.getUid());
        InterfaceC1817040xH9 interfaceC1817040xH9LJ2 = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ2 == null) {
            return;
        }
        interfaceC1817040xH9LJ2.LJIIIIZZ(currentActivity2, 0, null, strValueOf2, "co_play_back_push", strLIZIZ);
    }

    @Override // com.bytedance.android.xr.impl.notification.MissCallNotificationWidget
    public final void LJJIJL(Bundle bundle) throws JSONException {
        LJJIJIL(bundle);
        ArrayList arrayList = new ArrayList();
        Long uid = this.r.getUid();
        Intrinsics.checkNotNull(uid);
        arrayList.add(new Pair(uid, this.p.LIZLLL()));
        VoipServiceImp voipServiceImp = C1818860xK5.LIZJ.LIZIZ;
        voipServiceImp.LJII(this.r.getRoomId(), new ALambdaS259S0300000_36((IVoipService) voipServiceImp, (IVoipService) this, (MissFeedNotificationWidget) arrayList, (ArrayList<Pair<Long, String>>) 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissFeedNotificationWidget(VoipMissCallInfo missCallInfo, String token, C1824700xTV user) {
        super(0, false, user, 0, token, missCallInfo);
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(missCallInfo, "missCallInfo");
    }
}
