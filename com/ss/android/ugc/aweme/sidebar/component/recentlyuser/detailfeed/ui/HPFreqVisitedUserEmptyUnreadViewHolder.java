package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.ui;

import X.C10K4;
import X.C1404830mYI;
import X.C1672040tVH;
import X.C2227308hI;
import X.C923530a20;
import X.C926620a6z;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedFeedParam;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarEnableConfigSetting;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HPFreqVisitedUserEmptyUnreadViewHolder extends BaseFeedViewHolder {
    public final VideoViewHolderProducerParams h;
    public final SmartAvatarImageView i;
    public final DmtTextView j;
    public final DmtTextView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxImageView f12684m;
    public Aweme n;
    public final Map<String, Boolean> o;
    public final Lazy p;
    public final Lazy q;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 8000;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 6;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        Aweme aweme = this.n;
        if (aweme == null) {
            return new Aweme();
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.h.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
    }

    public final void LJIILIIL() {
        ((CountDownTimer) this.p.getValue()).cancel();
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
    }

    public final void LJIIZILJ() {
        int iHashCode = this.h.LIZ.getContext().hashCode();
        this.h.LJI.getClass();
        C1672040tVH c1672040tVH = new C1672040tVH(iHashCode, 0);
        C1404830mYI c1404830mYI = new C1404830mYI(this.h.LJI.LIZIZ(), false);
        this.h.LJI.getClass();
        C923530a20.LIZ(c1404830mYI, c1672040tVH);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    public final boolean LJIILJJIL(Aweme aweme) {
        HPFreqVisitedFeedParam hPFreqVisitedFeedParam;
        if (aweme == null) {
            return false;
        }
        String authorUid = aweme.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        if (authorUid.length() <= 0 || this.h.LIZLLL.feedDataContext().hasMore()) {
            return false;
        }
        String authorUid2 = aweme.getAuthorUid();
        FeedParam feedParamLJ = this.h.LJI.LJ();
        String lastUnreadUserId = null;
        if ((feedParamLJ instanceof HPFreqVisitedFeedParam) && (hPFreqVisitedFeedParam = (HPFreqVisitedFeedParam) feedParamLJ) != null) {
            lastUnreadUserId = hPFreqVisitedFeedParam.getLastUnreadUserId();
        }
        if (!Intrinsics.areEqual(authorUid2, lastUnreadUserId)) {
            return false;
        }
        return true;
    }

    public HPFreqVisitedUserEmptyUnreadViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        this.o = new LinkedHashMap();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 774));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 775));
        View view = params.LIZ;
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        if (smartAvatarImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS40S0100000_2(this, 3994));
        } else {
            smartAvatarImageView = null;
        }
        this.i = smartAvatarImageView;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._w_res_0x7f0a0691);
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 3995));
        } else {
            dmtTextView = null;
        }
        this.j = dmtTextView;
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.button);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_o_res_0x7f0a1307);
        this.f12684m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b8t);
        Intrinsics.checkNotNullExpressionValue(params.LIZ.getContext(), "getContext(...)");
        int screenHeight = (int) (UIUtils.getScreenHeight(r1) * 0.25f);
        ViewGroup.LayoutParams layoutParams = smartAvatarImageView != null ? smartAvatarImageView.getLayoutParams() : null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = screenHeight;
            if (smartAvatarImageView != null) {
                smartAvatarImageView.requestLayout();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        UrlModel avatarLarger;
        this.n = aweme;
        if (aweme != null) {
            User author = aweme.getAuthor();
            String nickname = null;
            if (author != null) {
                avatarLarger = author.getAvatarLarger();
            } else {
                avatarLarger = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarLarger));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
            lightenImageRequestBuilderLoad.resize(DuxUnitExtensionKt.dp2px(88), DuxUnitExtensionKt.dp2px(88));
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.callerId("HPFreqVisitedUserEmptyUnreadViewHolder");
            lightenImageRequestBuilderLoad.into(this.i);
            lightenImageRequestBuilderLoad.display();
            DmtTextView dmtTextView = this.j;
            if (dmtTextView != null) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    nickname = author2.getNickname();
                }
                dmtTextView.setText(nickname);
            }
            if (LJIILJJIL(aweme)) {
                DuxImageView duxImageView = this.f12684m;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                }
                DmtTextView dmtTextView2 = this.l;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView3 = this.k;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.h.LIZ.getContext().getString(R.string.__res_0x7f113956, 3));
            }
            DmtTextView dmtTextView4 = this.l;
            if (dmtTextView4 != null) {
                dmtTextView4.setText("上下滑动查看视频");
            }
            DuxImageView duxImageView2 = this.f12684m;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(0);
            }
            DmtTextView dmtTextView5 = this.l;
            if (dmtTextView5 == null) {
                return;
            }
            dmtTextView5.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String aid;
        String aid2;
        String aid3;
        LJIILIIL();
        C926620a6z c926620a6z = HomeSideBarEnableConfigSetting.LIZ;
        if (((C926620a6z) HomeSideBarEnableConfigSetting.LIZIZ.getValue()).LIZ()) {
            Aweme aweme = this.n;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(aid)) {
                Map<String, Boolean> map = this.o;
                Aweme aweme2 = this.n;
                String str = "";
                if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = "";
                }
                Object obj = ((LinkedHashMap) map).get(aid2);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(obj, bool) && !LJIILJJIL(this.n)) {
                    DmtTextView dmtTextView = this.k;
                    if (dmtTextView != null) {
                        dmtTextView.setText(this.h.LIZ.getContext().getString(R.string.__res_0x7f113956, 3));
                    }
                    Map<String, Boolean> map2 = this.o;
                    Aweme aweme3 = this.n;
                    if (aweme3 != null && (aid3 = aweme3.getAid()) != null) {
                        str = aid3;
                    }
                    map2.put(str, bool);
                    DmtTextView dmtTextView2 = this.k;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    ThreadUtils.runOnUiThread((Runnable) this.q.getValue());
                }
            }
        }
    }
}
