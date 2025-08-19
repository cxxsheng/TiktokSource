package com.bytedance.android.livesdk.microom.enhance;

import X.AnonymousClass0282;
import X.C1621630sBy;
import X.C1688106cW;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MicRoomAnchorFollowEnhance {
    public View LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public TextView LJFF;
    public ImageView LJI;
    public ImageView LJII;
    public View LJIIIIZZ;
    public Disposable LJIIIZ;
    public CompositeDisposable LJIIJ;
    public User LJIIJJI;
    public String LJIIL;
    public Room LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;

    public static int LIZ(int i, int i2) {
        return (((int) (255 * (i / 100.0f))) << 24) | (i2 & ViewCompat.MEASURED_SIZE_MASK);
    }

    public final void LIZLLL() {
        String str;
        String str2 = this.LJIIL;
        if (str2 != null && str2.length() > 0) {
            if (this.LJIILJJIL) {
                str = "anchor";
            } else {
                str = "audience";
            }
            String strLIZ = AnonymousClass0282.LIZ(this.LJIIL, "user_identity", str);
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                ActivityUtil.LIZ.getClass();
                iBaseLiveActionHandler.handle(ActivityUtil.LIZLLL(), strLIZ);
            }
        }
    }

    public final void LJ() {
        GradientDrawable gradientDrawable;
        View view = this.LIZIZ;
        Drawable background = null;
        if (view != null) {
            background = view.getBackground();
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061fd3);
            gradientDrawable.setColors(new int[]{iLJ, iLJ});
        }
    }

    public final void LIZIZ(String str) {
        String str2;
        Boolean boolValueOf;
        String str3;
        String str4;
        long j;
        OfficialChannelInfo officialChannelInfo;
        User user;
        String idStr;
        OfficialChannelInfo officialChannelInfo2;
        OfficialChannelInfo officialChannelInfo3;
        Room room = this.LJIILIIL;
        String str5 = "";
        if (room == null || (officialChannelInfo3 = room.officialChannelInfo) == null || (str2 = officialChannelInfo3.channelName) == null) {
            str2 = "";
        }
        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMiddlewareMicRoomService != null) {
            boolValueOf = Boolean.valueOf(iMiddlewareMicRoomService.isMicRoom(this.LJIILIIL));
        } else {
            boolValueOf = null;
        }
        String str6 = "0";
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        if (this.LJIILJJIL) {
            str4 = "anchor";
        } else {
            str4 = "audience";
        }
        String str7 = this.LJIILL;
        if (str7 != null) {
            str5 = str7;
        }
        Room room2 = this.LJIILIIL;
        if (room2 != null && (officialChannelInfo2 = room2.officialChannelInfo) != null) {
            j = officialChannelInfo2.backupRoomId;
        } else {
            j = 0;
        }
        if (room2 != null && (officialChannelInfo = room2.officialChannelInfo) != null && (user = officialChannelInfo.channelUser) != null && (idStr = user.getIdStr()) != null) {
            str6 = idStr;
        }
        C1688106cW.LIZIZ(str, "carousel_room", j, str6, str5, str3, str4, str2, 0L, null, CameraPositionConfigMaxFrameSize.DEFAULT);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.live.base.model.user.User r7, final boolean r8) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto Lc5
            java.lang.String r1 = r7.getIdString()
            com.bytedance.android.live.base.model.user.User r0 = r6.LJIIJJI
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.getIdString()
        Lf:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lc5
            r3 = 2131863104(0x7f11a640, float:1.9360128E38)
        L18:
            r0 = 2131107244(0x7f061dac, float:1.7827062E38)
            int r1 = X.C1621630sBy.LJ(r0)
            android.widget.TextView r0 = r6.LJFF
            if (r0 == 0) goto L26
            r0.setTextColor(r1)
        L26:
            android.view.View r0 = r6.LJIIIIZZ
            X.C1687906cU.LIZ(r0, r1)
            android.widget.ImageView r1 = r6.LJI
            if (r1 == 0) goto L34
            r0 = 128(0x80, float:1.794E-43)
            r1.setImageAlpha(r0)
        L34:
            android.widget.ImageView r2 = r6.LJI
            if (r7 == 0) goto L3e
            com.bytedance.android.live.base.model.ImageModel r1 = r7.getAvatarThumb()
            if (r1 != 0) goto L46
        L3e:
            com.bytedance.android.live.base.model.user.User r0 = r6.LJIIJJI
            if (r0 == 0) goto Lc0
            com.bytedance.android.live.base.model.ImageModel r1 = r0.getAvatarThumb()
        L46:
            r0 = 2131257665(0x7f086941, float:1.8132152E38)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIJJLI(r2, r1, r0)
            android.view.View r2 = r6.LJIIIIZZ
            if (r7 == 0) goto Lb7
            java.lang.String r0 = r7.getRealNickName()
            if (r0 == 0) goto Lb7
            r4 = r0
        L57:
            boolean r0 = r2 instanceof android.widget.TextView
            java.lang.String r1 = ""
            if (r0 == 0) goto Laa
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r4 != 0) goto L62
            r4 = r1
        L62:
            r2.setText(r4)
        L65:
            r5 = 8
            r4 = 0
            if (r8 == 0) goto L9b
            android.widget.TextView r0 = r6.LJFF
            if (r0 == 0) goto L71
            r0.setVisibility(r4)
        L71:
            android.widget.TextView r2 = r6.LJFF
            if (r2 == 0) goto L87
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 60
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r4] = r0
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r3, r1)
            r2.setText(r0)
        L87:
            android.view.View r0 = r6.LJ
            if (r0 == 0) goto L8e
            r0.setVisibility(r5)
        L8e:
            android.view.View r1 = r6.LIZIZ
            if (r1 == 0) goto L9a
            X.06cS r0 = new X.06cS
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L9a:
            return
        L9b:
            android.widget.TextView r0 = r6.LJFF
            if (r0 == 0) goto La2
            r0.setVisibility(r5)
        La2:
            android.view.View r0 = r6.LJ
            if (r0 == 0) goto L8e
            r0.setVisibility(r4)
            goto L8e
        Laa:
            boolean r0 = r2 instanceof com.bytedance.android.livesdk.common.MarqueeTextView
            if (r0 == 0) goto L65
            com.bytedance.android.livesdk.common.MarqueeTextView r2 = (com.bytedance.android.livesdk.common.MarqueeTextView) r2
            if (r4 != 0) goto Lb3
            r4 = r1
        Lb3:
            r2.setTextWithFading(r4)
            goto L65
        Lb7:
            com.bytedance.android.live.base.model.user.User r0 = r6.LJIIJJI
            if (r0 == 0) goto L57
            java.lang.String r4 = r0.getRealNickName()
            goto L57
        Lc0:
            r1 = r4
            goto L46
        Lc2:
            r0 = r4
            goto Lf
        Lc5:
            r3 = 2131863105(0x7f11a641, float:1.936013E38)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance.LJFF(com.bytedance.android.live.base.model.user.User, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r6, X.C1687506cQ r7, io.reactivex.disposables.CompositeDisposable r8, X.C06WB r9, java.lang.String r10, com.bytedance.android.livesdkapi.depend.model.live.Room r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance.LIZJ(android.view.View, X.06cQ, io.reactivex.disposables.CompositeDisposable, X.06WB, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room, boolean):void");
    }
}
