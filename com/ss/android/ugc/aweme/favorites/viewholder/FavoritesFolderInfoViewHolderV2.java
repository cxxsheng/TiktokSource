package com.ss.android.ugc.aweme.favorites.viewholder;

import X.AbstractC1023460cdB;
import X.C0MC6;
import X.C0XH9;
import X.C10G5;
import X.C10HS;
import X.C19270310Kk;
import X.C1HGI;
import X.C2191008bR;
import X.C2227308hI;
import X.InterfaceC19259010Gb;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class FavoritesFolderInfoViewHolderV2 extends RecyclerView.ViewHolder implements C0XH9<Aweme>, InterfaceC19259010Gb {
    public final View a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;
    public final Context h;
    public FavoritesFolderInfo i;
    public final BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> j;
    public final C10G5 k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9763m;
    public final TextView n;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        l2();
    }

    public final void l2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nax);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nay);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, null);
    }

    @Override // X.InterfaceC19259010Gb
    public final void LIZ(boolean z) {
        ImageView imageView;
        if (z && (imageView = this.d) != null) {
            imageView.setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoritesFolderInfoViewHolderV2(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ezy);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_0_res_0x7f0ab7b8);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_x_res_0x7f0ab7b5);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.llq);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mzg);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_w_res_0x7f0ab7b4);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jez);
        this.h = itemView.getContext();
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter = new BaseListPresenter<>();
        this.j = baseListPresenter;
        C10G5 c10g5 = new C10G5();
        this.k = c10g5;
        this.l = -1;
        baseListPresenter.LJJ(this);
        baseListPresenter.bindModel(c10g5);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zcn);
    }

    public final boolean h2(FavoritesFolderInfo favoritesFolderInfo) {
        Integer followStatus;
        if (this.f9763m || favoritesFolderInfo == null) {
            return false;
        }
        if ((favoritesFolderInfo.getStates() != 0 && favoritesFolderInfo.getStates() != 1 && favoritesFolderInfo.getStates() != 2) || favoritesFolderInfo.getFollowStatus() == null || Intrinsics.areEqual(favoritesFolderInfo.isNormalStatus(), Boolean.TRUE)) {
            return false;
        }
        Integer followStatus2 = favoritesFolderInfo.getFollowStatus();
        if ((followStatus2 == null || followStatus2.intValue() != 1) && ((followStatus = favoritesFolderInfo.getFollowStatus()) == null || followStatus.intValue() != 2)) {
            return false;
        }
        return true;
    }

    public static void o2(FavoritesFolderInfo favoritesFolderInfo, String str) {
        String str2;
        Long id;
        String name;
        Integer followStatus;
        if (favoritesFolderInfo != null && (followStatus = favoritesFolderInfo.getFollowStatus()) != null && followStatus.intValue() == 1) {
            str2 = "follow_favorite_folder";
        } else {
            str2 = "cancel_follow_favorite_folder";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Long lValueOf = null;
        if (favoritesFolderInfo != null) {
            id = favoritesFolderInfo.getId();
        } else {
            id = null;
        }
        eventMapBuilder.appendParam("folder_id", id);
        if (favoritesFolderInfo != null) {
            name = favoritesFolderInfo.getName();
        } else {
            name = null;
        }
        eventMapBuilder.appendParam("folder_name", name);
        if (favoritesFolderInfo != null) {
            lValueOf = Long.valueOf(favoritesFolderInfo.getUserId());
        }
        eventMapBuilder.appendParam("to_user_id", lValueOf);
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", "favorite_folder_show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2", "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2", "setFollowedBtnMobEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;)V", "0");
    }

    public final void j2(int i, String str) {
        String str2;
        if (this.f9763m) {
            str2 = "personal_homepage";
        } else {
            str2 = "others_homepage";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str2);
        eventMapBuilder.appendParam("tab_name", "mine");
        eventMapBuilder.appendParam("if_hint", "0");
        eventMapBuilder.appendParam("index", String.valueOf(i));
        eventMapBuilder.appendParam("folder_id", str);
        FavoritesFolderInfo favoritesFolderInfo = this.i;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        eventMapBuilder.appendParam("folder_name", favoritesFolderInfo.getName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_collection_item_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2", "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2", "mobItemShow", "(ILjava/lang/String;)V", "0");
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult() list size: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aweme);
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nax);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, aweme2);
            Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nay);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, aweme3);
            Aweme aweme4 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.naz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            p2((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, aweme4);
        }
    }

    public final void p2(SmartImageView smartImageView, Aweme aweme) {
        long diggCount;
        String desc;
        AwemeStatistics statistics;
        UrlModel cover = null;
        if (aweme != null && aweme.getStatistics() != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        String strLIZ = C1HGI.LIZ(diggCount);
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) {
            Intrinsics.checkNotNull(strLIZ);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(strLIZ, "null cannot be cast to non-null type kotlin.String");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频，");
        if (aweme == null || (desc = aweme.getDesc()) == null) {
            desc = "";
        }
        sb.append(desc);
        sb.append(", 点赞数");
        sb.append(strLIZ);
        smartImageView.setContentDescription(StringBuilderCache.release(sb));
        FavoritesFolderInfo favoritesFolderInfo = this.i;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        m2(smartImageView, aweme, favoritesFolderInfo, this.l);
        if (aweme == null) {
            smartImageView.setActualImageResource(android.R.color.transparent);
            return;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            cover = video.getCover();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.placeholder(R.color.BGInput);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public void k2(FavoritesFolderInfo info, int i) {
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        Drawable drawableLIZ;
        int dp;
        String str;
        Intrinsics.checkNotNullParameter(info, "info");
        this.i = info;
        this.k.i = info.getId();
        this.k.LJIIJJI();
        C10G5 c10g5 = this.k;
        int i3 = 8;
        c10g5.h = 8;
        c10g5.a.setValue(ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY);
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(info.getName());
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            if (!h2(info)) {
                str = String.format("视频%d", Arrays.copyOf(new Object[]{Integer.valueOf(info.getVideosCount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(info.getVideosCount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            textView3.setText(str);
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1HGI.LIZIZ(info.getVideosCount()));
            sb.append("个作品");
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            spannableStringBuilder.append((CharSequence) " · ");
            if (!info.isPrivate()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1HGI.LIZIZ(info.getFollowedCount()));
                sb2.append("人关注");
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            } else {
                spannableStringBuilder.append((CharSequence) ResUtilKt.getString(R.string.__res_0x7f116dd6));
                Context context = this.h;
                if (context != null && (drawableLIZ = C19270310Kk.LIZIZ.LJIILJJIL().LIZ(context)) != null) {
                    if (ProfileCollectLargeFontModeExp.LIZ()) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        dp = ProfileLargeFontModeUtil.LJIIZILJ(12);
                    } else {
                        dp = DimensUtilKt.getDp(12);
                    }
                    drawableLIZ.setBounds(0, 0, dp, dp);
                    C2191008bR c2191008bR = new C2191008bR(drawableLIZ, 1);
                    c2191008bR.a = DimensUtilKt.getDp(2);
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(c2191008bR, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
                }
            }
            textView4.setText(spannableStringBuilder);
        }
        l2();
        this.j.sendRequest(1);
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            TextView textView5 = this.b;
            if (textView5 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView5.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            }
            TextView textView6 = this.f;
            if (textView6 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView6.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
            }
            TextView textView7 = this.g;
            if (textView7 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView7.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
            }
        }
        this.l = i;
        View view = this.itemView;
        FavoritesFolderInfo favoritesFolderInfo = this.i;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        m2(view, null, favoritesFolderInfo, this.l);
        if (TiktokSkinHelper.isNightMode()) {
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.setColorFilter(-1);
            }
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                imageView3.setAlpha(0.5f);
            }
        } else {
            ImageView imageView4 = this.e;
            if (imageView4 != null) {
                imageView4.setAlpha(0.4f);
            }
        }
        TextView textView8 = this.n;
        if (textView8 != null) {
            if (h2(info)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView8.setVisibility(i2);
        }
        Context context2 = this.h;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C0MC6.LIZJ(context2, info, this.n, "", false);
        TextView textView9 = this.n;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS26S0200000_13(this, info, 16));
        }
        TextView textView10 = this.g;
        if (textView10 != null) {
            if (h2(info)) {
                i3 = 0;
            }
            textView10.setVisibility(i3);
        }
        Context context3 = this.h;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        C0MC6.LIZJ(context3, info, this.g, "OtherHomePage", false);
        TextView textView11 = this.g;
        if (textView11 != null && textView11.getVisibility() == 0 && (textView = this.b) != null && (layoutParams = textView.getLayoutParams()) != null) {
            layoutParams.width = 0;
        }
        TextView textView12 = this.g;
        if (textView12 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView12, new ACListenerS26S0200000_13(this, info, 17));
        }
    }

    public final void i2(int i, String str, String str2) {
        String str3;
        if (this.f9763m) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str3);
        eventMapBuilder.appendParam("tab_name", "mine");
        eventMapBuilder.appendParam("if_hint", "0");
        eventMapBuilder.appendParam("index", String.valueOf(i));
        eventMapBuilder.appendParam("folder_id", str);
        eventMapBuilder.appendParam("click_position", str2);
        FavoritesFolderInfo favoritesFolderInfo = this.i;
        if (favoritesFolderInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
            favoritesFolderInfo = null;
        }
        eventMapBuilder.appendParam("folder_name", String.valueOf(favoritesFolderInfo.getName()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_collection_item_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2", "com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2", "mobItemClick", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public void m2(final View view, final Aweme aweme, final FavoritesFolderInfo info, final int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2$setClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, FavoritesFolderInfoViewHolderV2$setClickListener$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2$setClickListener$1 r14, android.view.View r15) {
                    /*
                        Method dump skipped, instructions count: 425
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2$setClickListener$1.LIZ(com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2$setClickListener$1, android.view.View):void");
                }
            });
        }
    }
}
