package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.C0L4C;
import X.C1HGL;
import X.C2188921Aet;
import X.C2189021Af3;
import X.C2199431Avq;
import X.InterfaceC1334110kiE;
import X.InterfaceC2188931Aeu;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistVideoButtonStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailHeadHolder;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailHeadHolder extends RecyclerView.ViewHolder {
    public final RemoteImageView a;
    public final TextView b;
    public final TextView c;
    public final RelativeLayout d;
    public final ViewGroup e;
    public final DmtTextView f;
    public final ImageView g;
    public final TextView h;
    public final ImageView i;
    public final TextView j;
    public final View k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2188931Aeu f9612m;
    public final LinearLayout n;
    public final LinearLayout o;
    public final CheckableImageView p;
    public final DmtTextView q;
    public final C2189021Af3 r;
    public final C2188921Aet s;

    static {
        TiktokSkinHelper.isNightMode();
    }

    public final void k2(SongListInfo songListInfo) {
        int i;
        if (songListInfo.getTitleModified()) {
            i = R.color.__res_0x7f060198;
        } else {
            i = R.color.TextPrimary;
        }
        TextView textView = this.b;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this.s);
        this.b.setText(songListInfo.getTitle());
    }

    public final void i2(SongListInfo songListInfo) {
        String strValueOf;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this.s);
        if (!TextUtils.isEmpty(songListInfo.getDesc()) && (strValueOf = String.valueOf(songListInfo.getDesc())) != null) {
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = C2199431Avq.LIZ;
            C2199431Avq.LIZIZ(strValueOf, this.c, this.e, 2, this.f, this.g, this.d, null, new ALambdaS518S0200000_46(songListInfo, this, 77));
            return;
        }
        RelativeLayout relativeLayout2 = this.d;
        if (relativeLayout2 == null) {
            return;
        }
        relativeLayout2.setVisibility(8);
    }

    public final void o2(long j) {
        int i;
        TextView textView = this.j;
        if (j == -1) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        TextView textView2 = this.j;
        String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f1156ee);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{C1HGL.LIZ(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.1Af3] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.1Aet] */
    public MusicPlaylistDetailHeadHolder(View itemView) {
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
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb4);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w6_res_0x7f0abbaf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xf_res_0x7f0abbbc);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.poh);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w__res_0x7f0abbb6);
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pfd);
        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.prw);
        this.p = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mrz);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w2_res_0x7f0abbab);
        this.r = new DebounceOnClickListener() { // from class: X.1Af3
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                InterfaceC2188931Aeu interfaceC2188931Aeu = this.a.f9612m;
                if (interfaceC2188931Aeu != null) {
                    interfaceC2188931Aeu.onProfileClick();
                }
            }
        };
        this.s = new DebounceOnClickListener() { // from class: X.1Aet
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
                    com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailHeadHolder r0 = r3.a
                    X.1Aeu r0 = r0.f9612m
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
                throw new UnsupportedOperationException("Method not decompiled: X.C2188921Aet.doClick(android.view.View):void");
            }
        };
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
        GenericDraweeHierarchy hierarchy = this.a.getHierarchy();
        InterfaceC2188931Aeu interfaceC2188931Aeu = this.f9612m;
        if (interfaceC2188931Aeu != null && interfaceC2188931Aeu.useMiniLuna()) {
            if (data.getCategory() == 1) {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084550);
                hierarchy.setFailureImage(R.drawable.__res_0x7f084550);
            } else if (data.getCategory() == 7) {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f08454f);
                hierarchy.setFailureImage(R.drawable.__res_0x7f08454f);
            } else {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084508);
                hierarchy.setFailureImage(R.drawable.__res_0x7f084508);
            }
        } else {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084514);
            hierarchy.setFailureImage(R.drawable.__res_0x7f084514);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this.s);
        this.a.setTag(str);
    }

    public final void l2(final SongListInfo songListInfo, final boolean z) throws Resources.NotFoundException {
        if (songListInfo.isCollected()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this.j.getContext());
            builder.setMessage(R.string.__res_0x7f11606b);
            builder.setPositiveButton(R.string.__res_0x7f116090, new DialogInterface.OnClickListener() { // from class: X.1Af1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                    dialogInterface.dismiss();
                    this.a.m2(songListInfo, z);
                }
            });
            builder.setNegativeButton(R.string.__res_0x7f11608f, new DialogInterface.OnClickListener() { // from class: X.1Af6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.create().showDmtDialog();
            return;
        }
        m2(songListInfo, z);
    }

    public final void j2(final SongListInfo data, boolean z) {
        TextView textView;
        float f;
        int i;
        PlaylistVideoButtonStruct playlistVideoButton;
        Intrinsics.checkNotNullParameter(data, "data");
        LinearLayout linearLayout = this.o;
        if (linearLayout != null) {
            if (!z || data.getCategory() == 1 || data.getCategory() == 4 || ((playlistVideoButton = data.getPlaylistVideoButton()) != null && !playlistVideoButton.couldShow())) {
                i = 8;
            } else {
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 != null) {
            PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = C2199431Avq.LIZ;
            if (C2199431Avq.LIZ(data).length() > 0) {
                f = 0.34f;
            } else {
                f = 1.0f;
            }
            linearLayout2.setAlpha(f);
        }
        LinearLayout linearLayout3 = this.o;
        if (linearLayout3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id._2_n_res_0x7f0abdfb)) != null) {
            textView.setText(C0L4C.LIZ().getPublishingButtonText());
        }
        LinearLayout linearLayout4 = this.o;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new DebounceOnClickListener() { // from class: X.1Aer
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    Context context;
                    if (!AccountProxyService.userService().isLogin()) {
                        LinearLayout linearLayout5 = this.o;
                        if (linearLayout5 != null) {
                            context = linearLayout5.getContext();
                        } else {
                            context = null;
                        }
                        final MusicPlaylistDetailHeadHolder musicPlaylistDetailHeadHolder = this;
                        final SongListInfo songListInfo = data;
                        AccountProxyService.showLogin(context, "playlist_detail", "favourite_playlist", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Aex
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                InterfaceC2188931Aeu interfaceC2188931Aeu = musicPlaylistDetailHeadHolder.f9612m;
                                if (interfaceC2188931Aeu != null) {
                                    interfaceC2188931Aeu.SH(songListInfo);
                                }
                            }
                        });
                        return;
                    }
                    InterfaceC2188931Aeu interfaceC2188931Aeu = this.f9612m;
                    if (interfaceC2188931Aeu == null) {
                        return;
                    }
                    interfaceC2188931Aeu.SH(data);
                }
            });
        }
        LinearLayout linearLayout5 = this.o;
        if (linearLayout5 != null) {
            TimonTransmit.android_view_View_post(linearLayout5, new Runnable() { // from class: X.1Avk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activityLIZJ;
                    LinearLayout linearLayout6;
                    int i2;
                    LinearLayout linearLayout7 = this.a.o;
                    if (linearLayout7 != null && (activityLIZJ = C2189431Afi.LIZJ(linearLayout7)) != null) {
                        MusicPlaylistDetailHeadHolder musicPlaylistDetailHeadHolder = this.a;
                        musicPlaylistDetailHeadHolder.getClass();
                        Lazy lazy = MusicKVUtils.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("playlist_video_guide_shown_");
                        sb.append(AccountProxyService.userService().getCurSecUserId());
                        if (!((Boolean) MusicKVUtils.LIZLLL(StringBuilderCache.release(sb), Boolean.FALSE)).booleanValue() && (linearLayout6 = musicPlaylistDetailHeadHolder.o) != null && linearLayout6.getVisibility() == 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("playlist_video_guide_shown_");
                            sb2.append(AccountProxyService.userService().getCurSecUserId());
                            MusicKVUtils.LJI(Boolean.TRUE, StringBuilderCache.release(sb2));
                            Rect rect = new Rect();
                            LinearLayout linearLayout8 = musicPlaylistDetailHeadHolder.o;
                            if (linearLayout8 != null) {
                                linearLayout8.getGlobalVisibleRect(rect);
                            }
                            int screenWidth = DeviceUtils.getScreenWidth(activityLIZJ) / 2;
                            int i3 = (rect.left + rect.right) / 2;
                            if (i3 < screenWidth) {
                                i2 = i3 * 2;
                            } else {
                                i2 = ((screenWidth * 2) - i3) * 2;
                            }
                            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 276, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
                            DuxTextView duxTextView = new DuxTextView(activityLIZJ, null, 0);
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activityLIZJ, R.color.ConstTextInverse));
                            duxTextView.setTextSize(1, 13.0f);
                            duxTextView.setTextAlignment(5);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-2, -2));
                            duxTextView.setGravity(17);
                            duxTextView.setMaxWidth(iCoerceAtMost);
                            float f2 = 12;
                            duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            String publishingButtonGuide = C0L4C.LIZ().getPublishingButtonGuide();
                            if (publishingButtonGuide == null) {
                                PlaylistVideoPublishingSettingsStruct.Companion.getClass();
                                publishingButtonGuide = PlaylistVideoPublishingSettingsStruct.PUBLISHING_BUTTON_GUIDE;
                            }
                            duxTextView.setText(publishingButtonGuide);
                            DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZJ);
                            builder.setUseDefaultView(false);
                            builder.setView(duxTextView);
                            builder.setNeedArrow(true);
                            String publishingButtonGuide2 = C0L4C.LIZ().getPublishingButtonGuide();
                            if (publishingButtonGuide2 == null) {
                                PlaylistVideoPublishingSettingsStruct.Companion.getClass();
                                publishingButtonGuide2 = PlaylistVideoPublishingSettingsStruct.PUBLISHING_BUTTON_GUIDE;
                            }
                            builder.setBubbleText(publishingButtonGuide2);
                            builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                            builder.build().show(musicPlaylistDetailHeadHolder.o, 80, true);
                        }
                    }
                }
            });
        }
    }

    public final void m2(SongListInfo songListInfo, boolean z) throws Resources.NotFoundException {
        final int i;
        int i2;
        int i3;
        CheckableImageView checkableImageView = this.p;
        if (checkableImageView != null) {
            checkableImageView.LJI();
        }
        if (!songListInfo.isCollected()) {
            i = R.drawable.__res_0x7f084238;
        } else {
            i = R.drawable.__res_0x7f08456a;
        }
        Resources resources = this.itemView.getContext().getResources();
        if (!songListInfo.isCollected()) {
            i2 = R.string.__res_0x7f1156ed;
        } else {
            i2 = R.string.__res_0x7f1156e9;
        }
        final String string = resources.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CheckableImageView checkableImageView2 = this.p;
        if (checkableImageView2 != null) {
            checkableImageView2.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1Aev
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                    CheckableImageView checkableImageView3 = this.LIZ.p;
                    if (checkableImageView3 != null) {
                        checkableImageView3.setOnStateChangeListener(null);
                    }
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i4) {
                    if (i4 == 1) {
                        CheckableImageView checkableImageView3 = this.LIZ.p;
                        if (checkableImageView3 != null) {
                            checkableImageView3.setImageResource(i);
                        }
                        DmtTextView dmtTextView = this.LIZ.q;
                        if (dmtTextView != null) {
                            dmtTextView.setText(string);
                        }
                    }
                }
            });
        }
        long collectedCount = songListInfo.getCollectedCount();
        if (collectedCount != -1) {
            if (songListInfo.isCollected()) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            TextView textView = this.j;
            String string2 = this.itemView.getContext().getResources().getString(R.string.__res_0x7f1156ee);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{C1HGL.LIZ(collectedCount - i3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        this.o.setEnabled(false);
        InterfaceC2188931Aeu interfaceC2188931Aeu = this.f9612m;
        if (interfaceC2188931Aeu != null) {
            interfaceC2188931Aeu.u6(z);
        }
    }
}
