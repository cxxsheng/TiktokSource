package com.ss.android.ugc.aweme.dsp.playlist.detail.preview;

import X.C2188601AeN;
import X.C2199431Avq;
import X.InterfaceC2188611AeO;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailPreviewHeadHolder extends RecyclerView.ViewHolder {
    public final RemoteImageView a;
    public final TextView b;
    public final TextView c;
    public final RelativeLayout d;
    public final ViewGroup e;
    public final DmtTextView f;
    public final ImageView g;
    public final TextView h;
    public final TextView i;
    public final View j;
    public final TextView k;
    public InterfaceC2188611AeO l;

    /* renamed from: m, reason: collision with root package name */
    public final C2188601AeN f9618m;

    public final void j2(SongListInfo songListInfo) {
        int i;
        if (songListInfo.getTitleModified()) {
            i = R.color.__res_0x7f060198;
        } else {
            i = R.color.TextPrimary;
        }
        TextView textView = this.b;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this.f9618m);
        this.b.setText(songListInfo.getTitle());
    }

    public final void h2(SongListInfo data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        List<String> urlList = data.getPicUrl().getUrlList();
        String str2 = null;
        if (urlList != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.isEmpty(str) && this.a.getTag() != null) {
            this.a.setImageURI(str);
        } else if (!Intrinsics.areEqual(this.a.getTag(), str)) {
            RemoteImageView remoteImageView = this.a;
            List<String> urlList2 = data.getPicUrl().getUrlList();
            if (urlList2 != null) {
                str2 = (String) CollectionsKt___CollectionsKt.first((List) urlList2);
            }
            FrescoHelper.bindImage(remoteImageView, str2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this.f9618m);
        this.a.setTag(str);
    }

    public final void i2(SongListInfo songListInfo) {
        String strValueOf;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this.f9618m);
        if (!TextUtils.isEmpty(songListInfo.getDesc()) && (strValueOf = String.valueOf(songListInfo.getDesc())) != null) {
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = C2199431Avq.LIZ;
            C2199431Avq.LIZIZ(strValueOf, this.c, this.e, 2, this.f, this.g, this.d, null, new ALambdaS518S0200000_46(songListInfo, this, 81));
            return;
        }
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 == null) {
            return;
        }
        relativeLayout2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.1AeN] */
    public MusicPlaylistDetailPreviewHeadHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbz);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xe_res_0x7f0abbbb);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w9_res_0x7f0abbb2);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wc0);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pog);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w__res_0x7f0abbb4);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb2);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w__res_0x7f0abbb5);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w6_res_0x7f0abbaf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xf_res_0x7f0abbbc);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.poi);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w__res_0x7f0abbb6);
        this.f9618m = new DebounceOnClickListener() { // from class: X.1AeN
            /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void doClick(android.view.View r4) {
                /*
                    r3 = this;
                    if (r4 == 0) goto L39
                    int r0 = r4.getId()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                    if (r2 == 0) goto L39
                    int r1 = r2.intValue()
                    r0 = 2131409842(0x7f0abbb2, float:1.8440803E38)
                    if (r1 != r0) goto L21
                    java.lang.String r1 = "introduction"
                L17:
                    com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewHeadHolder r0 = r3.a
                    X.1AeO r0 = r0.l
                    if (r0 == 0) goto L20
                    r0.o1(r1)
                L20:
                    return
                L21:
                    int r1 = r2.intValue()
                    r0 = 2131409851(0x7f0abbbb, float:1.8440822E38)
                    if (r1 != r0) goto L2d
                    java.lang.String r1 = "title"
                    goto L17
                L2d:
                    int r1 = r2.intValue()
                    r0 = 2131384776(0x7f0a59c8, float:1.8389963E38)
                    if (r1 != r0) goto L39
                    java.lang.String r1 = "cover"
                    goto L17
                L39:
                    java.lang.String r1 = ""
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2188601AeN.doClick(android.view.View):void");
            }
        };
    }
}
