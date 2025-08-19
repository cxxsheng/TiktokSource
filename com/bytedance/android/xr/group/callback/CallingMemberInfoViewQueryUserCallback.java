package com.bytedance.android.xr.group.callback;

import X.C1814110xCQ;
import X.C1824700xTV;
import X.C20956082t;
import X.InterfaceC1818620xJh;
import X.ViewOnClickListenerC1274804s3;
import android.app.Activity;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CallingMemberInfoViewQueryUserCallback implements InterfaceC1818620xJh {
    public final OvalClipImageView LIZ;
    public final OvalClipImageView LIZIZ;
    public final OvalClipImageView LIZJ;
    public final AppCompatTextView LIZLLL;
    public final ViewOnClickListenerC1274804s3 LJ;
    public boolean LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC1818620xJh
    public final void onFail(String str) {
    }

    @Override // X.InterfaceC1818620xJh
    public final void LIZ(C1824700xTV user) {
        String strLIZ;
        int i;
        int i2;
        String strLIZ2;
        int i3;
        Intrinsics.checkNotNullParameter(user, "user");
        Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
        IXrAppEnvApi iXrAppEnvApi = (IXrAppEnvApi) this.LJI.getValue();
        CallType.Call_TYPE_1V1.getValue();
        Class clsLJIIL = iXrAppEnvApi.LJIIL();
        if (activityLJ != null && Intrinsics.areEqual(activityLJ.getClass(), clsLJIIL)) {
            OvalClipImageView ovalClipImageView = this.LIZ;
            C20956082t c20956082tLIZ = user.LIZ();
            String strLIZ3 = null;
            if (c20956082tLIZ != null) {
                strLIZ = c20956082tLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            int i4 = 60;
            if (this.LJFF) {
                i = 60;
            } else {
                i = 100;
            }
            Integer numValueOf = Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(i)));
            if (this.LJFF) {
                i2 = 60;
            } else {
                i2 = 100;
            }
            ovalClipImageView.LJI(numValueOf, Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(i2))), strLIZ);
            OvalClipImageView ovalClipImageView2 = this.LIZIZ;
            C20956082t c20956082tLIZ2 = user.LIZ();
            if (c20956082tLIZ2 != null) {
                strLIZ2 = c20956082tLIZ2.LIZ();
            } else {
                strLIZ2 = null;
            }
            if (this.LJFF) {
                i3 = 60;
            } else {
                i3 = 100;
            }
            Integer numValueOf2 = Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(i3)));
            if (!this.LJFF) {
                i4 = 100;
            }
            ovalClipImageView2.LJI(numValueOf2, Integer.valueOf(C1814110xCQ.LIZJ(Integer.valueOf(i4))), strLIZ2);
            OvalClipImageView ovalClipImageView3 = this.LIZJ;
            C20956082t c20956082tLIZ3 = user.LIZ();
            if (c20956082tLIZ3 != null) {
                strLIZ3 = c20956082tLIZ3.LIZ();
            }
            ovalClipImageView3.LJI(Integer.valueOf(C1814110xCQ.LIZJ(32)), Integer.valueOf(C1814110xCQ.LIZJ(32)), strLIZ3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, this.LJ);
            this.LIZLLL.setText(user.LIZJ());
        }
    }

    public CallingMemberInfoViewQueryUserCallback(OvalClipImageView avatarSmall, OvalClipImageView avatarBig, OvalClipImageView avatarSmallChatRoom, AppCompatTextView tvUserName, ViewOnClickListenerC1274804s3 avatarSmallChatRoomClickListener) {
        Intrinsics.checkNotNullParameter(avatarSmall, "avatarSmall");
        Intrinsics.checkNotNullParameter(avatarBig, "avatarBig");
        Intrinsics.checkNotNullParameter(avatarSmallChatRoom, "avatarSmallChatRoom");
        Intrinsics.checkNotNullParameter(tvUserName, "tvUserName");
        Intrinsics.checkNotNullParameter(avatarSmallChatRoomClickListener, "avatarSmallChatRoomClickListener");
        this.LIZ = avatarSmall;
        this.LIZIZ = avatarBig;
        this.LIZJ = avatarSmallChatRoom;
        this.LIZLLL = tvUserName;
        this.LJ = avatarSmallChatRoomClickListener;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(148));
    }
}
