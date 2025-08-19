package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import X.C1280360jJX;
import X.C1HGI;
import X.C20694915rk;
import X.C20695015rl;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class MusicQrCodeChannel extends QrCodeWrapperChannel {
    public final Music b;
    public final SharePackage c;

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        String strRelease;
        int userCount;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        C20694915rk c20694915rk = new C20694915rk();
        c20694915rk.LIZ(3, this.b.getMid(), "single_song");
        Music music = this.b;
        Intrinsics.checkNotNullParameter(music, "<this>");
        if (!music.isOriginalSound()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(music.getMusicName());
            sb.append('-');
            sb.append(music.getAuthorName());
            strRelease = StringBuilderCache.release(sb);
        } else {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.mus71", "hamutitedi1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (JSONObjectProtectorUtils.getInt(new JSONObject(music.getExtra()), "has_edited") == 1) {
                strRelease = music.getMusicName();
                if (strRelease == null) {
                    strRelease = "";
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(music.getOwnerNickName());
                sb2.append("创作的原声");
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        Music music2 = this.b;
        if (music2 == null) {
            userCount = 0;
        } else {
            userCount = music2.getUserCount();
        }
        long j = userCount;
        if (!TextUtils.isEmpty(strRelease) && strRelease.startsWith("@")) {
            strRelease = strRelease.substring(1);
        }
        C20695015rl c20695015rl = c20694915rk.LIZ;
        c20695015rl.LIZJ = strRelease;
        c20695015rl.LIZLLL = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1160da, C1HGI.LIZIZ(j));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonQrShareDialog(C1280360jJX.LIZIZ(context), c20694915rk.LIZ, 7, this.a.key(), this.c));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicQrCodeChannel(InterfaceC1094210eTI channel, Music music, SharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = music;
        this.c = sharePackage;
    }
}
