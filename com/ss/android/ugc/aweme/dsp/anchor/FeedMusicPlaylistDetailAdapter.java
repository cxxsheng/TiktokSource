package com.ss.android.ugc.aweme.dsp.anchor;

import X.C1103804Dh;
import X.C1HGL;
import X.C2189041Af5;
import X.C2191731AjQ;
import X.C2193281Alv;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC2191751AjS;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS554S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Trace;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.BannerStruct;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailAdapter;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailItemType;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class FeedMusicPlaylistDetailAdapter extends BaseAdapter<MusicPlaylistWrapper> {
    public RecyclerView A;
    public final InterfaceC2191751AjS x;
    public int y = -1;
    public boolean z;

    public FeedMusicPlaylistDetailAdapter(InterfaceC2191751AjS interfaceC2191751AjS) {
        this.x = interfaceC2191751AjS;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.A = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.A = null;
    }

    public final void LLLLZLL(int i) {
        int i2 = this.y;
        this.y = i;
        if (i2 == i) {
            if (i != -1) {
                notifyItemChanged(i2);
            }
        } else {
            if (i2 != -1) {
                notifyItemChanged(i2);
            }
            int i3 = this.y;
            if (i3 == -1) {
                return;
            }
            notifyItemChanged(i3);
        }
    }

    public static final class FeedMusicPlaylistDetailHeadHolder extends RecyclerView.ViewHolder {
        public final RemoteImageView a;
        public final DmtTextView b;
        public final RelativeLayout c;
        public final ViewGroup d;
        public final LinearLayout e;
        public final DmtTextView f;
        public final ImageView g;
        public final RemoteImageView h;
        public final DmtTextView i;
        public final ImageView j;
        public final DmtTextView k;
        public final DmtTextView l;

        /* renamed from: m, reason: collision with root package name */
        public final ConstraintLayout f9572m;
        public final DmtTextView n;
        public final DmtTextView o;
        public final DmtTextView p;
        public InterfaceC2191751AjS q;
        public final LinearLayout r;
        public final CheckableImageView s;

        /* renamed from: t, reason: collision with root package name */
        public final TextView f9573t;
        public final FrameLayout u;
        public final RemoteImageView v;
        public boolean w;
        public boolean x;
        public boolean y;

        public final void j2(boolean z) {
            LinearLayout linearLayout;
            if (z && this.x) {
                LinearLayout linearLayout2 = this.r;
                if (linearLayout2 != null) {
                    linearLayout2.setEnabled(true);
                }
                LinearLayout linearLayout3 = this.r;
                if (linearLayout3 != null) {
                    linearLayout3.setAlpha(1.0f);
                    return;
                }
                return;
            }
            LinearLayout linearLayout4 = this.r;
            if (linearLayout4 != null) {
                linearLayout4.setEnabled(false);
            }
            if (this.x || (linearLayout = this.r) == null) {
                return;
            }
            linearLayout.setAlpha(0.34f);
        }

        public final void i2(long j) throws Resources.NotFoundException {
            int i = 8;
            this.n.setVisibility(8);
            DmtTextView dmtTextView = this.o;
            if (dmtTextView != null) {
                if (j != -1) {
                    i = 0;
                }
                dmtTextView.setVisibility(i);
            }
            DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 != null) {
                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f1156ee);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGL.LIZ(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView2.setText(str);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void k2(boolean r5) throws android.content.res.Resources.NotFoundException {
            /*
                r4 = this;
                boolean r0 = r4.w
                if (r0 == 0) goto L5
                return
            L5:
                if (r5 == 0) goto L48
                boolean r0 = r4.x
                if (r0 == 0) goto L48
                r1 = 2131248435(0x7f084533, float:1.8113431E38)
            Le:
                boolean r0 = r4.x
                r3 = 2131842824(0x7f115708, float:1.9318995E38)
                if (r0 == 0) goto L3e
                if (r5 != 0) goto L44
                r2 = 2131842824(0x7f115708, float:1.9318995E38)
            L1a:
                com.ss.android.ugc.aweme.music.ui.CheckableImageView r0 = r4.s
                r0.setImageResource(r1)
                android.widget.TextView r1 = r4.f9573t
                if (r2 != r3) goto L2f
                X.1AlC r0 = X.C2191821AjZ.LIZ()
                java.lang.String r0 = r0.LIZLLL()
            L2b:
                r1.setText(r0)
                return
            L2f:
                android.view.View r0 = r4.itemView
                android.content.Context r0 = r0.getContext()
                android.content.res.Resources r0 = r0.getResources()
                java.lang.String r0 = r0.getString(r2)
                goto L2b
            L3e:
                if (r5 != 0) goto L44
                r2 = 2131842793(0x7f1156e9, float:1.9318932E38)
                goto L1a
            L44:
                r2 = 2131842797(0x7f1156ed, float:1.931894E38)
                goto L1a
            L48:
                r1 = 2131248434(0x7f084532, float:1.811343E38)
                goto Le
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailAdapter.FeedMusicPlaylistDetailHeadHolder.k2(boolean):void");
        }

        public final void h2(final SongListInfo songListInfo) throws Resources.NotFoundException {
            String secUid;
            boolean z;
            String enterFrom;
            String enterMethod;
            String awemeMusicId;
            String groupId;
            String isShootGuide;
            String showSource;
            SongListPermission permission;
            j2(false);
            if (songListInfo != null) {
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null) {
                    secUid = ownerInfo.getSecUid();
                } else {
                    secUid = null;
                }
                if (!Intrinsics.areEqual(curSecUserId, secUid) && (permission = songListInfo.getPermission()) != null && permission.getCollectEnable()) {
                    z = true;
                } else {
                    z = false;
                }
                this.x = z;
                j2(true);
                if (this.y) {
                    this.y = false;
                    InterfaceC2191751AjS interfaceC2191751AjS = this.q;
                    String str = "";
                    if (interfaceC2191751AjS == null || (enterFrom = interfaceC2191751AjS.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    InterfaceC2191751AjS interfaceC2191751AjS2 = this.q;
                    if (interfaceC2191751AjS2 == null || (enterMethod = interfaceC2191751AjS2.getEnterMethod()) == null) {
                        enterMethod = "";
                    }
                    InterfaceC2191751AjS interfaceC2191751AjS3 = this.q;
                    if (interfaceC2191751AjS3 == null || (awemeMusicId = interfaceC2191751AjS3.getAwemeMusicId()) == null) {
                        awemeMusicId = "";
                    }
                    InterfaceC2191751AjS interfaceC2191751AjS4 = this.q;
                    if (interfaceC2191751AjS4 == null || (groupId = interfaceC2191751AjS4.getGroupId()) == null) {
                        groupId = "";
                    }
                    String id = songListInfo.getId();
                    if (id == null) {
                        id = "";
                    }
                    DirectToLunaType directToLunaType = DirectToLunaType.FAVORITE;
                    InterfaceC2191751AjS interfaceC2191751AjS5 = this.q;
                    if (interfaceC2191751AjS5 == null || (isShootGuide = interfaceC2191751AjS5.getIsShootGuide()) == null) {
                        isShootGuide = "0";
                    }
                    Integer numValueOf = Integer.valueOf(songListInfo.isCollected() ? 1 : 0);
                    InterfaceC2191751AjS interfaceC2191751AjS6 = this.q;
                    if (interfaceC2191751AjS6 != null && (showSource = interfaceC2191751AjS6.getShowSource()) != null) {
                        str = showSource;
                    }
                    MusicLoggerUtil.LJJJJJ(enterFrom, enterMethod, awemeMusicId, groupId, id, directToLunaType, isShootGuide, numValueOf, null, str, 256);
                }
                k2(songListInfo.isCollected());
                LinearLayout linearLayout = this.r;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailHeadHolder$bindCollect$1$1
                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view) {
                            if (songListInfo.isCollected()) {
                                FeedMusicPlaylistDetailAdapter.FeedMusicPlaylistDetailHeadHolder feedMusicPlaylistDetailHeadHolder = this;
                                ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(feedMusicPlaylistDetailHeadHolder, 341);
                                feedMusicPlaylistDetailHeadHolder.getClass();
                                DmtDialog.Builder builder = new DmtDialog.Builder(feedMusicPlaylistDetailHeadHolder.itemView.getContext());
                                builder.setMessage(R.string.__res_0x7f11606b);
                                builder.setPositiveButton(R.string.__res_0x7f116090, new ACListenerS554S0100000_30(aLambdaS877S0100000_46, 79));
                                builder.setNegativeButton(R.string.__res_0x7f11608f, new ACListenerS554S0100000_30(80));
                                builder.create().showDmtDialog();
                                return;
                            }
                            InterfaceC2191751AjS interfaceC2191751AjS7 = this.q;
                            if (interfaceC2191751AjS7 != null) {
                                interfaceC2191751AjS7.onCollectClick();
                            }
                            InterfaceC2191751AjS interfaceC2191751AjS8 = this.q;
                            if (interfaceC2191751AjS8 == null) {
                                return;
                            }
                            interfaceC2191751AjS8.onTouchAreaClick(DialogTouchArea.CollectBtn);
                        }
                    });
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedMusicPlaylistDetailHeadHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpo);
            this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp_);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w9_res_0x7f0abbb2);
            this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wc0);
            this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pog);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w__res_0x7f0abbb4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb2);
            this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pof);
            this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w8_res_0x7f0abbb1);
            this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb1);
            this.h = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpw);
            this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpx);
            this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpy);
            this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp5);
            this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpv);
            this.f9572m = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tps);
            this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w6_res_0x7f0abbaf);
            this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w7_res_0x7f0abbb0);
            this.p = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xa_res_0x7f0abbb7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.poe);
            this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ph__res_0x7f0a675c);
            this.s = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mzl);
            this.f9573t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1___res_0x7f0ab7c4);
            this.u = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpt);
            this.v = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_3_res_0x7f0a9221);
            this.y = true;
        }
    }

    public final int LLLLZIL(String str) {
        List<T> list = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        int i = 0;
        for (T t2 : list) {
            if (t2.getData() instanceof C2194581Ao1) {
                Object data = t2.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                if (Intrinsics.areEqual(str, ((C2194581Ao1) data).getId())) {
                    return i;
                }
            }
            i++;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        MusicPlaylistDetailItemType itemType;
        List<T> list = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        MusicPlaylistWrapper musicPlaylistWrapper = (MusicPlaylistWrapper) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (musicPlaylistWrapper != null && (itemType = musicPlaylistWrapper.getItemType()) != null) {
            return itemType.getValue();
        }
        return MusicPlaylistDetailItemType.ITEM_MUSIC.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == MusicPlaylistDetailItemType.ITEM_HEAD.getValue()) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2407, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new FeedMusicPlaylistDetailHeadHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == MusicPlaylistDetailItemType.ITEM_MUSIC.getValue()) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2409, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C2191731AjQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2409, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C2191731AjQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        MusicPlaylistWrapper musicPlaylistWrapper;
        Object data;
        C2194521Anv c2194521Anv;
        String str;
        String str2;
        String str3;
        MusicPlaylistHeadBeanWrapper musicPlaylistHeadBeanWrapper;
        boolean z;
        Object data2;
        SongListInfo songListInfo;
        String str4;
        String str5;
        PlaylistPicURLStruct picUrl;
        List<String> urlList;
        String title;
        UrlModel avatar;
        String nickname;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String enterFrom;
        SongListOwnerInfo ownerInfo;
        SongListOwnerInfo ownerInfo2;
        PlaylistPicURLStruct picUrl2;
        List<String> urlList2;
        boolean z2 = true;
        if (viewHolder instanceof FeedMusicPlaylistDetailHeadHolder) {
            final FeedMusicPlaylistDetailHeadHolder feedMusicPlaylistDetailHeadHolder = (FeedMusicPlaylistDetailHeadHolder) viewHolder;
            Object obj = this.mItems.get(i);
            if (obj instanceof MusicPlaylistHeadBeanWrapper) {
                musicPlaylistHeadBeanWrapper = (MusicPlaylistHeadBeanWrapper) obj;
            } else {
                musicPlaylistHeadBeanWrapper = null;
            }
            if (this.mItems.size() < 2) {
                z = true;
            } else {
                z = false;
            }
            final InterfaceC2191751AjS interfaceC2191751AjS = this.x;
            feedMusicPlaylistDetailHeadHolder.getClass();
            if (musicPlaylistHeadBeanWrapper != null) {
                data2 = musicPlaylistHeadBeanWrapper.getData();
            } else {
                data2 = null;
            }
            if (data2 instanceof SongListInfo) {
                feedMusicPlaylistDetailHeadHolder.q = interfaceC2191751AjS;
                Object data3 = musicPlaylistHeadBeanWrapper.getData();
                if (data3 instanceof SongListInfo) {
                    songListInfo = (SongListInfo) data3;
                } else {
                    songListInfo = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedMusicPlaylistDetailHeadHolder.a, new ACListenerS53S0100000_16(feedMusicPlaylistDetailHeadHolder, 54));
                if (songListInfo != null && (picUrl2 = songListInfo.getPicUrl()) != null && (urlList2 = picUrl2.getUrlList()) != null) {
                    str4 = (String) CollectionsKt___CollectionsKt.first((List) urlList2);
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4) && feedMusicPlaylistDetailHeadHolder.a.getTag() != null) {
                    feedMusicPlaylistDetailHeadHolder.a.setImageURI(str4);
                } else if (!Intrinsics.areEqual(feedMusicPlaylistDetailHeadHolder.a.getTag(), str4)) {
                    RemoteImageView remoteImageView = feedMusicPlaylistDetailHeadHolder.a;
                    if (songListInfo != null && (picUrl = songListInfo.getPicUrl()) != null && (urlList = picUrl.getUrlList()) != null) {
                        str5 = (String) CollectionsKt___CollectionsKt.first((List) urlList);
                    } else {
                        str5 = null;
                    }
                    FrescoHelper.bindImage(remoteImageView, str5);
                }
                feedMusicPlaylistDetailHeadHolder.a.setTag(str4);
                RemoteImageView remoteImageView2 = feedMusicPlaylistDetailHeadHolder.a;
                if (remoteImageView2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = remoteImageView2.getLayoutParams();
                    if (layoutParams3 != null) {
                        float f = 112;
                        layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams3);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedMusicPlaylistDetailHeadHolder.b, new ACListenerS53S0100000_16(feedMusicPlaylistDetailHeadHolder, 55));
                DmtTextView dmtTextView = feedMusicPlaylistDetailHeadHolder.b;
                if (songListInfo != null) {
                    title = songListInfo.getTitle();
                } else {
                    title = null;
                }
                dmtTextView.setText(title);
                feedMusicPlaylistDetailHeadHolder.b.setTextSize(2, 17.0f);
                RemoteImageView remoteImageView3 = feedMusicPlaylistDetailHeadHolder.h;
                if (songListInfo != null && (ownerInfo2 = songListInfo.getOwnerInfo()) != null) {
                    avatar = ownerInfo2.getAvatar();
                } else {
                    avatar = null;
                }
                FrescoHelper.LJIIJJI(avatar, remoteImageView3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedMusicPlaylistDetailHeadHolder.h, new DebounceOnClickListener() { // from class: X.1AjT
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        InterfaceC2191751AjS interfaceC2191751AjS2 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS2 != null) {
                            interfaceC2191751AjS2.onProfileClick();
                        }
                        InterfaceC2191751AjS interfaceC2191751AjS3 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS3 != null) {
                            interfaceC2191751AjS3.onTouchAreaClick(DialogTouchArea.Author);
                        }
                    }
                });
                DmtTextView dmtTextView2 = feedMusicPlaylistDetailHeadHolder.i;
                if (songListInfo != null && (ownerInfo = songListInfo.getOwnerInfo()) != null) {
                    nickname = ownerInfo.getNickname();
                } else {
                    nickname = null;
                }
                dmtTextView2.setText(nickname);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedMusicPlaylistDetailHeadHolder.i, new DebounceOnClickListener() { // from class: X.1AjU
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        InterfaceC2191751AjS interfaceC2191751AjS2 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS2 != null) {
                            interfaceC2191751AjS2.onProfileClick();
                        }
                        InterfaceC2191751AjS interfaceC2191751AjS3 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS3 != null) {
                            interfaceC2191751AjS3.onTouchAreaClick(DialogTouchArea.Author);
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedMusicPlaylistDetailHeadHolder.j, new DebounceOnClickListener() { // from class: X.1AjV
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        InterfaceC2191751AjS interfaceC2191751AjS2 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS2 != null) {
                            interfaceC2191751AjS2.onProfileClick();
                        }
                        InterfaceC2191751AjS interfaceC2191751AjS3 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS3 != null) {
                            interfaceC2191751AjS3.onTouchAreaClick(DialogTouchArea.Author);
                        }
                    }
                });
                BannerStruct bannerData = musicPlaylistHeadBeanWrapper.getBannerData();
                if (bannerData != null) {
                    LinearLayout linearLayout = feedMusicPlaylistDetailHeadHolder.e;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    FrameLayout frameLayout = feedMusicPlaylistDetailHeadHolder.u;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    final RemoteImageView remoteImageView4 = feedMusicPlaylistDetailHeadHolder.v;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setVisibility(0);
                        FrescoHelper.LJIIJJI(bannerData.getBannerUrl(), remoteImageView4);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(feedMusicPlaylistDetailHeadHolder.itemView.getContext().getString(R.string.__res_0x7f11604a));
                        sb.append(',');
                        sb.append(bannerData.getTitle());
                        remoteImageView4.setContentDescription(StringBuilderCache.release(sb));
                        InterfaceC2191751AjS interfaceC2191751AjS2 = feedMusicPlaylistDetailHeadHolder.q;
                        if (interfaceC2191751AjS2 == null || (enterFrom = interfaceC2191751AjS2.getEnterFrom()) == null) {
                            enterFrom = "";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                        eventMapBuilderNewBuilder.appendParam("click_page", "playlist_anchor");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_activity_banner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBannerShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(remoteImageView4.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1U
                            @Override // android.view.ViewTreeObserver.OnPreDrawListener
                            public final boolean onPreDraw() {
                                remoteImageView4.getLayoutParams().height = (int) (remoteImageView4.getWidth() * 0.25f);
                                remoteImageView4.requestLayout();
                                remoteImageView4.invalidate();
                                if (remoteImageView4.getViewTreeObserver().isAlive()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(remoteImageView4.getViewTreeObserver(), this);
                                }
                                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076970e1U.class.getName());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("predraw false ");
                                sb2.append(strCheckClassName);
                                Trace.beginSection(StringBuilderCache.release(sb2));
                                OnPreDrawLancet.cancelCount++;
                                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("predraw false ");
                                sb3.append(strCheckClassName);
                                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb3));
                                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                    OnPreDrawLancet.cancelCount = 0;
                                    int i2 = OnPreDrawLancet.reportCount;
                                    OnPreDrawLancet.reportCount = i2 + 1;
                                    if (i2 % ReportExperiment.MASK_REPORT == 0) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("OnPreDrawLancet ");
                                        sb4.append(strCheckClassName);
                                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb4));
                                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                    }
                                }
                                Trace.endSection();
                                return false;
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView4, new ACListenerS29S0200000_16(feedMusicPlaylistDetailHeadHolder, bannerData, 40));
                    }
                } else {
                    boolean zIsShowCreatePlaylistVideoEntrance = musicPlaylistHeadBeanWrapper.isShowCreatePlaylistVideoEntrance();
                    final String itemId = musicPlaylistHeadBeanWrapper.getItemId();
                    final String playlistId = musicPlaylistHeadBeanWrapper.getPlaylistId();
                    if (interfaceC2191751AjS != null && interfaceC2191751AjS.isCreatePlaylistEntranceShow(zIsShowCreatePlaylistVideoEntrance)) {
                        RemoteImageView remoteImageView5 = feedMusicPlaylistDetailHeadHolder.v;
                        if (remoteImageView5 != null) {
                            remoteImageView5.setVisibility(8);
                        }
                        FrameLayout frameLayout2 = feedMusicPlaylistDetailHeadHolder.u;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(0);
                        }
                        final LinearLayout linearLayout2 = feedMusicPlaylistDetailHeadHolder.e;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new View.OnClickListener() { // from class: X.0QTr
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC675200QTr.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC675200QTr viewOnClickListenerC675200QTr, View view) {
                                    String simpleName;
                                    interfaceC2191751AjS.onCreatePlaylistEntranceClick();
                                    DspHelper.LJIIJ().LJII(linearLayout2.getContext(), itemId, playlistId, interfaceC2191751AjS.getPublishShootGuide(), interfaceC2191751AjS.getFeedPlaylistAnchorReportData());
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append(",2,");
                                            sb2.append(viewOnClickListenerC675200QTr.toString());
                                            sb2.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb2.append(simpleName);
                                            sb2.append(',');
                                            sb2.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailHeadHolder$bindCreatePlayListEntrance$1$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailHeadHolder$bindCreatePlayListEntrance$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            feedMusicPlaylistDetailHeadHolder.f.setText(DspMusicSettings.LJIIJ().LJIIIZ().LIZIZ());
                        }
                    }
                }
                RelativeLayout relativeLayout = feedMusicPlaylistDetailHeadHolder.c;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                feedMusicPlaylistDetailHeadHolder.h2(songListInfo);
                if (songListInfo != null) {
                    feedMusicPlaylistDetailHeadHolder.p.setVisibility(0);
                    DmtTextView dmtTextView3 = feedMusicPlaylistDetailHeadHolder.p;
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116047);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str6 = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(songListInfo.getSongCount())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    dmtTextView3.setText(str6);
                    feedMusicPlaylistDetailHeadHolder.i2(songListInfo.getCollectedCount());
                }
                if (z) {
                    feedMusicPlaylistDetailHeadHolder.l.setVisibility(0);
                    feedMusicPlaylistDetailHeadHolder.k.setVisibility(8);
                    ConstraintLayout constraintLayout = feedMusicPlaylistDetailHeadHolder.f9572m;
                    if (constraintLayout != null) {
                        layoutParams2 = constraintLayout.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = -1;
                        }
                    } else {
                        layoutParams2 = null;
                    }
                    ConstraintLayout constraintLayout2 = feedMusicPlaylistDetailHeadHolder.f9572m;
                    if (constraintLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
                    }
                } else {
                    feedMusicPlaylistDetailHeadHolder.l.setVisibility(8);
                    feedMusicPlaylistDetailHeadHolder.k.setVisibility(0);
                    ConstraintLayout constraintLayout3 = feedMusicPlaylistDetailHeadHolder.f9572m;
                    if (constraintLayout3 != null) {
                        layoutParams = constraintLayout3.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = -2;
                        }
                    } else {
                        layoutParams = null;
                    }
                    ConstraintLayout constraintLayout4 = feedMusicPlaylistDetailHeadHolder.f9572m;
                    if (constraintLayout4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout4, layoutParams);
                    }
                }
                RemoteImageView remoteImageView6 = feedMusicPlaylistDetailHeadHolder.a;
                if (remoteImageView6 != null) {
                    Lazy lazy = DspLargeFontUtils.LIZ;
                    DspLargeFontUtils.LIZIZ(remoteImageView6, null);
                }
                CheckableImageView checkableImageView = feedMusicPlaylistDetailHeadHolder.s;
                if (checkableImageView != null) {
                    Lazy lazy2 = DspLargeFontUtils.LIZ;
                    DspLargeFontUtils.LIZIZ(checkableImageView, null);
                }
                ImageView imageView = feedMusicPlaylistDetailHeadHolder.j;
                if (imageView != null) {
                    Lazy lazy3 = DspLargeFontUtils.LIZ;
                    DspLargeFontUtils.LIZIZ(imageView, null);
                }
                ImageView imageView2 = feedMusicPlaylistDetailHeadHolder.g;
                if (imageView2 != null) {
                    Lazy lazy4 = DspLargeFontUtils.LIZ;
                    DspLargeFontUtils.LIZIZ(imageView2, null);
                }
                final ViewGroup mExpandContainer = feedMusicPlaylistDetailHeadHolder.d;
                Intrinsics.checkNotNullExpressionValue(mExpandContainer, "mExpandContainer");
                Object parent = mExpandContainer.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                final View view = (View) parent;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.045R
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int b = 30;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(mExpandContainer, rect);
                        int i2 = rect.left;
                        int i3 = this.b;
                        rect.left = i2 - i3;
                        rect.top -= i3;
                        rect.right += i3;
                        rect.bottom += i3;
                        view.setTouchDelegate(new TouchDelegate(rect, mExpandContainer));
                    }
                });
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C2191731AjQ)) {
            return;
        }
        final C2191731AjQ c2191731AjQ = (C2191731AjQ) viewHolder;
        Object obj2 = this.mItems.get(i);
        if (obj2 instanceof C2189041Af5) {
            musicPlaylistWrapper = (MusicPlaylistWrapper) obj2;
        } else {
            musicPlaylistWrapper = null;
        }
        InterfaceC2191751AjS interfaceC2191751AjS3 = this.x;
        int i2 = this.y;
        boolean z3 = this.z;
        c2191731AjQ.a.setAlpha(1.0f);
        c2191731AjQ.b.setAlpha(1.0f);
        ImageView imageView3 = c2191731AjQ.i;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        c2191731AjQ.k = null;
        c2191731AjQ.j = interfaceC2191751AjS3;
        if (musicPlaylistWrapper != null) {
            data = musicPlaylistWrapper.getData();
        } else {
            data = null;
        }
        if (!(data instanceof C2194521Anv)) {
            c2191731AjQ.j2();
            return;
        }
        Object data4 = musicPlaylistWrapper.getData();
        if (data4 instanceof C2194521Anv) {
            c2194521Anv = (C2194521Anv) data4;
        } else {
            c2194521Anv = null;
        }
        c2191731AjQ.k = c2194521Anv;
        if (c2194521Anv == null) {
            c2191731AjQ.j2();
        } else {
            CopyrightStatus copyrightStatus = c2194521Anv.LJIJ;
            if (copyrightStatus == null || !copyrightStatus.canPlay()) {
                z2 = false;
            }
            long duration = 0;
            if (z2) {
                if (C2193281Alv.LIZ(c2191731AjQ.k)) {
                    ImageView imageView4 = c2191731AjQ.i;
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                    c2191731AjQ.h2();
                    c2191731AjQ.k2(i, i2, z3);
                    DmtTextView dmtTextView4 = c2191731AjQ.d;
                    C2194521Anv c2194521Anv2 = c2191731AjQ.k;
                    if (c2194521Anv2 != null) {
                        str3 = c2194521Anv2.LJIIJJI;
                    } else {
                        str3 = null;
                    }
                    dmtTextView4.setText(str3);
                    c2191731AjQ.l2();
                    TextView textView = c2191731AjQ.f;
                    C2194521Anv c2194521Anv3 = c2191731AjQ.k;
                    if (c2194521Anv3 != null) {
                        duration = c2194521Anv3.getDuration();
                    }
                    textView.setText(C1103804Dh.LIZLLL(duration));
                    c2191731AjQ.i2(i, i2, z3);
                    DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.1AjW
                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view2) {
                            C2191731AjQ c2191731AjQ2 = c2191731AjQ;
                            InterfaceC2191751AjS interfaceC2191751AjS4 = c2191731AjQ2.j;
                            if (interfaceC2191751AjS4 != null) {
                                interfaceC2191751AjS4.onGuide2Luna(c2191731AjQ2.k);
                            }
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2191731AjQ.a, new ACListenerS29S0200000_16(debounceOnClickListener, c2191731AjQ, 36));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2191731AjQ.b, new ACListenerS29S0200000_16(debounceOnClickListener, c2191731AjQ, 37));
                } else {
                    c2191731AjQ.h2();
                    c2191731AjQ.k2(i, i2, z3);
                    DmtTextView dmtTextView5 = c2191731AjQ.d;
                    C2194521Anv c2194521Anv4 = c2191731AjQ.k;
                    if (c2194521Anv4 != null) {
                        str2 = c2194521Anv4.LJIIJJI;
                    } else {
                        str2 = null;
                    }
                    dmtTextView5.setText(str2);
                    c2191731AjQ.l2();
                    TextView textView2 = c2191731AjQ.f;
                    C2194521Anv c2194521Anv5 = c2191731AjQ.k;
                    if (c2194521Anv5 != null) {
                        duration = c2194521Anv5.getDuration();
                    }
                    textView2.setText(C1103804Dh.LIZLLL(duration));
                    c2191731AjQ.i2(i, i2, z3);
                    DebounceOnClickListener debounceOnClickListener2 = new DebounceOnClickListener() { // from class: X.1AjX
                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view2) {
                            C2191731AjQ c2191731AjQ2 = c2191731AjQ;
                            InterfaceC2191751AjS interfaceC2191751AjS4 = c2191731AjQ2.j;
                            if (interfaceC2191751AjS4 != null) {
                                interfaceC2191751AjS4.onGuide2Luna(c2191731AjQ2.k);
                            }
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2191731AjQ.a, new ACListenerS29S0200000_16(debounceOnClickListener2, c2191731AjQ, 38));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2191731AjQ.b, new ACListenerS29S0200000_16(debounceOnClickListener2, c2191731AjQ, 39));
                }
            } else if (C2193281Alv.LIZIZ(c2191731AjQ.k)) {
                ImageView imageView5 = c2191731AjQ.i;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                c2191731AjQ.a.setAlpha(0.34f);
                c2191731AjQ.b.setAlpha(0.34f);
                c2191731AjQ.h2();
                c2191731AjQ.k2(i, i2, z3);
                DmtTextView dmtTextView6 = c2191731AjQ.d;
                C2194521Anv c2194521Anv6 = c2191731AjQ.k;
                if (c2194521Anv6 != null) {
                    str = c2194521Anv6.LJIIJJI;
                } else {
                    str = null;
                }
                dmtTextView6.setText(str);
                c2191731AjQ.l2();
                TextView textView3 = c2191731AjQ.f;
                C2194521Anv c2194521Anv7 = c2191731AjQ.k;
                if (c2194521Anv7 != null) {
                    duration = c2194521Anv7.getDuration();
                }
                textView3.setText(C1103804Dh.LIZLLL(duration));
                c2191731AjQ.i2(i, i2, z3);
                DebounceOnClickListener debounceOnClickListener3 = new DebounceOnClickListener() { // from class: X.1AjY
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view2) {
                        C2191731AjQ c2191731AjQ2 = c2191731AjQ;
                        InterfaceC2191751AjS interfaceC2191751AjS4 = c2191731AjQ2.j;
                        if (interfaceC2191751AjS4 != null) {
                            interfaceC2191751AjS4.onGuide2Luna(c2191731AjQ2.k);
                        }
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2191731AjQ.a, new ACListenerS29S0200000_16(debounceOnClickListener3, c2191731AjQ, 42));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2191731AjQ.b, new ACListenerS29S0200000_16(debounceOnClickListener3, c2191731AjQ, 43));
            } else {
                c2191731AjQ.j2();
            }
        }
        RemoteImageView remoteImageView7 = c2191731AjQ.c;
        if (remoteImageView7 != null) {
            Lazy lazy5 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(remoteImageView7, null);
        }
        ImageView imageView6 = c2191731AjQ.h;
        if (imageView6 != null) {
            Lazy lazy6 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(imageView6, null);
        }
        ImageView imageView7 = c2191731AjQ.i;
        if (imageView7 != null) {
            Lazy lazy7 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(imageView7, null);
        }
        LottieAnimationView lottieAnimationView = c2191731AjQ.g;
        if (lottieAnimationView == null) {
            return;
        }
        Lazy lazy8 = DspLargeFontUtils.LIZ;
        DspLargeFontUtils.LIZIZ(lottieAnimationView, null);
    }
}
